#!/usr/bin/env python3
"""Read-only inventory of retired scripting mod dependencies (Python 3.11+)."""
import argparse
import io
import json
import re
import tomllib
import zipfile
from pathlib import Path

RETIRED = {'kubejs', 'rhino', 'lychee'}
SOURCE_PATTERN = re.compile(
    r'(?i)(?:\b(?:dev\.latvian\.mods\.(?:kubejs|rhino)|snownee\.lychee|'
    r'org\.mozilla\.javascript|com\.bmaster\.createrns\.compat\.kubejs)\b|'
    r'\b(?:lychee|kubejs|rhino):[a-z0-9_/.-]+|'
    r'\bStartupEvents\.rnsEnableDeposits\b|\b(?:kubejs-neoforge|rhino)-\d)'
)


def scan_sources(root):
    findings = []
    for location in ('src/main', 'integration-templates', '.github/workflows', '.github/scripts'):
        for path in sorted((root / location).rglob('*')):
            if path.is_file() and path.suffix in {'.java', '.json', '.toml', '.js', '.yml', '.yaml', '.sh', '.py', '.gradle'}:
                for number, line in enumerate(path.read_text(encoding='utf-8').splitlines(), 1):
                    if SOURCE_PATTERN.search(line):
                        findings.append({'file': path.relative_to(root).as_posix(), 'line': number, 'text': line.strip()})
    for filename in ('build.gradle', 'settings.gradle', 'gradle.properties'):
        path = root / filename
        if path.is_file():
            for number, line in enumerate(path.read_text(encoding='utf-8').splitlines(), 1):
                if SOURCE_PATTERN.search(line):
                    findings.append({'file': filename, 'line': number, 'text': line.strip()})
    return findings


def audit(root):
    mods, edges, errors = [], [], []
    jars = sorted(root.glob('*.jar'))
    if not jars:
        errors.append({'jar': str(root), 'error': 'No top-level JARs found'})

    def edge(owner, target, required, label):
        edges.append({'owner': owner, 'target': target, 'required': required, 'jar': label})

    def inspect(source, label, depth=0):
        try:
            if depth > 8:
                raise ValueError('Nested JAR depth exceeds inspection limit')
            with zipfile.ZipFile(source) as jar:
                names = set(jar.namelist())
                for name in ('META-INF/neoforge.mods.toml', 'META-INF/mods.toml'):
                    if name not in names:
                        continue
                    data = tomllib.loads(jar.read(name).decode('utf-8-sig'))
                    for mod in data.get('mods', []):
                        mods.append({'mod': mod['modId'], 'jar': label})
                    for owner, dependencies in data.get('dependencies', {}).items():
                        for dep in dependencies:
                            required = dep.get('type', 'required' if dep.get('mandatory', True) else 'optional') == 'required'
                            edge(owner, dep['modId'], required, label)
                nested = {name for name in names if name.startswith('META-INF/jarjar/') and name.endswith('.jar')}
                if 'fabric.mod.json' in names:
                    data = json.loads(jar.read('fabric.mod.json'))
                    owner = data['id']
                    mods.append({'mod': owner, 'jar': label})
                    for kind in ('depends', 'recommends', 'suggests'):
                        for target in data.get(kind, {}):
                            edge(owner, target, kind == 'depends', label)
                    nested.update(entry['file'] for entry in data.get('jars', []))
                for name in sorted(nested):
                    inspect(io.BytesIO(jar.read(name)), label + '!/' + name, depth + 1)
        except (OSError, ValueError, KeyError, TypeError, AttributeError, RuntimeError, zipfile.BadZipFile) as exc:
            errors.append({'jar': label, 'error': str(exc)})

    for path in jars:
        inspect(path, path.name)
    blocked = set(RETIRED)
    while True:
        new = {e['owner'] for e in edges if e['required'] and e['target'] in blocked} - blocked
        if not new:
            break
        blocked.update(new)
    return {
        'top_level_jars': len(jars),
        'removed_present': [m for m in mods if m['mod'] in RETIRED],
        'blocked_mods': sorted(blocked - RETIRED),
        'required_edges': [e for e in edges if e['required'] and e['target'] in blocked],
        'optional_references': [e for e in edges if not e['required'] and e['target'] in blocked],
        'errors': errors,
    }


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('mods', nargs='?', type=Path)
    parser.add_argument('--source-root', type=Path)
    args = parser.parse_args()
    if args.mods is None and args.source_root is None:
        parser.error('Provide a mods directory and/or --source-root')
    result = audit(args.mods) if args.mods is not None else {}
    if args.source_root is not None:
        result['source_references'] = scan_sources(args.source_root)
    print(json.dumps(result, indent=2, ensure_ascii=False))
    return int(any(result.get(key) for key in ('removed_present', 'blocked_mods', 'errors', 'source_references')))


if __name__ == '__main__':
    raise SystemExit(main())

import io
import tempfile
import unittest
import zipfile
from pathlib import Path

from audit_script_mod_dependencies import audit, scan_sources


def mod_bytes(mod_id, dependency=None, kind='required'):
    out = io.BytesIO()
    with zipfile.ZipFile(out, 'w') as jar:
        data = f'[[mods]]\nmodId="{mod_id}"\n'
        if dependency:
            data += f'[[dependencies.{mod_id}]]\nmodId="{dependency}"\ntype="{kind}"\n'
        jar.writestr('META-INF/neoforge.mods.toml', data)
    return out.getvalue()


class AuditTest(unittest.TestCase):
    def test_required_transitive_and_optional_dependencies(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            for name, content in {
                'a.jar': mod_bytes('a', 'kubejs'),
                'b.jar': mod_bytes('b', 'a'),
                'c.jar': mod_bytes('c', 'rhino', 'optional'),
            }.items():
                (root / name).write_bytes(content)
            result = audit(root)
            self.assertEqual(result['blocked_mods'], ['a', 'b'])
            self.assertEqual(result['optional_references'][0]['owner'], 'c')
            self.assertEqual(result['errors'], [])

    def test_nested_bridge_reported_separately_and_fabric_dependency(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            with zipfile.ZipFile(root / 'host.jar', 'w') as jar:
                jar.writestr('META-INF/neoforge.mods.toml', '[[mods]]\nmodId="host"\n')
                jar.writestr('META-INF/jarjar/bridge.jar', mod_bytes('bridge', 'kubejs'))
            with zipfile.ZipFile(root / 'fabric.jar', 'w') as jar:
                jar.writestr('fabric.mod.json', '{"id":"fabric_addon","depends":{"lychee":"*"}}')
            result = audit(root)
            self.assertEqual(result['blocked_mods'], ['bridge', 'fabric_addon'])
            self.assertTrue(any('!/' in entry['jar'] for entry in result['required_edges']))
            self.assertNotIn('host', result['blocked_mods'])

    def test_removed_mod_and_invalid_archive(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / 'renamed.jar').write_bytes(mod_bytes('rhino'))
            (root / 'invalid.jar').write_bytes(b'not a zip')
            result = audit(root)
            self.assertEqual(result['removed_present'][0]['mod'], 'rhino')
            self.assertEqual(len(result['errors']), 1)

    def test_source_scan_ignores_assertions_but_catches_import_and_recipe(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / 'src/main/java').mkdir(parents=True)
            (root / 'src/main/resources').mkdir(parents=True)
            (root / 'src/main/java/X.java').write_text('import dev.latvian.mods.kubejs.KubeJS;\n')
            (root / 'src/main/java/ProbeGameTests.java').write_text('String[] mods = {"kubejs", "rhino", "lychee"};\n')
            (root / 'src/main/resources/recipe.json').write_text('{"type":"lychee:block_interacting"}')
            self.assertEqual(len(scan_sources(root)), 2)


if __name__ == '__main__':
    unittest.main()

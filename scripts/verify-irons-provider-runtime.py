#!/usr/bin/env python3
"""Verifies an Iron's-only provider-present GameTest log for one exact Iron's release."""
from __future__ import annotations

from pathlib import Path
import re
import sys

FORBIDDEN = (
    "Unsupported installed optional dependencies",
    "ModLoadingException",
    "Loading errors encountered:",
    "Failed to start the minecraft server",
    "Crash report saved to",
    "Error during pre-loading phase",
    "Iron's sustain adapter disabled",
    "NoClassDefFoundError",
    "ClassNotFoundException",
    "IncompatibleClassChangeError",
    "NoSuchMethodError",
)


def fail(message: str) -> None:
    raise SystemExit(f"Iron's provider runtime: {message}")


if len(sys.argv) != 3:
    fail("usage: verify-irons-provider-runtime.py <gametest-log> <irons-release>")

log_path = Path(sys.argv[1])
release = sys.argv[2]
if not re.fullmatch(r"1\.21\.1-\d+\.\d+\.\d+", release):
    fail(f"unexpected Iron's release format: {release!r}")
if not log_path.is_file():
    fail(f"GameTest log does not exist: {log_path}")

text = log_path.read_text(encoding="utf-8", errors="replace")

for marker in FORBIDDEN:
    if marker in text:
        fail(f"provider-present GameTest emitted forbidden marker: {marker}")

mod_line = f"Iron's Spells 'n Spellbooks {release} (irons_spellbooks)"
if mod_line not in text:
    fail(f"expected exact provider runtime entry was not loaded: {mod_line}")

if "(minecolonies)" in text:
    fail("MineColonies was loaded; this lane must stay Iron's-only")

operational = f"Iron's provider contract OPERATIONAL: irons_spellbooks {release}"
if operational not in text:
    fail("the provider contract GameTest never reported OPERATIONAL for this release (vacuous run?)")

if "Started game test server" not in text:
    fail("Minecraft never reached the GameTest server startup boundary")

passed = re.search(r"All\s+(\d+)\s+required tests passed", text)
if passed is None:
    fail("GameTests did not report a completed all-required-tests-passed result")
count = int(passed.group(1))
if count <= 0:
    fail("GameTest completion reported a non-positive required test count")

print("Iron's provider runtime: PASS")
print(f"Certified provider: Iron's {release}")
print(f"GameTests completed: {count}")

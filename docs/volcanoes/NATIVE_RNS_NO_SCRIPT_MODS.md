# Removal of scripting mod dependencies — migration audit

Decision: 2026-12-07. Base main: d487474675ac20a6fd11491c9e26fc1a031302e0. Scope: RPG Skill Tree / consolidated Volcanoes code and its active acceptance configuration.

- KubeJS: previous exact-version gate and script-builder reflection in RnsCompat/RnsHostIntegration; duplicated startup templates and CI deployment; planned quest-authoring adapter. Replace with native DepositSpecLookup, native registry checks, and native authoring policy.
- Rhino: companion downloaded by the two RNS acceptance paths; remove companion download. No direct Gradle or NeoForge metadata dependency in the inspected build.
- Lychee: no direct declaration in inspected build.gradle, gradle.properties or neoforge.mods.toml; no active recipe/script path identified in the inspected tree. Explicitly assert its absence in exact-host/full-pack runtime acceptance. Repository-wide text search returned no matches even for confirmed KubeJS references, so its index is not adequate to prove exhaustive absence.
- Better Advanced Tooltips: remove only the acceptance fixture download that supported the retired script stack, not a global modpack removal decision.
- RNS remains optional and exact-version gated. Native source reference: BMasta/create-rns@570b6e4069bb670c4b6a25fe3bbdee00bf3df9c6, gradle.properties declares 1.3.1-1.21.1-6; native DepositSpecLookup and scanner source, LevelDepositData and neoforge.mods.toml were inspected. Binary ABI and runtime behavior require exact CurseForge artifact 8729955 verification in CI.
- Do not erase historical dossiers or archived workflow evidence. Physical installed modlist and third-party required/transitive dependency closure are separate from this repository's runtime dependency surface. No physical JARs were removed by this change.
- Retain existing projection ownership marker, lifecycle writer, collision handling, restart tests, and RNS native worldgen authority. Old explicit script selection is not automatically recreated; use host datapacks for any intentionally desired selection or density.
- Verification pending: JUnit, NeoForge build, exact RNS GameTests without the retired mods, combined stack GameTests, dedicated-server save/reload, functional parity and provenance workflows. No local runtime or RED/GREEN result has been claimed.

## Follow-up: dependency closure and physical inventory

A read-only scanner is provided at `scripts/audit_script_mod_dependencies.py` (Python 3.11+). It inspects declared NeoForge/Forge and Fabric mod metadata, recursively inspects declared Fabric and NeoForge jar-in-jar archives, and follows required dependency edges back from the three retired mod IDs. Optional references are reported separately. It also scans the repository's active source/build/workflow/template paths for specific integration imports, recipe IDs and script/download markers. This is a targeted static guard, not a full Java bytecode/linkage or arbitrary datapack parser. An empty/unreadable inventory is a failure. Nested required edges are conservative candidates; only a real loader can establish whether each embedded mod is selected at runtime.

Run locally, without modifying JARs:
```powershell
python scripts/audit_script_mod_dependencies.py "C:\path\to\instance\mods" --source-root .
```

The September 2026 physical snapshot `modlist(1).txt` (not a claim about the current December installation) also identifies seven explicit companion candidates:
- `irons_spells_js-4.0.3.jar`
- `kubejs-create-neoforge-2101.3.1-build.18.jar`
- `kubejs_curios_neoforge_1.21.1-1.0.4.jar`
- `kubejsadditions-neoforge-1.21.1-6.0.0.jar`
- `kubejsarsnouveau-1.3.2.jar`
- `kubejsdelight-1.1.6.jar`
- `productive-metalworks-kubejs-addon-1.0.0.jar`

The same snapshot lists a nested `connectorextras_kubejs_bridge` inside Connector Extras. Do not delete Connector Extras solely for this nested component: other independent bridges may be necessary. Resolve metadata/actual loader selection first. Verify the current physical inventory before removing any candidate. Inspect the instance's external datapacks, configuration, startup/server/client scripts and recipe types separately.

The RNS isolated acceptance now explicitly requires RNS to load, rather than allowing every host test to skip if the fixture is broken. Both fixture workflows run the static dependency guard. Four synthetic Python unit tests passed locally; these validate the scanner only, not the Minecraft runtime or the actual installed pack.

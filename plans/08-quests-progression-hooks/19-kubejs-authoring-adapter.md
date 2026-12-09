# 08.19 — Native narrative authoring boundary (replaces retired KubeJS adapter)

Status: design revision; no scripting adapter is to be implemented.

Owner decision 2026-12-07: remove KubeJS, Rhino and Lychee from the target dependency policy. The previous optional KubeJS authoring proposal was not implemented and is superseded. Do not introduce a JavaScript runtime or a replacement scripting dependency.

## Native target

Use server-authoritative Java public APIs, existing validated narrative data definitions and NeoForge resource reload boundaries for query of facts/events/knowledge/relationships, validated event emission, scheduled consequences and beat/choice resolution. The canonical reward service, replay/dedup keys, schema validation, diagnostics and transactional reload remain required. Datapacks or native recipe definitions replace declarative script content when applicable.

## Acceptance

A native data-authored witness-discovery definition must emit a validated event and invoke the canonical consequence/reward service without direct ledger mutations or duplicate rewards, and without any of the retired mods loaded. This is a design requirement, not a claim that the authoring feature is implemented.

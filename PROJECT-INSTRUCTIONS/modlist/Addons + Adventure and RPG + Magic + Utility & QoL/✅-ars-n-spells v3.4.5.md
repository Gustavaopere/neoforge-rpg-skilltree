# Ars 'n Spells — 3.4.5

## Estado documental vigente — 07/12/2026

- **Posição física histórica:** 046
- **JAR instalado (declaração do usuário):** `ars_n_spells-3.4.5.jar`
- **Versão publicada e declarada instalada:** `3.4.5` (Release); Minecraft 1.21.1 / NeoForge.
- **Projeto e arquivo oficial:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/10096056).
- **Categorias oficiais:** Addons + Adventure and RPG + Magic + Utility & QoL.
- **Proveniência:** atualização declarada pelo usuário em 07/12/2026; arquivo oficial conciliado, sem leitura de metadata/hash local nem teste de execução. Dependências documentais antigas não impedem o registro.

## Auditoria incremental: 3.4.3 → 3.4.5

[3.4.4](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/10064910) (05/12): filtra proxies internos ars_cross_ antes da indexação JEI Arcane Anvil, reduz alocações, faixa opcional Iron's Spells [1.21.1-3.15.0,1.21.1-4.0.0), shims para 3.15.0–3.15.4, fallback raycasts. Autor relata 500 GameTests, não executados localmente. 3.4.5 (06/12): endurece /ans glyph inventory export, isola falhas por magia com logging, fallback escola evocation e guardas rarity/null; catálogos opcionais embarcados ativados conforme addon presente e arquivados na remoção; irons_envelope_15 desativado por padrão, níveis XI–XV, config/ars_n_spells/bundled_catalogs.json ou -Dans.bundledCatalogs=irons_envelope_15. Oito integrações novas explicitamente Forge 1.20.1 não são atribuídas a NeoForge 1.21.1. Protocolo 13 permanece. Título da publicação tem erro 1.211, mas filtros oficiais indicam 1.21.1 NeoForge. Manifesto não inspecionado; QA de JEI, exportação e addons pendente.

## Histórico documental preservado

> O conteúdo a seguir é o registro anterior à atualização de 07/12/2026, incluindo suas auditorias intermediárias. Valores antigos de versão/JAR, status e dependências não substituem o estado vigente acima. Nenhuma verificação de runtime é inferida.

## Registro anterior — Ars 'n Spells — 3.4.3

## Propriedades vigentes — 27/11/2026

- **Mod:** Ars 'n Spells
- **Arquivo JAR instalado (declarado):** `ars_n_spells-3.4.3.jar`
- **Versão instalada declarada:** `3.4.3` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #046 (preservada).
- **Categoria CurseForge / pasta:** Addons + Adventure and RPG + Magic + Utility & QoL.
- **Função:** Bridge Ars Nouveau ↔ Iron's Spells com conversões, modos de mana, glyphs importados, Glyph Press, Spell Loom, afinidades e cooldowns.
- **Atualização/Status:** `3.3.4` → `3.4.3`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local/metadata não relidos.
- **Estado da pesquisa:** Publicações identificadas auditadas com fontes oficiais e evidência histórica; limites de changelog, metadata e procedência descritos abaixo. Sem homologação de runtime.
- **Dependências / compatibilidade / riscos:** Ars Nouveau 5.13.1, Iron's Spells 3.16.4 (provider), Ars Elemental 0.7.11.3, Ars Elemancy 1.18.3 registrados; mínimos específicos da 3.4.3 não comprovados. Curios, JEI e integrações condicionais devem ser reconciliados. Testar ownership server-side, cobrança única, mana e refunds, lifecycle/cooldown, glyph migration, configurações/datapacks, JEI, multiplayer e interações com perks. Sem QA.
- **Fonte:** [publicação ou página oficial CurseForge](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9847936).
- **Procedência:** declaração expressa do usuário e publicação oficial; sem atribuir hash/metadata do novo binário sem inspeção.

## Auditoria incremental das publicações

- 3.3.5, 3.3.6 e 3.3.7: publicações intermediárias já discriminadas nas auditorias históricas deste dossier; reutilizadas sem atribuir novidades não verificadas.
- 3.4.0 — 21/10, [file 9280543](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9280543): Touch corrige acerto/miss server-side; importação de spells Iron's como glyphs Ars, Glyph Press (Source e catalisadores), datapack ans_iron_glyphs e diagnósticos. Histórico contém defaults e detalhes.
- 3.4.1 — 14/11, [file 9611964](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9611964): preservação na uninscription, restrições server-side e níveis até 10, Amplify, custos/Curios, refund/reload, IDs persistentes e JEI.
- 3.4.2 — 19/11, [file 9699893](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9699893): navegador de glyphs importados agrupados por spell, filtros/favoritos, modos Organized/Individual Levels/Hidden, seção Dormant; melhorias Virtue Ring/Blood Magic, HYBRID, schools, cooldown, Glyph Press e lifecycle. Fonte anterior registra contradição entre notas de lançamento e arquivos efetivamente publicados.
- 3.4.3 — 27/11: changelog cumulativo reafirma as melhorias de 3.4.1/.2 e anuncia correções de projectiles que erram e bloqueiam recast, cooldown conferido na resolução do impacto (sem cobrança desnecessária em múltiplos hits legítimos), suporte a duração customizada de projéteis, validação de restrições/níveis/escolas server-side, uninscription, Amplify sem consumo se exceder limite, efeitos de equipamentos e Curios, prevenção de casts gratuitos por equip/unequip de Virtue Ring, recursos de Blood Magic/Covenant, regeneração HYBRID, mana bar sincronizada, escola primária para progressão/scaling, cooldown ao retornar do End, refunds/catalisadores/reload do Glyph Press, diagnósticos e sincronização do Spell Loom, spell wheel e IDs persistentes, casts interrompidos e receitas JEI pós-reload. Modos pessoais não alteram aprendizagem. Organized passa a default; catálogo anunciado 1110 glyphs até nível 10, dependente de config/providers. **Protocolo de rede mudou: cliente e servidor devem usar 3.4.3.** O autor declara compatibilidade de dados/saves; não é QA local. A 3.4.3 afirma que .1/.2 não foram publicadas, em conflito com file IDs anteriores; preservar ambos e tratar notas como cumulativas, sem atribuir delta exclusivo não demonstrado.

## Histórico documental preservado

> Os dados abaixo correspondem aos snapshots e auditorias anteriores. Versões físicas, candidatas, não instaladas, hashes, dependências e estados históricos não se sobrepõem às propriedades vigentes. 

> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#46**: `ars_n_spells-3.3.4.jar`, mod id `ars_n_spells`, runtime `3.3.4`, SHA-1 `53966330a468e626cd6469259af6778a5a7d9305`.

> **Reauditoria física — 18/09/2026.** Versão catalogada atual: `3.3.4`. O conteúdo abaixo preserva a página Notion reconciliada; a URL da própria página Notion foi deliberadamente omitida.

## Propriedades do registro

- **Autoridade física usada:** `modlist(1).txt` de 22/09/2026 — autoridade física atual
- **Mod:** Ars 'n' Spells
- **Arquivo JAR:** ars_n_spells-3.3.4.jar
- **Versão 1.21.1:** 3.3.4
- **Categoria:** Magia; Compat; RPG
- **Função:** Bridge bidirecional Ars Nouveau↔Iron's Spells: 5 modos de mana, gear/potion routing, pre-cast authority, scaling bidirecional, resonance, cooldown categories, progression/affinity, cross-cast, Spell Loom, carrier scrolls e spell-wheel binding. 3.3.3/3.3.4 ampliam binding/carriers e endurecem ownership de payment/casting.
- **Dependências:** Ars Nouveau 5.13.1 obrigatório. Iron's Spells 3.16.3 é provider opcional para cross-mod; Ars Elemental 0.7.10.1 e Ars Elemancy 1.18.3 fornecem school data quando presentes.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Riscos: double-dip de spell power/perks, custo cross-cast duplicado, duas authorities de mana, affinity duplicada, unified cooldown competindo com handlers locais, carrier revisions/network protocol divergentes, payload NBT antigo, debit/refund obligation não resolvida e config client tratada como authority no dedicated server.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/ars-n-spells
- **Procedência:** modlist física atual + CurseForge oficial Ars 'n Spells 3.3.1–3.3.4; release 3.3.4 NeoForge 1.21.1 file ID 8881108, 14/09/2026; source-level audit da baseline 3.3.0 já documentada.
- **Observações:** Runtime físico 3.3.4. Baseline técnica 3.3.0 preservada, com deltas oficiais 3.3.1–3.3.4. A 3.3.4 consolida payment/cast lifecycle, recovery debit/refund, protocolo 7, carrier revisions, Curios mirroring toggle e restaura blank-scroll drops.
- **Atualização/Status:** AUDITORIA DOCUMENTAL DE RELEASES 17/11/2026 — instalado 3.3.4. Histórico prévio 3.3.5–3.3.7 preservado; versões 3.4.0 e 3.4.1 (NeoForge 1.21.1) auditadas, com novos glyphs do Iron's, Glyph Press, cast Touch server-authoritative, itens/Source/JEI, comandos e migração de rede. 3.4.1 requer update conjunto de cliente e servidor. Ver seção 32; nenhum JAR físico alterado.
- **Decisão:** Manter
- **Histórico da decisão:** Manter. Em 07/09/2026 a ficha foi reconstruída contra a 3.3.0 real; corrigida definitivamente a hipótese de redundância genérica: esta bridge possui cross-cast, spell wheel, mana/scaling/progression e contracts próprios entre Ars e Iron's.
- **Sobreposição:** Toca mana/scaling/progression que outras bridges podem tentar unificar. Enquanto ativa, não duplicar esses domínios em integração própria nem confundi-la com Ars Polymorphia/Ars Hex, que têm responsabilidades diferentes.
- **Data da última decisão:** 2026-09-07

> 🧬 **PADRÃO ALEX'S MOBS — DOSSIÊ OPERACIONAL EXAUSTIVO.** Runtime físico atual: `ars_n_spells-3.3.4.jar`, mod id `ars_n_spells`, NeoForge 1.21.1. A arquitetura funcional catalogada na 3.3.0 permanece a baseline documentada da bridge bidirecional Ars Nouveau ↔ Iron's Spells 'n Spellbooks; as releases oficiais 3.3.1–3.3.4 são aplicadas explicitamente, incluindo mudanças materiais de binding e payment/cast lifecycle.
## 1. Identidade e versão
- **Mod:** Ars 'n' Spells.
- **JAR físico atual:** `ars_n_spells-3.3.4.jar`.
- **Runtime:** `3.3.4`.
- **Mod id:** `ars_n_spells`.
- **Loader/jogo:** NeoForge 1.21.1 / Java 21.
- **Baseline source-level auditada:** branch `port/neoforge-1.21.1` na linha 3.3.0, usada para os contratos centrais abaixo.
- **Delta oficial 3.3.1:** remove o transaction receipt HUD.
- **Delta oficial 3.3.2:** corrige a visibilidade da contextual mana bar/XP bar; a release declara explicitamente **nenhuma mudança de config, network protocol ou save format em relação à 3.3.1**.
- **Decisão:** **Manter**.
## 1.1 Patch boundary 3.3.0 → 3.3.4
A 3.3.1 removeu somente o painel visual de transaction receipts. A 3.3.2 corrige a comparação de mana cheia quando modifiers deixam o máximo fracionário e restaura corretamente a XP bar quando a contextual mana bar some no mesmo anchor. Essas mudanças são de apresentação/visibilidade; não autorizam inventar alteração em mana modes, cross-cast, affinity, cooldown, attachments ou save format. Os contratos centrais abaixo continuam documentados a partir da auditoria source-level 3.3.0, com o delta 3.3.1/3.3.2 aplicado explicitamente.
## 2. Dependências e build targets
O source 3.3.0 declara como base:
- **Ars Nouveau 5.13+**; build target upstream `5.13.1.1400`;
- **Iron's Spells 'n Spellbooks 3.15.0+**; build target `3.16.3`;
- integração testada no source também contra Ars Elemental 0.7.10.1, Ars Elemancy 1.18.3 e Ars Zero 2.0.2.
No pack físico atual estão presentes Ars Nouveau **5.13.1** e Iron's **3.16.3**.
Iron's é tratado pelo addon como provider opcional: sem ele, a bridge cai para comportamento Ars nativo; payloads cross-cast ficam dormentes, mas dimensões que o próprio Iron's persistiu no level data continuam sendo responsabilidade upstream do Iron's.
## 3. Mana unification — 5 modos
Config `mana_unification_mode`:
1. `iss_primary` — **default**; Iron's mana é a fonte de verdade, Ars lê/drena esse pool.
2. `ars_primary` — Ars mana é authority; casts Iron's pagam Ars mana.
3. `hybrid` — pool compartilhado bidirecional; `hybrid_mana_bar` escolhe qual HUD mostrar.
4. `separate` — pools independentes; cross-casts dividem custos entre ambos.
5. `disabled` — sem integração de mana; cada mod usa seu pool.
Taxas configuráveis: `conversion_rate_ars_to_iron`, `conversion_rate_iron_to_ars`, `dual_cost_ars_percentage`, `dual_cost_iss_percentage`.
### Regra de authority
Nunca criar um terceiro pool no modpack. A authority deve ser exatamente a escolhida pelo modo da bridge.
## 4. Gear perks e enchantments
A bridge roteia bônus de equipamento conforme o modo:
- `iss_primary`/`hybrid`: perks Ars afetam atributos Iron's relevantes;
- `ars_primary`: perks Iron's alimentam cálculos Ars;
- `separate`: cada gear fica no próprio pool.
Isto é provider-native. Não reaplicar mana regen/spell power por perk local sem verificar o valor final após a bridge.
## 5. Mana potions
Em `iss_primary`, efeitos de mana Ars alimentam o pool unificado em vez de um pool Ars não consumido. A implementação lê o aggregate de `PerkAttributes.MANA_REGEN_BONUS` e espelha no `MANA_REGEN` do Iron's em refresh periódico de **1 Hz**. Não existe segundo código de potion para somar novamente o mesmo efeito.
## 6. Pre-cast validation
`CastingAuthority` faz check pré-cast **apenas de mana** contra o pool correto para o modo ativo. Isso existe porque checks nativos de cada mod podem olhar o pool errado em primary modes.
- creative e custo zero passam;
- rejeição usa action-bar;
- cooldown/target/efeito continuam sob os contracts correspondentes.
## 7. Spell scaling bidirecional
### Iron's → Ars
Dano Ars recebe scaling a partir do spell power Iron's. O source combina global spell power e school spell power, aplica política para multi-school (`primary`, `max` default, `average`), depois affinity/resonance e limita o scalar por `spell_power_cap` (default 3.0).
### Ars → Iron's
Dano Iron's recebe o valor Ars `SPELL_DAMAGE_BONUS` como adição flat, vindo de qualquer fonte real — armor threads, Curios, potions ou outros providers.
### Eventos reais de spell damage
A 3.3.0 usa eventos de dano de spell com contexto real de cast, evitando staging por último spell ou adivinhação por DamageSource. Projectiles atrasados devem manter a causalidade do spell que os lançou.
## 8. Multi-school policy
- scaling de dano pode usar várias escolas conforme a policy;
- affinity/progression creditam somente a **escola primária** resolvida.
Isto é particularmente crítico com Ars Elemental/Elemancy: não creditar duas ou três tracks pelo mesmo cast.
## 9. Resonance
Sistema opcional, default habilitado no README da build. Monitora percentual de mana e pode aumentar dano Iron's acima do threshold configurado; threshold default documentado: **95%**. Não duplicar este bônus com perks de “mana cheia”.
## 10. Unified cooldowns
Sistema opcional e **desabilitado por default**. Agrupa spells em quatro categorias:
- OFFENSIVE;
- DEFENSIVE;
- UTILITY;
- MOVEMENT.
Cooldown é global por categoria entre os dois mods: um cast Ars OFFENSIVE pode bloquear um Iron's OFFENSIVE e vice-versa. Se habilitado, essa colisão é design, não bug.
## 11. Progression e affinity
A bridge mantém:
- cast counts persistentes por school;
- affinity 0–100 por school;
- progresso nos dois sentidos, Ars e Iron's;
- bônus derivados retroalimentando scaling dos dois lados.
Affinity decay é opt-in (`enable_affinity_decay=false` por default), com intervalo default **1200 ticks** e rate default **0.01 por dia Minecraft**.
## 12. Cross-mod spell casting — fluxo completo
Qualquer item pode receber spell do outro ecossistema por inscrição.
### Spell Transcription
1. craft do tablet no Enchanting Apparatus;
2. recipe oficial usa Novice Ars spellbook como reagent + Iron's spellbook + archwood log + source gem block;
3. custo documentado: **2000 Source**;
4. recipe é gated por `mod_loaded irons_spellbooks`;
5. no Ritual Brazier, deve haver exatamente um **source** de spell e um **target** blank num raio de 3 blocos;
6. ambiguidades/múltiplos itens falham fechadas;
7. source é consumido e target recebe componente `CrossModSpellList`.
### Casting
- right-click lança a inscrição ativa;
- sneak-right-click alterna múltiplas inscrições;
- custo passa pelo `BridgeManager` e respeita o modo de mana;
- `cross_cast_cost_multiplier` default **1.25**, aplicado exatamente uma vez.
### Spell Uninscription
- tablet próprio;
- recipe documentado: blank parchment + water bucket + source gem + archwood log, **500 Source**;
- funciona mesmo sem Iron's instalado, permitindo limpar payload legado;
- exige um único item inscrito no raio e restaura estado blank sem sidecar cross-cast.
## 13. Spell Loom — bloco próprio
A release registra o primeiro bloco próprio do mod:
- `spell_loom` + BlockItem.
Função: criar carrier scroll Iron's a partir de um spell Ars, com:
- spell source Ars;
- blank Iron's scroll;
- nome escolhido pelo jogador;
- nature;
- icon.
O resultado é um `irons_spellbooks:scroll` real com sidecar ANS.
## 14. Ars spells no spell wheel do Iron's
### Spellbook Binding
- tablet `spellbook_binding`;
- recipe via Enchanting Apparatus, custo documentado **2500 Source**;
- ritual lê **item entities dropadas no chão**, não inventories;
- exige exatamente um carrier scroll + um Iron's spellbook em até 3 blocos;
- qualquer item inesperado aborta o ritual;
- scroll é consumido e o spell Ars entra no book.
### Proxy spells
A bridge registra pool finito de proxies `ars_n_spells:ars_cross_1..8` porque o wheel do Iron's agrega por spell id.
- até **8 Ars spells** por spellbook conforme default/cap documentado;
- proxy slot cresce a capacidade em vez de expulsar spells Iron's reais;
- proxy é zero-cost; custo real é pago pelo pipeline cross-cast uma única vez.
## 15. Rituals/tablets registrados — 5
### Sempre disponível
1. **Spell Uninscription**.
### Iron's-gated
1. **Mana Infusion**.
2. **Mana Well**.
3. **Spell Transcription**.
4. **Spellbook Binding**.
O source registra tablets próprios porque os rituals entram depois do population pass do Ars; a bridge faz splice no `RitualRegistry` correspondente. Mana Infusion e Mana Well ganharam tablets obtíveis na linha 3.2+.
## 16. Itens/blocos próprios
- 1 bloco + BlockItem: `spell_loom`.
- até 5 Ritual Tablets conforme presença do Iron's.
O addon não é um content pack volumoso; a complexidade está nos systems/bridges, não em dezenas de itens decorativos.
## 17. Cross-cast storage — DataComponent 1.21.1
A inscrição usa `DataComponentType<CrossModSpellList>` em `ars_n_spells:cross_spells`.
O componente contém:
- lista imutável de inscrições;
- selected index;
- JSON Codec;
- StreamCodec para sync.
As chaves root-NBT antigas da linha Forge foram removidas; itens antigos não migram automaticamente.
## 18. Player state — NeoForge attachments
Affinity, cooldown e progression usam entity attachments:
- affinity: `copyOnDeath`;
- progression: `copyOnDeath`;
- cooldown: **não** copyOnDeath, portanto reset em respawn é intencional.
Não adicionar Capability antiga como fallback na 1.21.1.
## 19. Config e dedicated server
Arquivo: `config/ars_n_spells-common.toml`.
Existe tela de config via Mod List. Como gameplay config é SERVER config:
- singleplayer pode salvar/resetar pela UI;
- dedicated server deve editar TOML do servidor ou usar comandos `/ans` suportados.
## 20. Master toggles relevantes
Defaults documentados:
- `enable_mana_unification=true`;
- `mana_unification_mode=iss_primary`;
- `enable_resonance_system=true`;
- `enable_cooldown_system=false`;
- `enable_progression_system=true`;
- `enable_affinity_system=true`;
- `enable_affinity_decay=false`;
- `debug_mode=false`.
## 21. Authority e ownership
- Ars Nouveau: Ars spell grammar/Source/native casting.
- Iron's: Iron's spells/mana/schools/native wheel.
- Ars 'n' Spells: bridge, shared state, cross-cast, unified mode selection.
- Ars Elemental/Elemancy: school membership adicional consumida pela bridge.
Não criar integração paralela de mana, scaling, affinity ou cooldown enquanto esta bridge estiver authority desses domínios.
## 22. Riscos
1. double-dip de spell power/perks;
2. custo cross-cast cobrado duas vezes;
3. dois pools tratados como authority no modo primary;
4. affinity duplicada em multi-school;
5. cooldown local competindo com unified cooldown;
6. itens Forge-NBT antigos não migrados;
7. remoção de Iron's em mundo que contém dimension resources upstream;
8. proxy spell recontabilizado como cast real e gerando XP duas vezes;
9. binding ritual capturando item errado — a implementação atual falha fechada por isso;
10. config client tratada como authority em dedicated server.
## 23. Matriz de validação
- boot com Ars+Iron's e boot sem Iron's;
- testar os 5 modos de mana;
- potion/gear routing em cada primary mode;
- scaling Ars→Iron's e Iron's→Ars;
- dual-element spell com `primary/max/average`;
- resonance threshold;
- cooldown categories habilitadas/desabilitadas;
- affinity/progression e copyOnDeath;
- Spell Transcription/Uninscription;
- Spell Loom;
- Spellbook Binding e 8 proxy slots;
- cross-cast multiplier exatamente uma vez;
- save/reload/network sync do DataComponent;
- dedicated server config;
- remoção temporária de Iron's com payloads dormentes.
## 24. Fontes
- Modlist física do projeto, 07/09/2026.
- Source oficial `otectus/ars-n-spells`, branch `port/neoforge-1.21.1`, v3.3.0.
- README 3.3.0, registries `ModItemsRegistry`/`ModBlocksRegistry`, `ManaUnificationMode` e ritual registry.
- Guia consolidado de Magia do projeto.
## 25. Atualização instalada — 3.3.3 e 3.3.4
A linha atualmente instalada acrescenta mudanças materiais além dos ajustes de HUD 3.3.1/3.3.2.
### 3.3.3
- Blank Scroll próprio e loot associado;
- binding direto via Iron's Inscription Table;
- redesign/robustez do Spell Loom e carrier scrolls;
- caminho de binding unificado; Ars spells não devem aparecer no extraction slot normal da Inscription Table.
### 3.3.4
A release NeoForge 1.21.1 de 14/09/2026 porta ownership nativo do pagamento para o ciclo consolidado de cast:
- final-cost listeners executam uma vez;
- o native debit substituído é suprimido;
- effects, channel cancellation, scroll consumption e native/category cooldowns compartilham o mesmo lifecycle;
- recovery medido de debit/refund, balances Ars em double, recusa por float precision, validation scopes exception-safe e obligations não resolvidas persistentes;
- gates opcionais dos mixins de payment/ticker de Iron's restaurados e MixinExtras 0.5.3 embarcado;
- Curios attribute mirroring toggle e alinhamentos de affinity helper, resonance threshold, Source Jar bounds e primary-school default;
- carrier revisions passam a cobrir todos os native item components;
- protocolo client/server avança para **7**;
- blank-scroll drops restaurados em loot de Iron's Catacombs/Citadel.
Regression gates adicionais:
- [ ] client/server ambos em 3.3.4/protocolo 7;
- [ ] final cost debitado exatamente uma vez, inclusive discounts/free casts;
- [ ] channel cancel/refund não deixa debit órfão nem duplica scroll consumption;
- [ ] unresolved obligations sobrevivem restart sem double payment;
- [ ] carrier revision stale é rejeitada antes de produzir efeito.

## Complemento técnico preservado da reauditoria GitHub anterior

> 🧬 **PADRÃO ALEX'S MOBS — DOSSIÊ OPERACIONAL EXAUSTIVO.** Runtime físico atual: `ars_n_spells-3.3.4.jar`, mod id `ars_n_spells`, NeoForge 1.21.1. A arquitetura funcional catalogada na 3.3.0 permanece a baseline documentada da bridge bidirecional Ars Nouveau ↔ Iron's Spells 'n Spellbooks; as releases 3.3.1–3.3.4 são aplicadas explicitamente abaixo.
- **SHA-1 físico:** `53966330a468e626cd6469259af6778a5a7d9305`.
- **Delta 3.3.1:** remove o transaction receipt HUD.
- **Delta 3.3.2:** corrige visibilidade da contextual mana bar/XP bar; declarou nenhuma mudança de config, network protocol ou save format em relação à 3.3.1.
- **Delta 3.3.3:** Blank Scroll próprio, loot correspondente, binding direto pela Iron's Inscription Table e redesign/robustez do Spell Loom/carriers.
- **Delta 3.3.4:** ownership do pagamento/cast lifecycle, recovery de debit/refund, config parity, carrier revisions, protocolo 7 e drops restaurados.
A 3.3.1 removeu somente o painel visual de transaction receipts. A 3.3.2 corrigiu comparação de mana cheia sob modifiers fracionários e restauração da XP bar no mesmo anchor.
A 3.3.3 adicionou:
- **Blank Scroll** de Ars 'n' Spells, craftado com Ars Nouveau blank parchment + Source Gem;
- Blank Scrolls em loot de dungeon, stronghold, mansion, Ancient City, mineshaft e estruturas Iron's quando o provider está presente;
- binding de Ars carrier scroll diretamente na **Iron's Inscription Table**, além do ritual/comando existentes;
- redesign do Spell Loom e suporte tanto ao Blank Scroll ANS quanto ao blank Iron's scroll;
- unificação do sistema de binding, melhores validation/repair/tooltips/instructions;
- proteção para impedir Ars spells de aparecerem incorretamente no extraction slot normal da Inscription Table;
- compatibilidade com carrier scrolls antigos e reparo automático quando necessário.
Limitação oficial 3.3.3: chests de estruturas Ars Nouveau não recebem Blank Scrolls nesse estado.
A 3.3.4 porta o ownership nativo do pagamento para o ciclo final do cast: final-cost listeners rodam uma vez, o native debit substituído é suprimido e effects, channel cancellation, scroll consumption e cooldowns nativos/categoria compartilham o mesmo lifecycle. Adiciona recovery medido de debit/refund, exact Ars double balances, recusa por float precision, validation scopes exception-safe e persistência de unresolved obligations.
Esses deltas são **instalados**, não apenas candidatos upstream.
O source baseline 3.3.0 declara como base:
- **Ars Nouveau 5.13+**; build target `5.13.1.1400`;
- integrações também auditadas contra Ars Elemental 0.7.10.1, Ars Elemancy 1.18.3 e Ars Zero 2.0.2.
No pack físico atual estão presentes Ars Nouveau **5.13.1** e Iron's **1.21.1-3.16.3**.
Iron's é tratado como provider opcional: sem ele, a bridge cai para comportamento Ars nativo; payloads cross-cast ficam dormentes, mas dimensões que o próprio Iron's persistiu continuam responsabilidade upstream do Iron's.
A 3.3.4 restaura gates opcionais dos mixins de payment/ticker de Iron's e inclui **MixinExtras 0.5.3**.
A 3.3.4 endurece essa regra operacional ao impedir que o debit nativo substituído seja executado junto com o pipeline consolidado.
A 3.3.4 adiciona um **Curios attribute mirroring toggle**, que precisa ser tratado como authority configurável e não como autorização para mirror paralelo externo.
Em `iss_primary`, efeitos de mana Ars alimentam o pool unificado em vez de um pool Ars não consumido. A implementação baseline lê o aggregate de `PerkAttributes.MANA_REGEN_BONUS` e espelha no `MANA_REGEN` do Iron's em refresh periódico de **1 Hz**. Não existe segundo código de potion para somar novamente o mesmo efeito.
## 6. Pre-cast validation e payment ownership
`CastingAuthority` faz check pré-cast de mana contra o pool correto para o modo ativo. Creative/custo zero passam; rejeição usa action-bar; cooldown/target/efeito continuam sob seus contracts.
Na 3.3.4 o payment ownership passa a ser explicitamente consolidado:
- final cost listeners uma vez;
- native debit substituído suprimido;
- effect/channel cancellation/scroll consumption/cooldowns no mesmo lifecycle;
- recovery medido de debit/refund;
- exact double balances para Ars;
- refusal em float precision inconsistente;
- validation scopes exception-safe;
- unresolved obligations persistentes em vez de descarte silencioso.
Esse é um regression gate crítico para qualquer integração própria de mana/casting.
Dano Ars recebe scaling a partir do spell power Iron's. O source combina global spell power e school spell power, aplica política multi-school (`primary`, `max` default, `average`), depois affinity/resonance e limita o scalar por `spell_power_cap` (default 3.0).
Dano Iron's recebe o valor Ars `SPELL_DAMAGE_BONUS` como adição flat, vindo de fontes reais — armor threads, Curios, potions ou outros providers.
A baseline 3.3.0 usa eventos de dano com contexto real de cast, evitando staging por último spell ou adivinhação por DamageSource. Projectiles atrasados devem manter causalidade do spell que os lançou.
A 3.3.4 alinha o **primary-school default** ao comportamento da linha Forge correspondente. Não creditar duas ou três tracks pelo mesmo cast.
Sistema opcional, default habilitado na baseline. Monitora percentual de mana e pode aumentar dano Iron's acima do threshold configurado.
A 3.3.4 documenta **95% para fresh config** como threshold alinhado; escolhas já salvas permanecem inalteradas. Não duplicar esse bônus com perks de “mana cheia”.
Cooldown é global por categoria entre os dois mods. Se habilitado, essa colisão é design, não bug. Na 3.3.4 native/category cooldowns passam a compartilhar explicitamente o mesmo cast lifecycle consolidado.
Affinity decay é opt-in (`enable_affinity_decay=false` por default), com intervalo baseline **1200 ticks** e rate **0.01 por dia Minecraft**.
A 3.3.4 alinha helper de affinity para **0.5%** no contrato correspondente.
4. recipe gated por `mod_loaded irons_spellbooks`;
- sneak-right-click alterna inscrições em carriers genéricos;
- `cross_cast_cost_multiplier` baseline default **1.25**, aplicado exatamente uma vez.
- recipe: blank parchment + water bucket + source gem + archwood log, **500 Source**;
- funciona mesmo sem Iron's instalado para limpar payload legado;
- exige item inscrito único e restaura state blank sem sidecar cross-cast.
## 13. Blank Scroll e Spell Loom
A linha mantém o bloco `spell_loom` + BlockItem como workstation de carriers.
Na 3.3.3:
- foi adicionado Blank Scroll próprio Ars 'n' Spells;
- Spell Loom passou por redesign completo de model/textures/collision;
- aceita Blank Scroll ANS **ou** blank Iron's scroll;
- scroll detection, validation, repair, tooltips e instructions foram reforçados;
- carrier scrolls existentes permanecem suportados e podem ser reparados automaticamente.
Na 3.3.4, carrier revisions passam a cobrir **todo native item component**, reduzindo risco de revisão parcial/stale.
- recipe via Enchanting Apparatus, custo baseline **2500 Source**;
- ritual lê item entities dropadas no chão;
- exige exatamente um carrier scroll + Iron's spellbook em até 3 blocos;
- item inesperado aborta;
A 3.3.3 acrescenta um segundo caminho oficial: **binding direto pela Iron's Inscription Table**. Todos os métodos de binding passam a usar o mesmo sistema subjacente. Ars spells não devem aparecer no extraction slot normal da Inscription Table.
A bridge registra pool finito `ars_n_spells:ars_cross_1..8` porque o wheel do Iron's agrega por spell id.
- proxy slot aumenta capacidade sem expulsar Iron's spells reais;
O source registra tablets próprios porque rituals entram depois do population pass do Ars; a bridge faz splice no `RitualRegistry` correspondente.
- Blank Scroll próprio na linha 3.3.3+.
O addon não é content pack volumoso; a complexidade está nos systems/bridges.
A 3.3.4 amplia carrier revisions para todos os native item components e avança o **network protocol para 7**. Clientes antigos não podem enviar revisions incompatíveis: client e server precisam estar alinhados.
Arquivo baseline: `config/ars_n_spells-common.toml`.
A 3.3.4 alinha fresh-config defaults/bounds para Curios mirroring, affinity helper, resonance threshold, Source Jar e primary school. **Existing saved configuration choices remain unchanged**; portanto não confundir fresh default com migração forçada de config existente.
Defaults baseline documentados:
A linha 3.3.4 adiciona/expõe o toggle de Curios attribute mirroring; não presumir valor de config salva sem ler o TOML real.
- Ars 'n' Spells: bridge, shared state, cross-cast, unified mode selection e payment ownership quando substitui o fluxo nativo.
- Ars Elemental/Elemancy: school membership adicional consumida pela bridge quando presentes.
Não criar integração paralela de mana, payment, scaling, affinity ou cooldown enquanto esta bridge estiver authority desses domínios.
3. debit/refund obligation perdido após exception/cancel;
8. client/server com protocolo anterior a 7;
9. carrier revision incompatível/stale;
10. remoção de Iron's em mundo com resources upstream;
12. binding ritual/Inscription Table duplicando ou extraindo carrier indevidamente;
13. config client tratada como authority em dedicated server;
14. Blank Scroll loot/repair divergindo por provider/load condition.
- [ ] boot com Ars 5.13.1 + Iron's 1.21.1-3.16.3 e boot sem Iron's;
- [ ] client/server ambos em 3.3.4/protocolo 7; client antigo deve ser rejeitado sem corrupção;
- [ ] final cost listeners exatamente uma vez;
- [ ] cancel/channel cancel/refund sem debit órfão ou cobrança dupla;
- [ ] recovery de debit/refund e unresolved obligations sob exception controlada;
- [ ] potion/gear routing e Curios mirroring;
- [ ] resonance fresh-config 95% vs config existente preservada;
- [ ] Blank Scroll craft/loot/repair;
- [ ] Spell Loom com Blank Scroll ANS e blank Iron's scroll;
- [ ] Spellbook Binding por ritual e Iron's Inscription Table;
- [ ] carrier não aparece no extraction slot indevido;
- [ ] 8 proxy slots sem expulsar spells Iron's;
- [ ] save/reload/network sync do DataComponent/revisions;
- [ ] blank-scroll drops em Iron's Catacombs armory e Citadel tomes;
Nenhum teste foi marcado como executado nesta auditoria documental. Os regression fixtures/GameTests citados pelo upstream não são promovidos a resultado local do pack.
- Modlist física do projeto, 16/09/2026: JAR, mod id, runtime 3.3.4, SHA-1, Ars Nouveau 5.13.1 e Iron's 1.21.1-3.16.3.
- Source oficial `otectus/ars-n-spells`, baseline branch `port/neoforge-1.21.1`, v3.3.0, usado para contratos centrais.
- Releases oficiais 3.3.1, 3.3.2, 3.3.3 e 3.3.4 para os deltas específicos.
- README/registries baseline `ModItemsRegistry`/`ModBlocksRegistry`, `ManaUnificationMode` e ritual registry.
> **Boundary canônico:** Ars 'n' Spells é authority da **bridge** entre Ars e Iron's, inclusive payment/cast lifecycle onde explicitamente substitui o fluxo nativo. Os dois mods-base continuam authority de seus sistemas nativos fora desse contrato.

## 26. Atualização upstream 3.3.5 — não instalada
A versão instalada continua **3.3.4**. A release **3.3.5** para NeoForge 1.21.1 foi publicada em 29/09/2026.

A correção muda o ponto em que Ars 'n Spells assume o débito de mana durante casts do Iron's. Na 3.3.4 o custo era retirado assim que o evento final de custo terminava, antes da checagem/escrita de mana do próprio Iron's. Se outro mod consultasse affordability nesse intervalo, ele podia ver o pool já debitado, cancelar o cast e provocar refund/log `Effect boundary not reached`; spells custando mais de metade do mana restante podiam falhar nesse cenário.

Na 3.3.5 o addon intercepta o ponto em que o Iron's faria a própria escrita de débito e substitui essa escrita. Assim, checagens intermediárias observam o pool no estado esperado pelo Iron's. O evento de custo passa a declarar o que Ars 'n Spells efetivamente retirará: valor convertido em `ars_primary`, a parcela Iron's de custos divididos, ou 0 para Ars spells vinculados e casts pagos por LP.

O upstream cita **Animus** como exemplo de mod que expunha o problema em NeoForge 1.21.1; Animus não aparece na modlist física desta auditoria. Ainda assim, a correção é relevante para qualquer integração que consulte mana no mesmo boundary.

### Outros fixes materiais da 3.3.5

- **Cast cancelado antes do effect boundary:** passa a custar zero, sem warning/payment-failure falso; debug registra `stage=vetoed_before_effect`.
- **Channelled Iron's spells:** o addon volta a verificar affordability após cada pulse pago e usa o **preço final**, incluindo modifiers. Quando o próximo pulse não pode ser pago, o channel encerra como final pulse nativo com cooldown/scroll/completion, em vez de falhar como erro de payment.
- **`ars_primary` regen:** regeneração do Iron's não pode mais reduzir o pool Ars por clamp em um `max_mana` espelhado/rounding stale; regen só pode aumentar saldo.
- **Shared-pool ceiling:** reconciliação de teto é adiada para o fim do player tick, depois dos modifiers reais de equipment, evitando aplicar um máximo antigo após troca de item.
- **Ars spell via Iron's wheel:** sucesso passa a vir do resolver do Ars; cast recusado não concede advancement de first cross-cast.
- **Cursed Ring:** shortage de LP em Iron's cast passa a ser reportado como LP, não mana.
- **Diagnóstico:** shortages passam a informar necessário/disponível; shortages normais deixam de ser warnings; debug usa identificador pseudônimo em vez de UUID.
- **Config migration:** somente config sem schema stamp é testada como nova; configs 3.3.0–3.3.2 stamped não são mais confundidas com fresh config, e 3.3.3/3.3.4 recebem apenas o passo 3.3.5.

### Cooldown configurável de Ars spells em Iron's spellbooks

Nova opção `inscribed_ars_default_cooldown_ticks` (0–12000 ticks):
- aplica cooldown Iron's após **cast Ars bem-sucedido** disparado pelo wheel de um spellbook Iron's;
- usa o sistema nativo de cooldown do Iron's, incluindo reduction, UI do wheel e persistência em relog;
- cast falho/recusado/não pago não inicia cooldown;
- configs novas usam 40 ticks (2 s); configs migradas usam 0 para preservar comportamento anterior;
- books que reutilizam o mesmo proxy slot compartilham cooldown.

### Paridade e novas bridges de combat/resource

A 3.3.5 também alinha Forge/NeoForge e adiciona superfícies relevantes:
- **cross-mod combat stats bidirecional:** Iron's spell power já escalava dano Ars; agora o perk Ars Spell Damage Bonus também pode somar flat bonus ao dano Iron's;
- novas keys permitem ligar/desligar cross-mod combat stats e escolher política de spell multi-school;
- **tagged-curio discount:** itens em `#ars_n_spells:curio_spell_discount` podem reduzir custos Ars/Iron's, com caps configuráveis;
- **`#ars_n_spells:cross_cast_blacklist`**: glyphs multi-phase incompatíveis podem ser recusados em Loom/export/transcription/cross-cast;
- `/ans info` ganha affinity levels/registered Iron's schools;
- server stop limpa staged costs, validation scopes, in-flight cross-casts, combat diagnostics e log throttles.

### GameTests upstream

O release adiciona cobertura para:
- channel exhaustion nos cinco mana modes;
- final-cost modifiers;
- delayed cast debit único;
- `ars_primary` hotbar cycling/regen;
- equipment ceiling reconciliation;
- cooldown de inscription em success/failure/zero/reduction/shared slots;
- cenário de affordability check estilo Animus;
- combat bridge, curios, blacklist e resolver hooks.

Esses testes são **evidência upstream**, não resultado local do pack.

### Gate de promoção 3.3.4 → 3.3.5

- [ ] Iron's spell custando >50% do saldo restante executa sem false cancel/double debit.
- [ ] Dual-cost, bound Ars, LP-paid e top-up no payment boundary liquidam exatamente uma vez.
- [ ] Channelled spell respeita final-price modifier e encerra limpo ao não poder pagar próximo pulse.
- [ ] `ars_primary` regen nunca reduz mana Ars.
- [ ] Troca de equipment atualiza shared ceiling somente após modifiers válidos.
- [ ] Ars spell recusado no Iron's wheel não concede advancement/cooldown.
- [ ] `inscribed_ars_default_cooldown_ticks` persiste e respeita cooldown reduction.
- [ ] Cross-mod combat stats não duplicam scaling com outros bridges/perks.
- [ ] Curio discount respeita tag/cap e não torna cast mana-cost zero indevidamente.
- [ ] Cross-cast blacklist bloqueia glyphs incompatíveis em todos os entry points.
- [ ] Migração de config 3.3.4→3.3.5 preserva keys antigas e aplica somente o passo novo.

Fonte upstream: https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9009833

## 31. Atualizações upstream 3.3.6 → 3.3.7 — 10/10/2026

**Versão física comprovada:** `ars_n_spells-3.3.4.jar`, runtime 3.3.4. A seção anterior já cobre **3.3.5** (27/09) e seus fixes de mana payment/affordability, channel, regen/ceiling, curio discounts, cooldown cross-cast, blacklist e config migration. Em 10/10, a última versão publicada NeoForge Minecraft 1.21.1 é **3.3.7 (05/10/2026)**, file ID **9064804**, com **3.3.6** publicada em 03/10 (file ID **9048029**). Não pular 3.3.5 ao promover.

### 3.3.6 — resolução de carrier em casting via Iron's staff
- Corrige **Ars spell vinculada em Iron's spellbook não poder ser lançada ao usar clique direito em Iron's staff**, embora o hotkey funcionasse.
- Durante `casting_implement`, Iron's trata staff como casting item e hand slot; a fonte do spell continua sendo o spellbook equipado. ANS tratava a staff como único carrier e não encontrava a sidecar/spellbook payload.
- A correção deve preservar o **carrier real no spellbook**, usando staff somente como implement, sem debit/cooldown/efeito duplicados.

### 3.3.7 — mana, escolas e sincronização
- Corrige o cálculo de **maximum mana no modo default**: mana derivada de glyphs, tiers de spellbook e equipamentos soma corretamente sem contar buffs de equipamento duas vezes; mundos existentes sincronizam no próximo login, mana faltante regenera normalmente, sem migração manual publicada.
- Reduz updates desnecessários de mana entre servidor/cliente.
- Adiciona **escolha manual de school para custom Ars spells** pelo botão School no Spell Loom; `Automatic` infere de glyphs. A school escolhida afeta bônus de spell power, affinity, progression e discounts Blasphemy; **glyphs ainda governam efeitos, damage types e cooldown category**.
- Alteração de school em scroll existente com Apply **não consome itens**. Escolha de school persiste ao salvar/copiar/bind e projéteis preservam a school original após troca de spell.
- Adiciona tooltips/guide, comandos `/ans school list`, `/ans school show`, comando de operador para editar schools e opção server-side para desativar seleção manual.
- Fundo dos ícones explicitamente cosmético; rename/recolor de spell deixa de contornar prevenção de **duplicação de binding**. Escolhas de school distintas podem ocupar slots separados.
- **Compatibilidade de rede:** release informa expressamente que **cliente e servidor precisam ambos ser 3.3.7**. Não promover só um lado.

### Gate operacional
Validar mana default com glyphs + tier + Curios + equipamentos, os quatro outros modos de mana, relog/mundo antigo, packets; spellbook carrier usado por staff vs tecla, debits/refunds exatamente uma vez e cooldown; School manual/Automatic com Ars Elemental/Ars Elemancy, status de progressão e blacklists; scroll copy/bind/rename/recolor sem dupes; projéteis preservando school, comandos/permissões, servidor desativando manual school; configs antigas, multiplayer e dedicated server.

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9009833 (3.3.5); https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9048029 (3.3.6); https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9064804 (3.3.7).

**Decisão:** auditada cadeia 3.3.4 → 3.3.5 → 3.3.6 → 3.3.7; o JAR físico conhecido não foi modificado.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Ars 'n Spells
- **Último candidato 1.21.1 / NeoForge localizado:** **3.3.7 (NeoForge 1.21.1)**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Revalidar spell registry, glyph/recipe data, networking e integrações Ars Nouveau; não assumir compatibilidade binária apenas pela versão Minecraft.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/ars-n-spells

## Revisão cumulativa auditada — 22/10/2026 — lote 01–10
**Fechamento da cadeia já analisada em profundidade nas seções 26 e 31 do dossier:** instalado 3.3.4; último candidato 1.21.1 NeoForge 3.3.7. Revisão explícita de **todos os incrementos publicados 3.3.5 → 3.3.6 → 3.3.7**:

| Release | Conteúdo relevante |
|---|---|
| 3.3.5 | Payment boundary entre Ars Nouveau e Iron's, controle de débito, affordability durante eventos de cast, refunds, channels com modifiers, mana ceiling/regen, novo cooldown de inscrição, desconto de Curios, blacklist cross-cast, migração de config. |
| 3.3.6 | Recupera carrier correto do spellbook ao usar Iron's staff e clique direito; evita cast negado ou débito incorreto. |
| 3.3.7 | Corrige max mana calculada por equipment/tier/glyph, reduz sync de mana, acrescenta School manual/Automatic no Spell Loom, commands/permissões, preservação de school em scroll/bind/projétil e proteção contra duplicação. A release exige cliente/servidor 3.3.7 em conjunto. |

**Gates:** mana dual pool/LP/refund, channel cost pago exatamente uma vez, carrier staff versus hotkey, caches, migration de configs 3.3.4, scroll duplication/bind, escolas e providers Ars Elemental quando presentes, Curios/JEI, packet compatibility e restart. Upstream GameTests não são QA do modpack; nenhuma versão física foi alterada. Seções 26 e 31 permanecem a referência técnica granular.

Fontes oficiais: https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9009833 ; https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9048029 ; https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9064804.

## 32. Novidades 3.4.0 e 3.4.1 — NeoForge 1.21.1; não instaladas (17/11/2026)

**Base física:** `ars_n_spells-3.3.4.jar`. As seções 26 e 31 já cobrem individualmente as versões 3.3.5, 3.3.6 e 3.3.7; os dois incrementos posteriores disponíveis para **NeoForge 1.21.1** são:

### 3.4.0 (21/10/2026; [CurseForge file 9280543](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9280543))

- **Touch targeting e cast/authority:** os carriers Ars exportados para scroll Iron's, item inscrito ou spellbook vinculado (wheel/hotkey/staff) acertam alvo como no spellbook Ars original. Touch em bloco deixa de contar como falha/cancelar cooldown; miss limpo não gasta recursos, não treina school nem inicia cooldown. Self, Projectile e Sensitive seguem a semântica do alvo; **servidor determina o alvo**, cliente apenas fornece intenção comparável. Scrolls e books legados são tratados sem recriação.
- **Glyphs Iron's importados em Ars Nouveau:** para os dois builds Iron's testados pelo upstream, o autor documenta 111 player spells com 777 glyphs distribuídos por níveis. Cada glyph possui nível/tier e restrições de forma Self/Touch/Projectile/Underfoot; `Amplify`/`Dampen` respeitam faixa válida. Mana e multiplicador de cross-cast são pagos **uma vez**; Iron's mantém learning requirements/cooldowns compartilhados por spell e canais de charged/channelled. Non-player casters não executam glyphs importados. Glyphs de spell desativada ou dependência ausente persistem **dormentes**, sem trocar identidade.
- **Glyph Press:** converte scroll Iron's único e válido em glyph no nível específico; inputs incluem blank plate, Source/gems por tier e scroll. Capacidade 4.000 Source e abastecimento por jars próximos; transações/cancelamento, drops e refunds precisam ser exactly-once, inclusive com hoppers (automação de itens, não início de trabalho). JEI e livro in-game exibem as conversões.
- **Configuração/diagnóstico:** comandos `/ans glyph inspect` e operações administrativas `catalog`, `coverage`, `mappings`, `press <pos>`. Novas chaves server `enable_iron_glyphs`, `enable_glyph_press`, `iron_glyph_mana_bonus_policy`, limites de efeitos e sessões e custo/radius da máquina; datapacks `data/<namespace>/ans_iron_glyphs/`, tag `ars_n_spells:glyph_press_catalysts` e /reload transacional que preserva snapshot anterior quando inválido. Não afirmar tais recursos no 3.3.4 instalado.

### 3.4.1 (14/11/2026; [CurseForge file 9611964](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9611964))

- **Uninscription (#14):** corrige falso reconhecimento do livro como outra fonte de spell; preserva título, capacidade e spells do livro.
- **Gates server-authoritative:** glyphs do Iron's passam a respeitar schools, requisitos de aprendizado, limites de nível e restrições configurados no servidor. Suporte a níveis até **10 apenas quando habilitados**. `Amplify` rejeita cast acima do máximo sem consumir recursos.
- **Bônus e addons:** modifiers de equipamentos/Curios e casting cost se aplicam coerentemente; addons Iron's podem fornecer catálogos próprios, com identidade de glyphs protegida contra remoção/troca de catálogo.
- **Glyph Press:** fixes para receitas com/sem catalysts, catalysts de datapacks, refunds de Source e reload. JEI deve atualizar a lista sem duplicatas ou dados stale.
- **Lifecycle e observabilidade:** melhorias para cast interrompido, dimensão/reconnect, falha de efeito, sincronização e validação. Comandos `/ans glyph report`, `explain`, `validate`, `last`.
- **Obrigatório atualizar ambos os lados:** o autor registra mudanças de protocolo: **cliente e dedicated server devem estar na mesma versão 3.4.1**.

**Riscos e QA necessários:** verificar o conjunto de versões Ars/Iron's e addons do pack, spellbooks/scrolls legados, targeting com permissões, debits/cooldowns exatamente uma vez, Glyph Press/persistência/Source, datapack invalid/reload, JEI e sincronização client/server. Testes upstream não certificam esta instância. **Histórico 3.3.4→3.3.5→3.3.6→3.3.7→3.4.0→3.4.1 auditado; upgrade físico/QA não homologados.**

## Auditoria incremental — Ars 'n Spells 3.4.0, 3.4.1, 3.4.2 (22/11/2026; upstream)

O JAR instalado continua `ars_n_spells-3.3.4.jar` / runtime `3.3.4` na posição física **#046**. As etapas **3.3.5, 3.3.6 e 3.3.7** já estão discriminadas no dossier e não são omitidas.

### 3.4.0 — 21/10/2026, [CurseForge NeoForge 1.21.1 #9280543](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9280543)

Corrige a resolução do `Touch` de Ars spells disparados via scroll/spellbook/implement Iron's: acerto em bloco deve ser cast válido e miss não deve debitar mana, aplicar cooldown ou conceder progresso; resolução de alvo cabe ao servidor. Introduz **spells Iron's como glyphs Ars** com mana, requisitos de aprendizado e cooldown integrados, mantendo glyphs dormentes quando a origem não está presente. O fabricante anunciou **111 spells e 777 glyphs** para o conjunto Iron's testado, sem comprovação de cobertura idêntica no Iron's instalado. O novo **Glyph Press** transforma scrolls em glyphs com Source e catalisadores; defaults publicados: tiers I/II/III com respectivamente 1/2/4 gems e 500/1500/3000 Source, capacidade 4000; cancelar deve devolver insumos. Adiciona configurações de Imported Iron's Glyphs, `data/<namespace>/ans_iron_glyphs/`, tag `ars_n_spells:glyph_press_catalysts`, comandos `/ans glyph inspect/catalog/coverage/mappings/press` e integrações com receitas/JEI. Inspecionar a semântica real do candidato antes de atualizar a economia.

### 3.4.1 — 14/11/2026, [CurseForge NeoForge 1.21.1 #9611964](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9611964)

Corrige uninscription sem confundir spellbook/carrier ou perder dados. Importação respeita escolas, limites server-side, restrições de aprendizado, nível de glyph até **10**, extensões de addon e regras `Amplify`; reforça cálculo de custos/Curios/equipamento. Corrige refund/reload de Glyph Press, estabilidade de identificadores persistentes de glyphs e limpeza de casts interrompidos. JEI volta a atualizar receitas após `/reload` sem duplicação; acrescenta diagnósticos `/ans glyph report/explain/validate/last`. Requer versões de cliente e servidor coordenadas.

### 3.4.2 — 19/11/2026, [CurseForge NeoForge 1.21.1 #9699893](https://www.curseforge.com/minecraft/mc-mods/ars-n-spells/files/9699893)

Redesenha o navegador de glyphs importados, agrupando por spell original, com bookmark, filtros de mod/school/tier, favoritos e modos pessoais **Organized, Individual Levels e Hidden**; seção Dormant e catálogo anunciado de **1110 glyphs** (dez níveis, sujeito a config). Ajusta Virtue Ring/Blood Magic, LP/Virtue Aura, mana Ars no modo HYBRID, display, escolas, cooldown, cópia/IDs e fluxo Glyph Press em cenas de dimensão/desconexão/fake players. O upstream afirma executar **372 cenários de teste**, sem qualquer teste local. Cliente e servidor devem estar na mesma versão 3.4.2.

**Conflito explícito entre fontes oficiais:** o texto distribuído com 3.4.2 afirma que **3.4.1 não saiu separadamente** e contém frase de pré-lançamento; os **dois arquivos 3.4.1 e 3.4.2 efetivamente publicados** no CurseForge contradizem a afirmação. Ambas as publicações foram registradas sem inventar resolução do conflito.

**Gate de upgrade:** conferir metadata/JarJar e dependências, catalogação face Iron's 3.16.3 e Ars 5.13.1, Source, mana dos cinco modos, cobrança única, refunds, datapack/JEI reload, save/scroll migration, controle client/server, Curios, addons e multiplayer. Nenhum upgrade/QA foi realizado; v3.3.4 e categorias mantidos.

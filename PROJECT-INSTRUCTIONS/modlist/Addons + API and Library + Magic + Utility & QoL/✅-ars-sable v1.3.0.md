# Ars Sable — 1.3.0

## Propriedades vigentes — 01/12/2026

- **Mod:** Ars Sable
- **Arquivo JAR instalado (declarado):** `ars_sable-1.21.1-1.3.0.jar`
- **Versão instalada declarada:** `1.3.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #049.
- **Categoria CurseForge / pasta:** Addons + API and Library + Magic + Utility & QoL.
- **Atualização/Status:** `1.2.1` → `1.3.0`.
- **Estado no pack:** instalação declarada pelo usuário; sem nova inspeção física.
- **Estado da pesquisa:** publicações identificadas; deltas e lacunas documentados na seção vigente; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** consultar contrato vigente abaixo; mínimos novos não inferidos, nenhuma pendência de dependência bloqueia a sincronização.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9737994
- **Procedência:** declaração do usuário, publicações oficiais e histórico upstream quando indicado; sem novos hashes ou metadata binária.

## Auditoria incremental e contrato vigente

1.3.0 (21/11): novo glyph Target Simulated Level permite aplicar força ao sublevel simulado inteiro com Gravity, Knockback, Launch, Leap, Pull e Rotate. Não confundir força sobre corpo físico com dano/efeito de entidade individual. Testar direção, escala, autoridade server, repetição, energia e lifecycle Sable; não inferir fórmula de força ou IDs de registro. Ars Nouveau 5.14.0 no índice; compatibilidade exata com este release e Sable 2.0.5 não demonstrada.

## Histórico documental preservado

> O conteúdo abaixo corresponde às versões e auditorias anteriores. Afirmações de instalação, dependências, mecânicas, status e gates antigos são históricas; prevalecem as propriedades e mudanças vigentes acima. Não interpretar como QA da nova versão.

# Ars Sable — versão 1.2.1 (atualização declarada em 22/11/2026)

> **Estado vigente — 22/11/2026:** versão `1.2.1`, JAR oficial `ars_sable-1.21.1-1.2.1.jar`, **instalação declarada pelo usuário**; [CurseForge file 9642466](https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9642466). Posição histórica preservada. A confirmação deriva do pedido, não de novo dump do diretório local.

> **Mudanças e dependências:** Cadeia 1.1.3, 1.1.4, 1.2.0 e 1.2.1 auditada. Fixes de câmera Scryer, Starbuncles e sublevels; 1.2.0 introduz glyph Miniaturize (sublevel em item); 1.2.1 atualiza compatibilidade com Ars Nouveau. Ranges Ars/Sable serão reconciliados no lote dos respectivos providers, sem bloqueio documental. Notas anteriores sobre 'não instalado' descrevem o estado **anterior a esta sincronização**; não substituir por alegação de smoke test.


> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#49**: `ars_sable-1.21.1-1.1.2.jar`, mod id `ars_sable`, runtime `1.1.2`, SHA-1 `df43ad58fb9ca3b7acf7f62dc97ed75fd6da3da8`.

> **Reauditoria física — 19/09/2026.** JAR top-level reconfirmado na modlist física atual: `ars_sable-1.21.1-1.1.2.jar`, versão `1.1.2`. A URL da própria página Notion foi removida; o conteúdo canônico foi preservado.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na exportação:** Instalado — Dossiê completo
- **Autoridade física usada:** `modlist(1).txt` de 22/09/2026 — autoridade física atual
- **Data da exportação:** 2026-09-09

## Propriedades do banco

- **Mod:** Ars Sable
- **Arquivo JAR instalado (declarado pelo usuário):** `ars_sable-1.21.1-1.2.1.jar` — arquivo oficial CurseForge 9642466.
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `1.2.1`; declaração expressa do usuário em 22/11/2026.
- **Estado no pack:** `1.2.1` instalado **conforme declaração do usuário**, sincronizado no inventário documental GitHub; JAR novo não lido diretamente no computador.
- **Estado da pesquisa:** histórico incremental já auditado e versão de distribuição identificada; execução do pack e compatibilidade global não testadas.
- **Decisão:** Manter
- **Categoria:** Magia, Compat, QoL
- **Função:** Bridge espacial Ars Nouveau↔Sable: adapta Source Jar/SourceManager, Storage Lectern, pathfinding/logística, Mob Jar, Planarium, warp portals/scrolls, projectiles, scrying/camera e renderização a sublevels/physics objects.
- **Dependências:** Ars Nouveau 5.13.1 + Sable 2.0.5 físicos. Metadata da bridge aceita ranges abertos, mas a build 1.1.2 foi desenvolvida contra Sable 1.2.2; compatibilidade comportamental 2.x permanece pendente de runtime QA.
- **Sobreposição:** Bridge específica Ars↔Sable. Não substitui Ars Nouveau nem Sable e não cria Source/physics próprios. Evitar dupla projeção espacial com outras bridges e preservar provider-native ownership.
- **Compatibilidade/Riscos:** RISCO ACEITO/VALIDAÇÃO OBRIGATÓRIA: Ars Sable 1.1.2 foi compilado contra Sable 1.2.2 e usa 29 mixins dirigidos a internals; o pack usa Sable 2.0.5. Validar startup, Source/storage, warp, Planarium, pathfinding, render/client boundary e assembly lifecycle; fail-closed para contracts não testados.
- **Observações (estado vigente declarado):** distribuição `ars_sable-1.21.1-1.2.1.jar` / `1.2.1`, CurseForge 9642466. Antigos nomes de JAR, hashes e versões descritos nas demais seções representam snapshots históricos, não o pedido atual.
- **Procedência:** posição física herdada do snapshot de setembro de 2026; versão vigente declarada no pedido de 22/11/2026, filename de [CurseForge, arquivo 9642466](https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9642466). Sem hash da cópia local nova ou teste runtime.
- **Fonte:** https://github.com/baileyholl/ars-sable
- **Atualização/Status:** 22/11/2026 — `1.1.2` → `1.2.1` confirmado pelo pedido do usuário para atualização do inventário. Cadeia 1.1.3, 1.1.4, 1.2.0 e 1.2.1 auditada. Fixes de câmera Scryer, Starbuncles e sublevels; 1.2.0 introduz glyph Miniaturize (sublevel em item); 1.2.1 atualiza compatibilidade com Ars Nouveau. Ranges Ars/Sable serão reconciliados no lote dos respectivos providers, sem bloqueio documental.
- **Histórico da decisão:** Manter com risco aceito/validação obrigatória. Em 07/09/2026 a ficha foi reconstruída contra o commit exato 1.1.2; metadata aceita Sable \>=1.0, mas o salto do build target 1.2.2 para runtime físico 2.0.5 não foi tratado como prova automática de compatibilidade.
- **Data da última decisão:** 2026-09-07

> 🧭 **PADRÃO ALEX'S MOBS — DOSSIÊ OPERACIONAL EXAUSTIVO.** Runtime físico: `ars_sable-1.21.1-1.1.2.jar`, mod id `ars_sable`, NeoForge 1.21.1. A auditoria está fixada no commit upstream **`1fd83f3a998e3a41b5a21d0d6529140a0b0a55ba`**, cujo `gradle.properties` declara `1.1.2`. Ars Sable é uma **bridge espacial Ars Nouveau ↔ Sable**: projeta posições entre sublevels e mundo, preserva conexões e adapta storage, Source, warp, Planarium, pathfinding, projectiles, Mob Jar e renderização. Não adiciona Source paralelo nem physics engine próprio.

## 1. Identidade e version pin
- **Mod:** Ars Sable.
- **JAR:** `ars_sable-1.21.1-1.1.2.jar`.
- **Runtime:** `1.1.2`.
- **Mod id:** `ars_sable`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Commit upstream exato:** `1fd83f3a998e3a41b5a21d0d6529140a0b0a55ba`.
- **Decisão:** **Manter**, com validação obrigatória de compatibilidade contra o Sable físico atual.

## 2. Dependências e versão real do stack
A build 1.1.2 foi desenvolvida contra:
- Ars Nouveau `5.11.7.1354`;
- Sable `1.2.2`.

O metadata da própria release declara ranges:
- Ars Nouveau `[5.11.7,)`;
- Sable `[1.0,)`;
- Minecraft `[1.20.6,1.21.2)`.

No pack atual:
- Ars Nouveau = **5.13.1**, dentro do range;
- Sable = **2.0.5**, também aceito formalmente pelo range `[1.0,)`, mas muito além do build target 1.2.2.

Portanto o loader pode aceitar o stack, porém **compatibilidade binária/comportamental com Sable 2.0.5 exige runtime test**; não é correto transformar o range aberto em prova de comportamento perfeito.

## 3. Conteúdo próprio
O `ModBlockRegistry` 1.1.2 cria registries de blocks, block entities e items, mas `onBlockItemsRegistry()` está vazio e a árvore não registra uma linha de gameplay própria. O valor do addon está nos adapters, mixins, tracking data e networking.

Consequência: Ars Sable é **bridge**, não provider de conteúdo mágico nem físico independente.

## 4. Mixin footprint — 29 pontos direcionados
A configuração 1.1.2 registra **24 mixins common + 5 client-only**, organizados por domínio.

### Common — 24
**Assembly/Sable**
- `SubLevelAssemblyHelperMixin`

**Camera/tracking comum**
- `ICameraMountableMixin`
- `ScryerCameraMixin`
- `SubLevelTrackingSystemMixin`

**Entities/projectiles**
- `EntityFlyingItemMixin`
- `BookwyrmSublevelTrackingMixin`
- `EntityFollowProjectileMixin`
- `WhirlisprigSublevelTrackingMixin`
- `WixieSublevelTrackingMixin`

**Mob Jar**
- `MobJarTileMixin`

**Pathfinding/storage goals**
- `AbstractPathJobMixin`
- `AdvancedNavigateMixin`
- `BookwyrmRandomStorageVisitGoalMixin`
- `BookwyrmTransferGoalMixin`

**Planarium**
- `DimBoundaryMixin`
- `PlanariumTileMixin`

**Source**
- `SourceJarMixin`

**Storage**
- `CraftingLecternBlockMixin`
- `StorageLecternTileMixin`

**Spatial utilities**
- `BlockPosUtilMixin`
- `ParticleUtilMixin`

**Warp**
- `PortalTileMixin`
- `StableWarpScrollMixin`
- `WarpScrollMixin`

### Client-only — 5
- `CameraControllerMixin`
- `ClientHandlerMixin`
- `ArcanePedestalRendererMixin`
- `MobJarRendererMixin`
- `PlanariumRendererMixin`

A separação client/common é crítica para dedicated server.

## 5. Sublevel observer e lifecycle
Quando `ForgeSableSubLevelContainerReadyEvent` dispara, Ars Sable adiciona um `SableSublevelObserver` ao container. A bridge observa lifecycle dos sublevels para atualizar posições/tracking usados pelos sistemas Ars.

Integrações próprias não devem manter um segundo mapa espacial paralelo sem razão comprovada.

## 6. Source Jar em sublevels
`SourceJarMixin` faz `SourceJarTile` implementar `BlockEntitySubLevelActor`.

Durante tick do sublevel:
- cria/renova um `SableSourceProvider` quando ausente/inválido;
- registra esse provider no `SourceManager` do Ars;
- o provider considera válido o Source tile quando Sable identifica que o block entity está contido em objeto/sublevel;
- `getCurrentPos()` projeta a posição do jar **para fora do sublevel** usando `Sable.HELPER.projectOutOfSubLevel`.

Resultado: Source continua sendo o Source real do Ars; somente sua posição espacial é adaptada.

## 7. Source authority
`SableSourceProvider` implementa `ISpecialSourceProvider`, devolvendo o mesmo `ISourceTile` Ars. Portanto:
- não há novo tanque de Source;
- não há conversão para energia Sable/Create;
- não há cópia de saldo;
- a bridge só permite que o `SourceManager` enxergue corretamente o provider móvel.

Qualquer addon que copie Source para estado próprio cria risco de dupe.

## 8. Storage Lectern e posições persistentes
`StorageLecternTileMixin` torna o lectern um `TrackedWorldPositionBlockEntity` e adiciona um UUID persistente `ars_sable_tracking_id`.

Fluxos confirmados:
- salva/carrega o tracking UUID em NBT;
- restaura posições rastreadas em `onLoad`;
- sincroniza após conexão inicial/final e após adicionar handler;
- acompanha `mainLecternPos` + handlers conectados;
- quando uma posição muda, substitui o endereço antigo pelo novo;
- recria `BlockCapabilityCache<ItemHandler>` no novo local;
- limpa `transferTasks` stale;
- força `updateItems`/invalidation;
- deduplica handler positions.

Isso permite que storage conectado sobreviva à transformação mundo↔sublevel e ao movimento físico sem continuar apontando para coordenadas antigas.

## 9. Bookwyrm e logística
A build contém adaptações específicas para:
- Bookwyrm sublevel tracking;
- random storage visit goal;
- transfer goal;
- path job/navigator avançado.

O objetivo é manter logística/visitação de storage coerente quando destinos estão em espaço Sable. Não assumir que qualquer mob arbitrário ganha pathfinding cross-sublevel; o suporte é direcionado.

## 10. Whirlisprig e Wixie tracking
Existem mixins dedicados a Whirlisprig e Wixie para sublevel tracking. Isso confirma que automação desses mobs recebe adaptação específica, mas não autoriza afirmar suporte automático a toda entidade de addon Ars.

## 11. Starbuncle/pathfinding
A documentação do projeto descreve correção de pathfinding de Starbuncles em espaços físicos. No source 1.1.2, a camada genérica de path navigation (`AbstractPathJobMixin`/`AdvancedNavigateMixin`) compõe esse suporte. Em teste do pack, validar Starbuncle especificamente, além de Bookwyrm/Whirlisprig/Wixie.

## 12. Warp Portal — projeção real de coordenadas
`PortalTileMixin` intercepta o Portal Ars em três pontos:
1. ao configurar portal por Warp Scroll, registra o destino global para tracking;
2. teleport no mesmo dimension projeta `(x,y,z)` pela helper Sable antes de `Entity.teleportTo`;
3. cross-dimension recria `DimensionTransition` com posição projetada;
4. o `PacketWarpPosition` enviado ao cliente também recebe coordenadas projetadas.

Isso mantém server teleport e client correction na mesma posição física.

## 13. Warp Scroll e Stable Warp Scroll
A build possui mixins separados para `WarpScroll` e `StableWarpScroll`, além de `WarpSublevelTargetData`. O objetivo é preservar/resolver destinos que foram vinculados em sublevel, inclusive quando esse espaço não está carregado na forma convencional.

O changelog 1.1.2 confirma especificamente a correção de **warp portals e scrolls que enviavam para localização incorreta quando o sublevel estava unloaded**.

## 14. Planarium e DimBoundary
Mixins em `PlanariumTile` e `DimBoundary`, `PlanariumHelpers`, tracking data e render mixin tornam vínculos espaciais do Planarium conscientes do sublevel.

O changelog 1.1.2 confirma outra mudança específica: **Planariums passam a persistir conexões vinculadas entre assembly de sublevel**.

Portanto esta é funcionalidade da release instalada, não inferência de versão futura.

## 15. Tracked position data
A árvore 1.1.2 possui estruturas persistentes próprias:
- `SublevelPosData`;
- `TrackedBlockEntityPosData`;
- `TrackedPosIndex`;
- `WarpSublevelTargetData`.

Elas armazenam correspondências/targets necessários para reendereçar objetos Ars quando a geometria Sable muda. Não são um segundo world-save de conteúdo Ars; guardam metadados de localização/bridge.

## 16. Mob Jar
`MobJarTileMixin` + `MobJarHelpers` adaptam Mob Jar a sublevels; o renderer possui mixin client-only separado. Isso evita tratar posição/render do conteúdo do jar como coordenada estática de mundo principal.

## 17. Projectiles e flying items
A release modifica:
- `EntityFlyingItem`;
- `EntityFollowProjectile`.

Helpers dedicados ajustam comportamento/tracking em espaço Sable. Isso é especialmente importante para spells/projectiles lançados de/para estruturas móveis: causalidade do spell continua Ars, enquanto posição/seguimento é adaptada à física espacial.

## 18. Scrying e câmera
A build contém suporte direcionado para câmera/scrying em sublevels:
- `ScryerCameraMixin`;
- `ICameraMountableMixin`;
- `SubLevelTrackingSystemMixin`;
- client `CameraControllerMixin`/`ClientHandlerMixin`;
- `ScryerHelpers` e `SublevelCamera`.

Câmera/render é client-side; target/posição real continuam dependentes do estado sincronizado do servidor/Sable.

## 19. Rendering em espaços físicos
Client-only mixins cobrem:
- Arcane Pedestal renderer;
- Mob Jar renderer;
- Planarium renderer.

`SublevelItemRenderHelper` auxilia transformação da posição visual. Isso corrige apresentação sem criar authority de gameplay no cliente.

## 20. Partículas e BlockPos utilities
`BlockPosUtilMixin` e `ParticleUtilMixin` adaptam utilitários que normalmente assumem coordenadas vanilla. Em sublevels móveis, uma partícula correta visualmente não prova que a operação server-side atingiu o alvo correto; ambos os caminhos precisam ser testados.

## 21. Assembly/disassembly
`SubLevelAssemblyHelperMixin` participa do ciclo de assembly do Sable. Como a release 1.1.2 também persiste tracked positions e Planarium links, assembly/disassembly é um lifecycle crítico:
- não perder vínculos;
- não duplicar Source/inventários;
- não conservar coordenadas antigas;
- não reexecutar operações já concluídas.

## 22. GameTests incluídos no source 1.1.2
A árvore da release inclui suites específicas:
- `PlanariumPosTests`;
- `StorageLecternTests`;
- `TrackedBlockEntityPosDataTests`;
- `WarpPortalTests`.

Esses testes upstream são evidência de quais áreas o próprio addon considera críticas. Não equivalem a CI do modpack atual; precisam ser complementados por smoke/integration contra Sable 2.0.5 e Ars 5.13.1.

## 23. Compatibilidade Sable 2.0.5 — estado correto
Fatos:
- build target Ars Sable 1.1.2: **Sable 1.2.2**;
- metadata aceita **Sable `[1.0,)`**;
- pack físico: **Sable 2.0.5**.

Conclusão operacional: **carregamento é permitido pelo metadata, mas compatibilidade funcional completa não está provada apenas por isso**. Como o addon usa vários mixins em internals espaciais, update major de Sable é superfície de risco real.

Estado: **Manter / validação obrigatória**, fail-closed para qualquer integração própria que dependa de comportamento não testado.

## 24. Authority e ownership
- **Ars Nouveau:** Source, SourceManager, Storage Lectern, Mob Jar, Planarium, Portal/Warp, entities/spells.
- **Sable:** sublevels, transforms, containment, physics object lifecycle.
- **Ars Sable:** projeção/tracking/adapters entre os dois.

Não duplicar Source, physics state, target coordinates nem position index em outro mod sem necessidade arquitetural comprovada.

## 25. Riscos
1. mixin incompatível com internals Sable 2.0.5;
2. stale tracked position após assembly/disassembly;
3. Source Jar duplicado ou invisível ao SourceManager;
4. Storage Lectern apontando para handler antigo;
5. warp para coordenada original em vez de posição projetada;
6. sublevel unloaded resolvido incorretamente;
7. Planarium perder vínculo após assembly/restart;
8. Bookwyrm/Starbuncle/Wixie/Whirlisprig navigation desync;
9. projectile/flying item seguir coordenadas erradas;
10. client renderer/camera carregado indevidamente em dedicated server;
11. duas bridges espaciais corrigindo a mesma posição duas vezes.

## 26. Matriz de validação do pack
- boot client + dedicated server com Ars Nouveau 5.13.1 + Ars Sable 1.1.2 + Sable 2.0.5;
- confirmar nenhum mixin failure no startup;
- Source Jar dentro de sublevel: geração/transfer/lookup;
- relay/jar mundo↔sublevel e sublevel↔sublevel quando suportado;
- Storage Lectern com handlers antes/depois de assembly;
- Bookwyrm transfer e random visit;
- Starbuncle pathfinding;
- Wixie/Whirlisprig tracking;
- Warp Portal mesmo dimension;
- Warp Portal cross-dimension;
- Warp Scroll + Stable Warp Scroll com target carregado e unloaded;
- Planarium bind, assembly, unload, reload e restart;
- Mob Jar dentro de espaço móvel;
- projectile/flying item entre espaços;
- Scryer camera em sublevel;
- render de Arcane Pedestal/Mob Jar/Planarium;
- death/logout/reconnect/dimension change quando há warp/camera ativos;
- server stop durante objeto montado;
- verificar ausência de Source/item dupe.

## 27. Fontes
- Modlist física do projeto, 07/09/2026: Ars Sable 1.1.2 e Sable 2.0.5.
- Guia consolidado de Magia do projeto.
- Source oficial `baileyholl/ars-sable`, commit exato `1fd83f3a998e3a41b5a21d0d6529140a0b0a55ba` (1.1.2).
- `gradle.properties`, `neoforge.mods.toml`, `ars_sable.mixins.json`, `SourceJarMixin`, `SableSourceProvider`, `StorageLecternTileMixin`, `PortalTileMixin`, `changelog.md` e suites GameTest da release.

## Preservação literal de serialização do Notion

- metadata aceita **Sable ****`[1.0,)`**;

> A linha acima é preservada literalmente para paridade de migração. A formulação técnica equivalente já existente no corpo principal permanece válida.

## 28. Histórico upstream 1.1.2 → 1.1.4 — não instalado
A authority física continua em **1.1.2**. O source oficial mostra as releases **1.1.3** em 27/09/2026 e **1.1.4** em 28/09/2026.

### 1.1.3
- corrige **Scryer camera rotation em sublevel**.

### 1.1.4
- corrige pathing/movimento quando **Starbuncles ficam presos próximos a sublevels** (`moveAwayFromXYZ`);
- corrige **crash com force-loaded sublevels**.

Esses fixes atacam exatamente surfaces já classificadas como de alto risco no dossiê 1.1.2: câmera/scrying, Starbuncle pathfinding, sublevel observer e lifecycle. Eles não provam compatibilidade total com Sable 2.0.5; o runtime físico continua sendo uma bridge compilada originalmente contra uma linha Sable anterior, e a atualização só deve ser promovida após runtime QA.

Gate de promoção: Scryer camera em ship/sublevel e mundo, Starbuncle próximo a bordas/sublevels, force-load/unload/reload, Source/storage/warp, Planarium, projectiles, assembly/disassembly, dedicated server e restart com objetos montados.

**Fontes GitHub upstream:** `baileyholl/ars-sable`, `gradle.properties` (`mod_version=1.1.4`), `changelog.md`, commits `b3ecf39b8bdb24b14e8fad6f0daf0c352ab3261e`, `f3b08118e34ad68d0f7f154050c63c551d70f873`, `ff50aa1423285029b23e56a948de29181ad379a7`, `f72c2e745c11f0a6edde78975f989d1d7e153604` e `7ab836e4beb777783b4f9b72a7c9d0e9b2f29e93`.

> **Atualização/Status — valor histórico preservado do Notion:** PADRÃO ALEX'S MOBS REVALIDADO EM 11/09/2026 — reconciliação final física #49: `ars_sable-1.21.1-1.1.2.jar` / `1.1.2` conferidos contra a modlist atual; risco Sable build-target 1.2.2 → runtime 2.0.5 preservado, sem aprovação automática de compatibilidade.

## 29. Revalidação upstream — 10/10/2026

O estado físico canônico permanece **`ars_sable-1.21.1-1.1.2.jar` / 1.1.2**, sobre Sable 2.0.5. Foi reconferida a linha pública NeoForge 1.21.1 de Ars Sable: **1.1.4** continua sendo a última release localizada até 10/10/2026; não foi encontrada uma 1.1.5 publicada nessa linha.

O histórico entre a versão física e a mais recente já está coberto na seção 28, que deve ser preservada: **1.1.3** corrige rotação da câmera Scryer em sublevel; **1.1.4** corrige Starbuncles presos próximos a sublevels e crash com sublevels force-loaded. Não transformar a data desta revalidação em alegação de atualização nova.

**QA antes de eventual promoção:** Scryer camera/observer em sublevel, mudanças de orientação e plano de referência; Starbuncles com pathing nas bordas; force-loaded/unloaded ships; Ars storage/source, assembly/disassembly, passageiros/projéteis; client e dedicated server; save e restart. O Sable do pack continua em 2.0.5 no snapshot, e qualquer upstream de Sable posterior é escopo distinto e exige validação própria.

**Fonte:** https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/all

**Estado:** versão upstream já documentada; 1.1.2 segue como física. Nenhum teste executado.

## Auditoria incremental upstream — Ars Sable 1.2.0 → 1.2.1 (22/11/2026; não instaladas)

**Instalado:** #049 `ars_sable-1.21.1-1.1.2.jar`, versão `1.1.2`; no último snapshot do pack, Sable 2.0.5 e Ars Nouveau 5.13.1. As releases anteriores **1.1.3** e **1.1.4** já foram auditadas neste dossier.

**1.2.0 — 03/10/2026:** a [publicação oficial NeoForge 1.21.1, CurseForge 9052149](https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9052149), introduz o glyph **Miniaturize**, que transforma um **Sable sublevel em item**. Isso pode mudar diretamente a representação/persistência de estruturas físicas, e exige verificação de ownership, inventário, serialização e integridade de objetos no mundo.

**1.2.1 — 16/11/2026:** a [publicação oficial NeoForge 1.21.1, CurseForge 9642466](https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9642466), informa **compatibilidade com a versão mais recente de Ars Nouveau**. A nota não especifica novos métodos, o número mínimo de Ars ou mudanças detalhadas de API; **não presumir** que o Ars 5.13.1 físico satisfaça o requisito sem metadata/QA.

**Separação de fontes/versionamento:** o [`changelog.md` na branch principal do repositório oficial](https://github.com/baileyholl/ars-sable/blob/main/changelog.md) também menciona um `Target Simulated Level Glyph` e efeitos de força sobre níveis inteiros (Gravity/Knockback/Launch/Leap/Pull/Rotate), mas esse texto **não apresenta pin inequívoco** para as distribuições 1.2.0 ou 1.2.1: **não** atribuir o recurso a nenhum desses JARs sem correspondência de build verificada.

**Gates:** backup de saves, serialização e recall de sublevels convertidos em item, tentativas de duplicação/perda, contas/permissões multiplayer, lançamento em sublevel, force loading/reload, Starbuncles e Source/warp/Planarium; manifest/ABI com Sable 2.0.5 e Ars 5.13.1. **Version pin e categoria atual preservados; nenhum JAR novo instalado ou teste executado.**


## Sincronização declarada da instalação — 22/11/2026

**Atualização documental:** `1.1.2` → `1.2.1`; JAR oficial `ars_sable-1.21.1-1.2.1.jar`; registro da versão como instalada por **declaração expressa do usuário**. As seções históricas sobre a versão antiga permanecem para rastreabilidade, mas seus termos 'atual'/'não instalado' são anteriores ao pedido.

**Resumo técnico auditado:** Cadeia 1.1.3, 1.1.4, 1.2.0 e 1.2.1 auditada. Fixes de câmera Scryer, Starbuncles e sublevels; 1.2.0 introduz glyph Miniaturize (sublevel em item); 1.2.1 atualiza compatibilidade com Ars Nouveau. Ranges Ars/Sable serão reconciliados no lote dos respectivos providers, sem bloqueio documental.

**Requisitos entre lotes:** divergências de dependências no inventário escrito devem ser revisadas quando o respectivo provider chegar à sua vez, sem bloquear a atualização documental deste item. Não afirmar que o conjunto inteiro foi executado/testado ou que o JAR novo foi obtido da instalação local.

**Fonte da distribuição:** https://www.curseforge.com/minecraft/mc-mods/ars-sable/files/9642466

# FTB Library (NeoForge) — 2101.1.41

## Propriedades vigentes — 08/12/2026

- **Mod:** FTB Library (NeoForge)
- **Arquivo JAR instalado (declarado):** `ftb-library-neoforge-2101.1.41.jar`
- **Versão instalada declarada:** `2101.1.41` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #289.
- **Categoria CurseForge / pasta:** API and Library (estrutura preexistente preservada).
- **Atualização/Status:** 2101.1.40 → 2101.1.41.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** Artefato e changelog oficiais CF, catálogo identifica .41 como sucessora de .40 para NeoForge 1.21.1.
- **Dependências / Compatibilidade/Riscos:** FTB XMod Compat >=21.1.13 era requisito da linha anterior; confirmar mínimo da nova build, sem veto à atualização. Reconciliar item 52 e consumidores FTB, sem homologação ABI/runtime. Dependências aguardando sincronização documental não bloqueiam esta atualização.
- **Fonte:** [Publicação oficial](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/10116940).
- **Procedência:** declaração do usuário e fontes de publicação; sem hash/metadata local novo.

## Auditoria incremental e contrato vigente

2101.1.41 (07/12/2026): reforma do motor de layout GUI, com implementações horizontal, vertical, flow, grid e stack, hints de flex, margens e limites de tamanho, dimensionamento top-down/bottom-up; mantenedor declara retrocompatibilidade com FTB Quests/Chunks. Comando /ftblibrary test_layout_screen somente em ambiente dev. F3+B debug funciona com modal aberto e mostra posição relativa e cor de debug; ConfirmationModal e métodos BaseScreen novos, modais de entrada exigem Escape/Close em vez de clique externo. Corrige tint e sync de PartIcon nine-slice, highlights atrás de modal e substituição de seleção em TextBox quando texto digitado coincide com começo da seleção. Testar layouts legados/novos, redimensionamento, focus, modais, tooltips, networking PartIcon, FTB Quests/Chunks.

## Histórico documental preservado

> Os registros abaixo são históricos; versões e estados anteriores não substituem os campos vigentes. Sem homologação física da nova versão.

## Registro anterior — FTB Library (NeoForge) — 2101.1.40 (instalação declarada em 22/11/2026)

> **Versão vigente declarada pelo usuário:** 2101.1.36 → **2101.1.40**, arquivo oficial `ftb-library-neoforge-2101.1.40.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9650381)). O novo JAR local e seu metadata/SHA não foram inspecionados nesta sessão.

> **Deltas da cadeia de publicações:** Cadeia .37–.40 auditada: permissões de configuração elevadas 2→4, filtro JEI, quebra de API CurrencyProvider int→long, correção da versão declarada de XMod Compat e adição de WebP, widgets, ícones, modais e opções file-only.

> **Dependências pendentes:** FTB XMod Compat >=21.1.13 exigido desde .38; snapshot registra 21.1.11. Dependência aguardando sincronização documental posterior, sem impedir atualização. Outros consumidores FTB requerem conciliação de ABI.

> **Compatibilidade e QA:** Mudanças em permissionamento, tipos CurrencyProvider, networking/config, UI e assets; testes de cliente/servidor não executados.

> **Leitura do histórico:** referências antigas a versão 'física atual', 'instalada' ou 'não instalada' abaixo descrevem o snapshot e a auditoria anterior, não o estado documental declarado agora. A posição física 289 e o JAR antigo `ftb-library-neoforge-2101.1.36.jar` são mantidos como rastreabilidade.


## Propriedades do registro

- **Mod:** FTB Library
- **Arquivo JAR instalado (declarado pelo usuário):** `ftb-library-neoforge-2101.1.40.jar` — publicado no [CurseForge](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9650381); arquivo local não relido.
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `2101.1.40` (antes `2101.1.36`; metadata da nova build não extraído).
- **Categoria:** Biblioteca
- **Decisão:** Sem decisão
- **Estado da pesquisa:** versão-alvo e artefato oficial confirmados; publicações intermediárias documentadas nas seções históricas; binário e QA pendentes.
- **Estado no pack:** `2101.1.40` instalado segundo declaração do usuário; documentação sincronizada, sem inspeção local.
- **Fonte:** https://github.com/FTBTeam/FTB-Library/tree/1.21.1/main
- **Função:** Core/biblioteca do ecossistema FTB: UI/widgets/panels/sidebar, configuração e SNBT, networking/sync, NBT editor, registry/resource selectors, text/icons/math e APIs compartilhadas pelos consumidores vigentes FTB Quests, Teams, Ultimine e XMod Compat.
- **Dependências:** FTB XMod Compat >=21.1.13 exigido desde .38; snapshot registra 21.1.11. Dependência aguardando sincronização documental posterior, sem impedir atualização. Outros consumidores FTB requerem conciliação de ABI.
- **Compatibilidade/Riscos:** Mudanças em permissionamento, tipos CurrencyProvider, networking/config, UI e assets; testes de cliente/servidor não executados.
- **Sobreposição:** Infraestrutura compartilhada, não substituto de FTB Quests/Teams/Chunks/Ultimine. Pode sobrepor visualmente tooltips/sidebar/UI de outros mods; item_modname é false por default justamente porque outros mods costumam adicionar esse tooltip.
- **Observações vigentes:** arquivo publicado `ftb-library-neoforge-2101.1.40.jar` declarado instalado, sem SHA local; snapshot 2101.1.36 apenas histórico.
- **Procedência:** posição histórica #289, declaração de atualização em 22/11/2026 e [publicação oficial](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9650381); nenhum arquivo local novo foi lido.
- **Atualização/Status:** 22/11/2026 — `2101.1.36` → `2101.1.40`; Cadeia .37–.40 auditada: permissões de configuração elevadas 2→4, filtro JEI, quebra de API CurrencyProvider int→long, correção da versão declarada de XMod Compat e adição de WebP, widgets, ícones, modais e opções file-only.
- **Data da última decisão:** 2026-08-26

> **Snapshot físico histórico — 24/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #289: JAR `ftb-library-neoforge-2101.1.36.jar`, mod id `ftblibrary`, runtime `2101.1.36`, SHA-1 `07b5bf1c6ac5160a6cfe1b39ed8c1465dc151b00`.

<callout icon="🔎" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `ftb-library-neoforge-2101.1.36.jar`, mod id `ftblibrary`, versão instalada `2101.1.36`, Minecraft 1.21.1 / NeoForge. O source detalhado foi auditado enquanto a linha 1.21.1 correspondia à 2101.1.35; o delta 2101.1.36 é atribuído ao changelog oficial, sem projetar source não revalidado. FTB Library é infraestrutura compartilhada: **não é autoridade sobre quests, teams, claims ou ultimine**; esses domínios pertencem aos mods consumidores.
</callout>

## 1. Identidade, versão e authority

- **Mod:** FTB Library.
- **JAR físico:** `ftb-library-neoforge-2101.1.36.jar`.
- **Mod id:** `ftblibrary`.
- **Versão instalada:** `2101.1.36`.
- **Minecraft / loader:** 1.21.1 / NeoForge.
- **Source audit:** a árvore 1.21.1 foi auditada detalhadamente em 2101.1.35; para 2101.1.36, os dois deltas atribuídos nesta ficha vêm do changelog oficial da release.
- **Papel:** biblioteca/core do ecossistema FTB, fornecendo UI/widgets, configuração/SNBT, networking, registry utilities, sidebar, seleção de recursos, NBT editing, ícones/text, math/utilities e abstrações consumidas por outros mods FTB.
- **Authority:** FTB Library é dona dos seus contratos de biblioteca, protocolos e componentes de UI. FTB Quests continua autoridade sobre quests; FTB Teams sobre equipes; FTB Ultimine sobre vein mining.

## 2. Papel no modpack

FTB Library sustenta vários mods FTB instalados e também concentra infraestrutura que anteriormente vivia em consumidores específicos. A linha 2101.1.x, por exemplo, moveu o carregamento de faces de entidades de FTB Chunks para a Library para reutilização por FTB Quests. Remover ou trocar a versão sem checar a matriz FTB pode produzir falhas de linkage, telas quebradas, packets incompatíveis ou comportamento client/server divergente.

## 3. Superfícies técnicas confirmadas no source auditado em 2101.1.35

A árvore source pinada contém, entre outras famílias:
- entrypoints/core: `FTBLibrary`, `FTBLibraryClient`, `FTBLibraryCommands`, `FTBLibraryCommon`;
- API pública client: `FTBLibraryClientApi`;
- API de cores: `RegisterCustomColorEvent`;
- API/sidebar: `SidebarButton`, `SidebarButtonCreatedEvent`, `ButtonOverlayRender`;
- configuração: `ConfigGroup`, `ConfigValue`, `BooleanConfig`, `ColorConfig`, `DoubleConfig`, `EnumConfig`, `FluidConfig`, `IntConfig`, `ItemStackConfig`, `ListConfig`, `LongConfig`, `NBTConfig`, `NameMap`, `ResourceConfigValue` e outras especializações;
- SNBT/config manager e serialization infrastructure;
- networking em `dev.ftb.mods.ftblibrary.net`;
- NBT editor e `NBTEditResponseHandlers`;
- seleção/representação de itens, fluids, entities, resources e imagens;
- GUI/panels/widgets/context menus/sidebar;
- math/utilities e classes de texto/cor;
- abstrações recentes `DocsMod` / `DocsModRegistry` para integração com mods de documentação;
- abstração de currency adicionada na linha 2101.1.x para provider externo, sem criar moeda própria.

A biblioteca registra alguns itens/creative tab internos via `ModItems.init()`, mas isso não a transforma em content mod de progressão; o papel dominante é infra/API.

## 4. Lifecycle real do entrypoint

`FTBLibrary` confirma o seguinte fluxo:
1. construtor obtém `ConfigManager`, executa `init()` e registra o client config;
2. startup/server configs de teste são registrados **somente em development mode**;
3. registra comandos por `CommandRegistrationEvent`;
4. chama `FTBLibraryNet.register()`;
5. registra listeners para `SERVER_STARTED`, `SERVER_STOPPED` e `PLAYER_JOIN`;
6. inicializa `ModItems`;
7. executa `FTBLibraryClient::init` apenas em `Env.CLIENT` via `EnvExecutor`;
8. registra `ftb:rainbow` por `RegisterCustomColorEvent`;
9. no lifecycle `SETUP`, coleta custom colors e as injeta em `ExtendableTextColor`.

Esse desenho torna ordem de init, side isolation e cleanup de server-global state contratos relevantes.

## 5. Server start / stop / player join

No `SERVER_STARTED`, a Library cria `KnownServerRegistries.server` a partir do servidor e registra handlers builtin do editor NBT. No `SERVER_STOPPED`, a referência é explicitamente zerada. Em `PLAYER_JOIN`, se `KnownServerRegistries.server` estiver disponível, o servidor envia `SyncKnownServerRegistriesPacket` ao jogador. O código trata a possibilidade de a referência estar `null`, citando caso upstream conhecido.
Consequências operacionais:
- não manter referência server-global depois de shutdown;
- integração que depende de registries conhecidos deve tolerar janela `null` durante lifecycle;
- reconnect/login precisa ressicronizar state por jogador;
- não assumir que cache client anterior continua válido após trocar de servidor.

## 6. Networking confirmado

`FTBLibraryNet.register()` registra explicitamente:

### S2C

- `EditConfigPacket`;
- `EditConfigChoicePacket`;
- `EditNBTPacket`;
- `SyncKnownServerRegistriesPacket`;
- `SyncConfigFromServerPacket`;
- `SidebarButtonVisibilityPacket`;
- `SyncGameStagesMessage`.

### C2S

- `EditNBTResponsePacket`;
- `SyncConfigToServerPacket`.

A Library fornece transporte/protocolo, mas autorização deve continuar server-authoritative. Em especial, edição de config/NBT recebida do cliente precisa passar pelos handlers e permissões previstos; não construir bridge que aplique payload client diretamente a state servidor.

## 7. Configuração

### Client config — `ftblibrary-client`

`FTBLibraryClientConfig` confirma:
- grupo `tooltips`:
	- `item_modname = false`;
	- `fluid_modname = true`;
	- `image_modname = true`;
	- `entity_modname = true`;
- `colorselector.recents` começa como array vazio;
- `sidebar.enabled = true`;
- `sidebar.position = TOP_LEFT`;
- mapa de botões da sidebar armazenado em `sidebar.buttons`;
- posições válidas: `TOP_LEFT`, `TOP_RIGHT`, `BOTTOM_LEFT`, `BOTTOM_RIGHT`.

O comentário upstream deixa `item_modname` false porque vários mods comuns já adicionam o nome do mod ao tooltip, evitando duplicação visual por default.

### Server/startup configs

As classes `FTBLibraryServerConfig` e `FTBLibraryStartupConfig` existem, mas estão explicitamente rotuladas **Testing only!** e o entrypoint só as registra em development mode. Elas contêm valores de teste `section1/section2` e não devem ser documentadas como gameplay config de produção do pack.

## 8. Sistema de configuração e SNBT

A família `ConfigValue`/`ConfigGroup` e especializações fornece modelo reutilizável para configs e telas. A 2101.1.34 adicionou variante de `ConfigValue#setCanEdit` com `BooleanSupplier`, permitindo editabilidade dinâmica da tela. A 2101.1.30 adicionou visualização read-only em `EditConfigScreen`, importante para permitir que jogadores não-admin vejam server config sem editar.
Para consumidores, respeitar distinção entre valor local, valor server-synced e permissão de edição. Não duplicar serialização manual se a Library já é o contrato do mod consumidor.

## 9. NBT editor

A Library possui infraestrutura de edição NBT e handlers de resposta. Mudanças upstream relevantes:
- **2101.1.27:** corrigiu `/ftblibrary nbtedit` enviando dados ao servidor duas vezes ao aplicar mudanças;
- **2101.1.25:** adicionou registro extensível `NBTEditResponseHandlers` e tornou `FTBLibraryCommands.InfoBuilder` público, permitindo que outros mods registrem handlers próprios;
- **2101.1.32:** corrigiu problemas de permissão em NBT editing.
- **2101.1.36:** corrige parte do tratamento de valores numéricos no NBT editor.

Esses históricos tornam double-send, autorização, numeric value handling e dispatch ao handler correto riscos concretos a validar.

## 10. UI, panels, sidebar e scrolling

FTB Library concentra componentes GUI reutilizados pelo ecossistema FTB. A linha atual inclui:
- sidebar configurável e packets de visibilidade;
- context menus e select screens;
- editor de config/NBT;
- seleção de resources/items/fluids/entities/images;
- multiline/text widgets;
- entity face loading;
- icon system e custom text colors.

Mudanças relevantes:
- 2101.1.34 reimplementou panel scrolling para multi-axis vanilla, inclusive X/Y simultâneo em trackpad;
- 2101.1.33 corrigiu pose-stack leak no sidebar renderer;
- 2101.1.30 corrigiu modal panels que não recebiam `tick()` via `BaseScreen`;
- 2101.1.29 corrigiu reflow de `TextField` considerando scaling;
- 2101.1.28 limpou layout de selector screens e migrou enum config de uma tela deprecated/buggy.

A 2101.1.36 adiciona ainda `CursorType.MOVE`, ampliando a superfície de cursor/UI compartilhada. Mods próprios não devem mixinar arbitrariamente esses mesmos componentes sem necessidade, pois a superfície é compartilhada por vários consumidores.

## 11. Keymaps — correção específica 2101.1.35

A release **2101.1.35** introduziu a correção, herdada pela versão instalada **2101.1.36**, para a checagem NeoForge de key modifiers em keybindings que não possuem modificador. Antes da correção, um binding sem modifier podia ser considerado ativo mesmo com uma modifier key pressionada, causando problema concreto em FTB Quests com **Tab / Shift-Tab**. A 2101.1.34 havia backportado a abstração de keymapping e suporte a modifiers.
No pack, qualquer conflito de tecla envolvendo FTB Quests, menus ou mods de input deve ser diagnosticado considerando essa camada antes de criar patch próprio.

## 12. Delta instalado 2101.1.36

A release **2101.1.36**, publicada para NeoForge 1.21.1 em 11/09/2026 e agora instalada no pack, adiciona `CursorType.MOVE` e corrige tratamento de valores numéricos no NBT editor. Esses dois pontos entram como comportamento atribuído ao runtime atual e regression gates de UI/NBT editing.

## 13. Registry sync, stages e extensões

A Library mantém `KnownServerRegistries` e sincroniza-os no login. A 2101.1.22 adicionou client sync para o provider builtin de gamestages (`EntityTagStageProvider`) e variante de `NetworkHelper#composite` com 9 argumentos para stream codecs. A mesma release adicionou `ftb:rainbow` e `RegisterCustomColorEvent`, confirmando extensibilidade explícita.
A existência de uma abstração não significa que o pack esteja usando determinado provider; registrar apenas integrações efetivamente configuradas.

## 14. Client / server

- **Client:** grande parte de GUI, panels, sidebar render, keymaps, icon/entity-face rendering, seleção visual e client config.
- **Server:** KnownServerRegistries source, handlers NBT/config, permissões, comandos e origem authoritative de state sincronizado.
- **Comum:** codecs, config model, math/text utilities, API contracts e networking registration.

O entrypoint usa `EnvExecutor` para isolar `FTBLibraryClient::init`, portanto consumers próprios devem manter o mesmo princípio e evitar referências eager a classes client no dedicated server.

## 15. Multiplayer

A Library sincroniza state de registries/config/stages por packets. Riscos multiplayer incluem:
- cliente com versão ABI diferente;
- packet/codec mismatch;
- edição de config/NBT concorrente ou sem permissão;
- double-submit de UI;
- cache de server registry herdado de conexão anterior;
- sidebar/config state local confundido com autoridade de servidor.

Em servidores com múltiplos jogadores, testar simultaneamente abertura/aplicação de telas e reconexão, não só singleplayer integrado.

## 16. Integrações concretas na modlist física

Os seguintes consumidores FTB estão fisicamente presentes no pack e devem ser tratados como matriz principal:
- **FTB Quests 2101.1.36**;
- **FTB Teams 2101.1.11**;
- **FTB Ultimine 2101.1.15**;
- **FTB XMod Compat 21.1.11**.

Relações de versão confirmadas no changelog:
- FTB Library 2101.1.21 moveu entity face loading para Library e declara que essa release **não funciona** com FTB Quests anterior a 2101.1.16 ou FTB Chunks anterior a 2101.1.11;
- Referências de requisitos de consumidores ausentes são históricas; não impõem gates ao perfil vigente.

Não inferir dependência direta de qualquer outro mod apenas por usar GUI semelhante.

## 17. Riscos técnicos

- **ABI/version skew:** biblioteca central pode quebrar vários consumidores de uma vez por método/classe ausente.
- **Packet/codec mismatch:** cliente e servidor divergentes podem falhar em sync/config/NBT/stages.
- **Double-send de edição:** bug historicamente real no NBT editor, corrigido em 2101.1.27.
- **Permissão de NBT/config:** bug real corrigido em 2101.1.32; não contornar autorização em integrations próprias.
- **Key modifier conflict:** bug real corrigido em 2101.1.35.
- **NBT numeric value handling:** corrigido em 2101.1.36; manter teste de valores inteiros/decimais e limites no editor.
- **Cursor/UI state:** `CursorType.MOVE` entra na 2101.1.36 e deve ser smoke-tested por consumidores de UI compartilhada.
- **Pose stack / GUI state leak:** sidebar renderer já teve leak corrigido em 2101.1.33.
- **Client classloading:** ampla superfície client exige side isolation.
- **Stale KnownServerRegistries:** referência global precisa ser criada/zerada no lifecycle e sincronizada a cada join.
- **Shared UI mixin collision:** patches de terceiros em `BaseScreen`, panels, selectors ou keymaps podem afetar diversos FTB mods simultaneamente.
- **Config ownership incorreto:** client config não deve autorizar mutação server-side.

## 18. Matriz de testes obrigatória

- [ ] Dedicated server boot com FTB Library 2101.1.36 + todos os consumidores FTB atuais.
- [ ] Server stop/restart; `KnownServerRegistries.server` não retém state stale.
- [ ] Login/relogin e troca entre servidores; registry sync refeito corretamente.
- [ ] Cliente/servidor com versões iguais; nenhum packet/codec mismatch.
- [ ] FTB Quests Tab e Shift-Tab após correção 2101.1.35, inclusive com outras modifier keys.
- [ ] Sidebar nos quatro cantos, enable/disable e visibilidade sincronizada.
- [ ] Trackpad/mouse scrolling em painéis X/Y e telas FTB Quests.
- [ ] GUI scaling diferente: TextField/reflow/context menus sem clipping.
- [ ] Abrir e fechar repetidamente sidebar/modals; sem pose-stack leak ou widget sem tick.
- [ ] `ftblibrary-client` defaults e persistência de alterações.
- [ ] Jogador não-admin vê config read-only quando consumidor expõe essa capacidade, sem conseguir editar.
- [ ] NBT edit: uma aplicação gera exatamente um C2S response e exatamente uma mutação autorizada.
- [ ] NBT editor 2101.1.36: valores numéricos inteiros/decimais/limites são tratados sem regressão.
- [ ] UI compartilhada: `CursorType.MOVE` aparece/é consumido sem cursor stale ou conflito de estado.
- [ ] NBT edit simultâneo por dois jogadores sobre objetos diferentes e, em teste controlado, mesmo objeto.
- [ ] Consumer handlers via `NBTEditResponseHandlers` roteados ao alvo correto.
- [ ] Game-stage/config/registry sync após relog.
- [ ] Smoke test individual de FTB Quests, Teams, Ultimine e XMod Compat após qualquer update de Library.

## 19. Evidências e limites

**Modlist física atual:** confirma JAR, mod id, versão e consumidores FTB instalados.
**Source primário auditado:** `FTBTeam/FTB-Library`, branch `1.21.1/main`, auditado detalhadamente na build 2101.1.35; não é usado para inventar mudanças além do delta oficial 2101.1.36.
**Classes auditadas:** `FTBLibrary`, `FTBLibraryNet`, `FTBLibraryClientConfig`, `FTBLibraryServerConfig`, `FTBLibraryStartupConfig` e árvore de source/API/config.
**Changelog oficial:** releases 2101.1.35, 2101.1.36 e 2101.1.x relevantes para keymaps, GUI, NBT editing, registry sync e compatibilidade com Chunks/Quests.
**Limite:** server/startup configs encontradas no source são marcadas `Testing only!` e só registradas em development mode; não foram promovidas a config operacional do pack.
**Nenhum teste de runtime foi executado nesta catalogação.** A matriz acima é plano de validação.

## 20. Atualização upstream 2101.1.37 — não instalada

A autoridade física continua em **FTB Library 2101.1.36**. A release **2101.1.37** para NeoForge 1.21.1 foi publicada em 29/09/2026.

### Deltas oficiais
- `SyncConfigToServerPacket` passa a exigir **permission level 4**, em vez de 2; o upstream justifica que editar server configs é tarefa de administrador do servidor, não de game master;
- o item selector GUI em modo JEI passa a ignorar itens marcados com a tag `c:hidden_from_recipe_viewers`.

### Impacto para o pack
O primeiro delta é uma mudança explícita de autorização: consumidores FTB que reutilizem o packet/config editor passam a bloquear operadores com nível inferior. O segundo muda a visibilidade/seleção de itens e deve ser validado contra quests/config GUIs que dependam do seletor.

### Gate de promoção 2101.1.36 → 2101.1.37
- [ ] Operador permission level 2 não consegue editar server config por `SyncConfigToServerPacket`.
- [ ] Administrador permission level 4 consegue editar apenas os configs autorizados.
- [ ] Tentativas sem permissão não aplicam mutação parcial nem deixam GUI em estado enganoso.
- [ ] Item selector em JEI mode omite itens em `c:hidden_from_recipe_viewers`.
- [ ] FTB Quests/Chunks/Teams/Ultimine e XMod Compat continuam sem packet/codec/UI regressions.
- [ ] NBT editor, `CursorType.MOVE`, keymaps e registry sync da 2101.1.36 permanecem funcionais.

Fonte upstream: CurseForge FTB Library 2101.1.37, file ID 9008089. Nenhum teste acima foi executado nesta atualização documental.

## Auditoria incremental — 20/11/2026 — 2101.1.37 a 2101.1.40

**Autoridade física histórica:** #289, `ftb-library-neoforge-2101.1.36.jar`. O [catálogo CurseForge do projeto 404465](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/all) registra quatro releases NeoForge 1.21.1 posteriores ao baseline (.37/.38/.39/.40), não incluindo as linhas 26.x. Categorias oficiais API and Library preservadas.

### [2101.1.37 — 29/09/2026, arquivo 9008089](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9008089)

Revalidada a seção 20: edição de server config por `SyncConfigToServerPacket` exige nível 4 em vez de 2; seletor de itens em JEI mode omite itens da tag `c:hidden_from_recipe_viewers`. Sem novo delta além do já registrado.

### [2101.1.38 — 27/10/2026, arquivo 9344121](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9344121)

- **Quebra explícita de API em CurrencyProvider:** valores passam de int para long; o autor exige **FTB XMod Compat 21.1.13 ou posterior**. O snapshot registra XMod Compat 21.1.11, abaixo do requisito; não promover a Library isoladamente. Consumidores próprios que implementam a abstração precisam reconciliar tipos, sem truncamento ou overflow.
- Amplia APIs de UI/config: `AbstractButtonListScreen#ExtendedSearch`, `ColorValue` e `SNBTConfig#addColor`, `Button.Builder`, seletores modais de item/fluido para telas de menus; utilitários de componentes de texto, tooltips/panels, e `LowerButtonPanel` reutilizável.
- Corrige renderização de MenuScreenWrapper e painéis modais. A atualização da UI é transversal aos consumidores FTB.

### [2101.1.39 — 28/10/2026, arquivo 9350706](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9350706)

Hotfix da versão incorreta de FTB XMod Compat declarada em metadata NeoForge/Fabric. Não interpretar como eliminação da incompatibilidade de CurrencyProvider da .38; verificar intervalos efetivos do JAR antes do upgrade.

### [2101.1.40 — 16/11/2026, arquivo 9650381](https://www.curseforge.com/minecraft/mc-mods/ftb-library-forge/files/9650381)

- Suporte a WebP estático e animado, `WebPIcon`, `AnimatedImageWidget`, consulta de resolução de aspect ratio para assets assíncronos e novos ícones resize/pause. Descoberta de imagens passa a considerar texture atlases e proporções, relevante para FTB Quests.
- `BaseValue#fromFileOnly` permite restringir edição de determinados valores ao arquivo de configuração, camada defensiva adicional à exigência de permissão 4. Não admitir que todo valor seja editável mesmo por operador.
- Ajuste da renderização de modais em BaseScreen restaura segurança de sobrescrever drawForeground sem chamada a super, segundo o mantenedor.

**Gates:** atualizar/confirmar XMod Compat em conjunto, testar consumidores FTB, moedas acima do intervalo int e ABI, autorização 2/4 e opções file-only, modais em menus, seletores JEI, atlas/resource reload, WebP de diferentes proporções, NBT/config sync e menus dos consumidores presentes. Auditoria documental das quatro releases concluída, mas promoção física e QA não realizados. Basename e versão física 2101.1.36 preservados.

# Fragmentum 🧩 NeoForge — 5.6.0

## Propriedades vigentes — 07/12/2026

- **Mod:** Fragmentum 🧩 NeoForge
- **Arquivo JAR instalado (declarado):** `fragmentum-5.6.0-1.21.1-neoforge.jar`
- **Versão instalada declarada:** `5.6.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #287.
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** 5.5.0 → 5.6.0.
- **Estado no pack:** instalação declarada pelo usuário, não inspeção física.
- **Estado da pesquisa:** publicações e deltas verificáveis registrados; limites explícitos; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** contrato incremental abaixo; divergências entre lotes não bloqueiam sincronização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/10076951).
- **Procedência:** declaração do usuário e fontes oficiais; metadata/hash local não relidos.

## Auditoria incremental e contrato vigente

06/12/2026, release NeoForge 1.21.1. Changelog cumulativo distingue 5.6.0 da 5.5.0: nova Entity Attribute Modification API, corrige retenção do servidor na memória após shutdown; correção de registro AT indicada para Forge não deve ser atribuída automaticamente à build NeoForge. Mantida variante principal (não Lite) conforme JAR anterior, sem criar entradas para bibliotecas embarcadas. Loot Journal #379 6.2.2 demanda Fragmentum 5.0.0 segundo histórico; valor numérico atendido, ABI/faixa real não comprovadas. Testar modificadores de atributos, ciclo de servidor/GC, reload e consumers.

## Histórico documental preservado

> Registros anteriores à atualização de 07/12/2026; prevalece o estado vigente acima.

## Registro anterior — Fragmentum 🧩 NeoForge — 5.5.0

## Propriedades vigentes — 01/12/2026

- **Mod:** Fragmentum 🧩 NeoForge
- **Arquivo JAR instalado (declarado):** `fragmentum-5.5.0-1.21.1-neoforge.jar`.
- **Versão instalada declarada:** `5.5.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #287 (preservada).
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** `2.4.4` → `5.5.0`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local e metadata não reinspecionados.
- **Estado da pesquisa:** publicações e deltas verificáveis documentados; limitações de fonte explicitadas abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** Migração breaking 2.x→5.x. Loot Journal #379 6.2.2 requer Fragmentum 5.0.0 publicado; provider 5.5.0 agora sincronizado documentalmente, não comprova faixa de metadata ou ABI. Dependências embarcadas não são mods top-level adicionais.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/9938083
- **Procedência:** declaração do usuário, publicações oficiais e evidências upstream qualificadas; sem novo SHA de instalação ou metadata binária.

## Auditoria incremental e contrato vigente

Todas as etapas da cadeia oficial NeoForge 1.21.1 recuperadas no changelog cumulativo e em auditoria anterior: **5.0.0 (19/09)** migração Modern Stonecutter + Kotlin com breaking changes para consumers; **5.1.1 (30/09)** `buttonOption` em ConfigScreenFactory; **5.2.0 (05/10)** registries vanilla-mapped em ForgeRegistrar em vez de registries próprios Forge, MixinExtras da linha Forge não projetado automaticamente ao NeoForge; **5.3.0 (12/10)** AssetRegistry com resource reload, `stringFieldOption`, Lazy em Deferred e inicialização otimizada; **5.4.0 (15/10 changelog, upload 16/10)** opção Lite sem dependências embarcadas; **5.5.0 (30/11)** Item Data Container API abstrai NBT 1.20.1 e Data Components 1.21.1+, Config Screen DSL com YACL como backend padrão, labels em ConfigGroupBuilder, `dropdownStringOption`, helpers de conversão ATW Color e correção do ícone Fragmentum Layer; demais fixes genéricos. JAR principal full 7.7 MB (não Lite nem sources), filename oficial agora usa hífens em lugar do padrão histórico. Não afirmar lista exata de JarJar sem abrir binário. QA de Kotlin, registries persistidos, config, reload, rede, consumers Obscuria, Loot Journal e dedicated.

## Histórico documental preservado

> O conteúdo abaixo representa snapshots e auditorias anteriores; prevalecem os campos vigentes e mudanças acima. Afirmações históricas de instalação, status, dependências e gates não constituem aprovação de QA da versão nova.

# Fragmentum

## Propriedades do registro

- **Mod:** Fragmentum
- **Arquivo JAR:** `fragmentum-neoforge-1.21.1-2.4.4.jar`
- **Versão 1.21.1:** `2.4.4`
- **Categoria:** Biblioteca
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://github.com/ObscuriaLithium/fragmentum/tree/legacy/1.21.1
- **Função:** Framework/core cross-platform da Obscuria Collection: abstrações de plataforma e deferred registries, config, networking/payloads, built-in packs e client registries/tooltips; não adiciona gameplay por si só.
- **Dependências:** Runtime NeoForge 1.21.1 / Java 21. O JAR físico incorpora YACL 3.6.6+1.21.1 NeoForge, LuaJ core/JSE e dependências transitivas internas em META-INF/jarjar; não são entradas top-level.
- **Compatibilidade/Riscos:** Riscos principais: version drift entre consumer/framework, double registration, payload mismatch, stale state após reload, mixin collision e client classloading em dedicated server. Upstream 5.0.0 introduz breaking changes explícitos para dependentes; **5.1.1** acrescenta `buttonOption` ao `ConfigScreenFactory`. Não atualizar Fragmentum isoladamente no pack.
- **Sobreposição:** Sobreposição apenas de infraestrutura com outras bibliotecas/abstrações. Não é redundância temática; remover ou substituir exige mapear consumidores reais. Evitar registro/config/networking duplicado por APIs Fragmentum e NeoForge nativo.
- **Observações:** Runtime físico confirmado em Fragmentum 2.4.4 para Minecraft 1.21.1. O source oficial da linha instalada está em `legacy/1.21.1`. Upstream publicou 5.0.0 em 19/09/2026 com Modern Stonecutter + Kotlin/breaking changes e **5.1.1 em 30/09/2026** com suporte a `buttonOption` no `ConfigScreenFactory`; nenhuma está instalada.
- **Procedência:** modlist.txt física atual de 21/09/2026 — 587 entradas top-level incluindo o modloader — confirma `fragmentum-neoforge-1.21.1-2.4.4.jar`, mod id `fragmentum`, runtime `2.4.4` e SHA-1 `09995d8f0da787acdf5df590defc8dd38cf69884`. O source oficial foi revalidado em `legacy/1.21.1`; `gradle.properties` confirma version 2.4.4 e Minecraft 1.21.1.
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — Fragmentum físico permanece 2.4.4. O histórico posterior confirmado é **5.0.0 → 5.1.1**; 5.1.1 é a latest NeoForge 1.21.1 no CurseForge.
- **Data da última decisão:** 2026-08-26

> **Autoridade física atual — 24/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #287: JAR `fragmentum-neoforge-1.21.1-2.4.4.jar`, mod id `fragmentum`, runtime `2.4.4`, SHA-1 `09995d8f0da787acdf5df590defc8dd38cf69884`.

<callout icon="🔎" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `fragmentum-neoforge-1.21.1-2.4.4.jar`, mod id `fragmentum`. O branch oficial `ObscuriaLithium/fragmentum:legacy/1.21.1` declara exatamente `version=2.4.4`, `minecraft_version=1.21.1` e Java 21, portanto é um source pin compatível com a versão instalada. Fragmentum é framework da Obscuria Collection e **não adiciona conteúdo de gameplay por si só**.
</callout>

## 1. Identidade, versão e authority

- **Mod:** Fragmentum.
- **JAR físico:** `fragmentum-neoforge-1.21.1-2.4.4.jar`.
- **Mod id:** `fragmentum`.
- **Versão instalada:** `2.4.4`.
- **Minecraft / loader / Java:** 1.21.1 / NeoForge / Java 21.
- **Source pin:** branch `legacy/1.21.1`, `gradle.properties` exatamente em 2.4.4.
- **Papel:** core/framework compartilhado pelos mods cross-platform da Obscuria Collection.
- **Authority:** Fragmentum é autoridade apenas sobre seus contratos de framework/abstração. Conteúdo, registries e gameplay continuam pertencendo ao mod consumidor.

## 2. Papel no modpack

A descrição oficial é explícita: Fragmentum fornece ferramentas compartilhadas e arquitetura multi-loader para manter os mods consumidores mais simples e sem código específico de loader espalhado. Não deve ser removido enquanto existir consumidor que o exija. Também não deve ser tratado como “mod de conteúdo invisível”: sua importância está em APIs, registro, config, networking, packs e abstrações de plataforma.

## 3. Superfícies confirmadas no source 2.4.4

O source pinado contém, entre outras, as seguintes superfícies concretas:
- `Fragmentum`, `FragmentumFactory`, `FragmentumProxy`, `ModCompat` e abstração `Platform`;
- client: `ClientGroupTooltip`, `ClientRegistrar`, `FragmentumClient`, `FragmentumClientRegistry`, `TooltipComponentRegistry`;
- config: `ConfigBuilder` e `ConfigValue`;
- networking: `FragmentumNetworking` e `PayloadRegistrar`;
- built-in packs: `BuiltInPackBuilder`, `BuiltInPackRegistry`, `BuiltInRepositorySource` e `FragmentumLayer`;
- registry abstractions: `BootstrapContext`, `Deferred`, `DeferredAttribute`, `DeferredBlock`, `DeferredBlockEntity`, `DeferredEntity`, `DeferredItem` e outras classes do pacote `content.registry`.

Essas classes confirmam a função de framework; não são prova de itens/blocos próprios registrados pelo host.

## 4. Registro e ownership

A família `Deferred*` encapsula objetos registráveis para consumidores. Em desenvolvimento próprio, não criar registro paralelo “porque Fragmentum está presente”: o mod consumidor deve continuar dono do seu namespace e lifecycle. Fragmentum fornece a infraestrutura de deferred/bootstrap; duplicar registro por NeoForge direto e pela abstração pode produzir ids duplicados ou inicialização fora de ordem.

## 5. Configuração

- O source 2.4.4 possui abstrações `ConfigBuilder`/`ConfigValue`.
- `gradle.properties` referencia `config_version=21.1.4` e `yacl_version=3.6.6` no projeto upstream.
- O JAR físico NeoForge incorpora `yet-another-config-lib-3.6.6+1.21.1-neoforge.jar` sob `META-INF/jarjar/`.
- Configs específicas pertencem aos consumidores; não presumir que Fragmentum tenha gameplay toggles próprios além de sua infraestrutura sem inspeção pontual.

## 6. Built-in packs e resource lifecycle

`BuiltInPackBuilder`, `BuiltInPackRegistry` e `BuiltInRepositorySource` confirmam suporte a packs embutidos. `FragmentumLayer` é parte dessa superfície. Mods consumidores podem registrar recursos/datapacks via framework; consequentemente, resource/datapack reload é lifecycle relevante. Registros derivados de pack não devem se acumular a cada reload.

## 7. Networking

`FragmentumNetworking` e `PayloadRegistrar` confirmam uma camada comum para payloads. Fragmentum fornece transporte/registro, mas a validação semântica do pacote pertence ao consumidor. Qualquer ação de gameplay recebida do cliente deve continuar server-authoritative no mod que implementa a regra.

## 8. Client / server

- CurseForge marca Fragmentum 2.4.4 como **Client & Server**.
- O source separa pacote client e classes comuns, evidenciando side boundaries.
- Tooltips/client registries são client-facing; registry/config/networking/packs possuem superfície comum.
- Histórico upstream: uma release 2.1.1 corrigiu tentativa de carregar mixin client-side em dedicated server. Embora 2.4.4 seja posterior, isso demonstra que classloading de side é um risco real da linha 1.21.1 e deve permanecer na matriz de testes.

## 9. Dependências embarcadas no JAR físico

A modlist física mostra como conteúdo embarcado do host, **não top-level**:
- `luaj-core-3.0.8-figura.jar`;
- `yet-another-config-lib-3.6.6+1.21.1-neoforge.jar` (`yet_another_config_lib_v3`), com mixins YACL;
- dependências internas da YACL visíveis no nesting: `common-io 3.12.0`, `imageio-metadata 3.12.0`, `gson 0.2.1`, `imageio-webp 3.12.0`, `common-image 3.12.0`, `imageio-core 3.12.0`, `common-lang 3.12.0`, `json 0.2.1`;
- `luaj-jse-3.0.8-figura.jar`.

Esses jars não recebem páginas próprias apenas por estarem em `META-INF/jarjar/`.

## 10. Lifecycle e multiplayer

Para consumidores do framework, validar: mod construction/registry bootstrap, common/client setup, login/relogin quando houver payloads, disconnect, dimension change quando state de consumidor for sincronizado, resource/datapack reload, config reload quando suportado e dedicated server boot. Em multiplayer, erros de codec/payload, ordem de registro e versão de consumidor podem aparecer como falha do framework mesmo quando a causa está no consumidor; diagnosticar ownership antes de patchar Fragmentum.

## 11. Integrações com a modlist

Fragmentum deve ser relacionado apenas a mods Obscuria/consumidores realmente presentes e confirmados por metadata ou source. A simples presença de outros frameworks, YACL ou Lua não cria integração temática. YACL/LuaJ aparecem embarcados e pertencem ao runtime do host.

## 12. Riscos técnicos

- **Remoção com dependentes presentes:** falha de load por missing dependency/API.
- **Version drift consumidor/framework:** `NoSuchMethodError`, `NoClassDefFoundError` ou falha de linkage.
- **Double registration:** consumer usando abstração Fragmentum e registro loader-native para o mesmo objeto.
- **Client classloading em dedicated server:** risco historicamente material na linha 1.21.1.
- **Payload mismatch:** codecs/registrars divergentes entre cliente e servidor.
- **Reload/stale registry derivado:** built-in pack ou cache de recurso acumulado após reload.
- **Mixin collision:** o JAR físico possui `fragmentum.mixins.json` e `fragmentum.neoforge.mixins.json`.
- **JarJar confusion:** YACL/LuaJ embarcados não devem ser tratados como mods independentes da modlist.

## 13. Matriz de testes obrigatória

- [ ] Dedicated server boot com Fragmentum 2.4.4 e seus consumidores atuais.
- [ ] Client boot e conexão ao dedicated server.
- [ ] Ausência de client-class load no servidor.
- [ ] Registry bootstrap de cada consumidor sem duplicate id/double registration.
- [ ] Resource reload e datapack reload com built-in packs dos consumidores.
- [ ] Login/relogin e reconexão para consumidores que usam payloads Fragmentum.
- [ ] Mismatch controlado de versão em ambiente de teste para identificar erro de linkage de forma clara.
- [ ] Config UI/client config de consumidor baseado em YACL sem tocar classes client no server.
- [ ] Smoke test de cada mod consumidor após atualização isolada do Fragmentum.

## 14. Upstream 5.0.0 — disponível, não instalado

A release **Fragmentum 5.0.0** para NeoForge 1.21.1 foi publicada em 19/09/2026. O changelog oficial informa migração para Modern Stonecutter + Kotlin e alerta explicitamente para **breaking changes** em mods dependentes. O pack físico permanece em **2.4.4**; portanto 5.0.0 não é promovido a comportamento instalado nem ao filename. Antes de atualizar o JAR físico, é obrigatório validar todos os consumers Fragmentum/Obscuria do pack em conjunto.

## 15. Evidências e limites

**Canônico:** modlist física atual e metadata nela extraída: JAR, mod id, versão, mixins e JarJar.
**Source primário:** `ObscuriaLithium/fragmentum`, branch `legacy/1.21.1`, exatamente `version=2.4.4`.
**Distribuição oficial:** CurseForge Fragmentum NeoForge, file `8707553`, release instalada 2.4.4 de 22/08/2026 para 1.21.1. A release mais recente para 1.21.1 é 5.0.0, file `8921953`, de 19/09/2026, mas não está instalada.
**Limite:** o projeto declara que a biblioteca é destinada à Obscuria Collection e não é general-purpose. Não listar APIs como “usadas” por um mod específico sem confirmar o consumidor.
**Nenhum teste de runtime foi executado nesta catalogação.**


## 16. Upstream 5.1.1 — disponível, não instalado
Depois da breaking release 5.0.0 já registrada, a linha 1.21.1 avançou para **5.1.1** em 30/09/2026.

Delta oficial: suporte a **`buttonOption` em `ConfigScreenFactory`**.

Não foi localizada release pública 5.1.0 na sequência CurseForge 1.21.1 entre 5.0.0 e 5.1.1. A ausência de 5.1.0 não é preenchida por inferência.

Impacto: o novo option type afeta consumers que constroem config screens pelo Fragmentum. A migração 2.4.4→5.1.1 continua dominada pelo breaking boundary da 5.0.0; `buttonOption` não torna a troca isolada segura.

Gate de promoção: atualizar todos os consumers Obscuria/Fragmentum compatíveis com 5.x; dedicated server boot; config UI com `buttonOption`; YACL/config screens; resource/datapack reload; payload/registry bootstrap; confirmar ausência de API calls 2.x removidas.

Fonte upstream: CurseForge Fragmentum [NeoForge Edition] file ID 9022824, `fragmentum-5.1.1+1.21.1-neoforge.jar`.

## 17. Atualização upstream 5.2.0 — 10/10/2026

O runtime físico documentado permanece **Fragmentum 2.4.4**, JAR `fragmentum-neoforge-1.21.1-2.4.4.jar`. As atualizações anteriores **5.0.0** (breaking changes; Modern Stonecutter/Kotlin) e **5.1.1** (`ConfigScreenFactory.buttonOption`) estão registradas nas seções 14 e 16.

O CurseForge publicou **5.2.0** em 05/10/2026, JAR `fragmentum-5.2.0+1.21.1-neoforge.jar` e file ID **9070553**.

**5.2.0 altera infraestrutura de registry:** `ForgeRegistrar.createRegistry` passa a criar **registries mapeados pela vanilla**, em vez de Forge-specific registries. O release também informa **MixinExtras embutido para Forge**; por ser artefato NeoForge, não se infere automaticamente que a inclusão do componente Forge altera o classpath ativo do pack.

**Risco de compatibilidade:** source/consumers Obscuria anteriores a 5.x podem depender de registry IDs, classes, tags, serializers ou lifecycle específicos do contrato antigo. Este é um boundary de API/ABI/persistência, não novo gameplay. Não atualizar o provider isoladamente.

**Gates:** todos os consumidores Obscuria e adapters do pack; registry bootstrap, datapack reload; salvos antigos com IDs/NBT; config screen com buttonOption; NeoForge dedicated/client; payload sync; detecção de colisão JarJar YACL/LuaJ/MixinExtras. A alteração de registry mapping é especialmente sensível para mundos persistentes.

**Fonte oficial:** https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/9070553

**Decisão:** revalidado até 5.2.0, **não instalado**, sem renomear a ficha física.

## Release e compatibilidade — reauditoria 13/10/2026

**Atualização upstream NeoForge 1.21.1:** 5.3.0. **Fonte oficial:** https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/9150745.

**Breaking change material:** Fragmentum **5.0.0 (19/09/2026)** migrou para **Modern Stonecutter + Kotlin**; o changelog oficial declara explicitamente alterações incompatíveis para mods dependentes. **5.1.1** adicionou `buttonOption` em `ConfigScreenFactory`; **5.2.0** substituiu Forge registries por vanilla-mapped registries em `ForgeRegistrar.createRegistry` e incluiu MixinExtras; **5.3.0 (12/10)** introduziu `AssetRegistry` com suporte a resource reload, `stringFieldOption` em `ConfigScreenFactory` e extensão `Deferred` com `Lazy`/otimização da inicialização. O salto do JAR histórico `fragmentum-neoforge-1.21.1-2.4.4.jar` para 5.3.0 NÃO é troca segura isolada: localizar consumers Obscuria, conferir ABI/APIs, Kotlin/JarJar, registries IDs, config serialization, asset reload e smoke client+server, save e full pack restart.

**Autoridade física:** estado histórico de `modlist(1).txt` mantido; JAR, metadata, SHA e testes locais não foram re-observados. Filename do `.md` com ✅ e versão física herdada preservado. A revisão documental não significa instalação ou aprovação de promoção.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Fragmentum ✿ NeoForge
- **Último candidato 1.21.1 / NeoForge localizado:** **5.4.0 (Release, 16/10)**
- **Estado:** **CANDIDATO PENDENTE — salto major permanece de alto risco**
- **Gate de promoção:** Preservar o bloqueio por breaking changes desde 5.0; revalidar Kotlin/registries, AssetRegistry/resource reload, config screen APIs, Deferred/Lazy e consumers antes de promoção.
- **Fonte primária do dossier reconsultada:** https://github.com/ObscuriaLithium/fragmentum/tree/legacy/1.21.1

## Auditoria cumulativa #42 — Fragmentum 2.4.4 → 5.4.0 (22/10/2026)

**Instalado:** Fragmentum 2.4.4, NeoForge 1.21.1. **Projeto correto:** Fragmentum NeoForge, CurseForge 1123977; não confundir com a edição Forge, CurseForge 1123970. Releases posteriores publicadas na mesma linha: 5.0.0, 5.1.1, 5.2.0, 5.3.0, 5.4.0. Não existem etapas documentadas 3.x ou 4.x como releases intermediárias NeoForge 1.21.1.

| Release | Alteração upstream |

|---|---|

| 5.0.0 (19/09) | Migração para **Modern Stonecutter + Kotlin**, com aviso oficial de **breaking changes para mods dependentes**. |

| 5.1.1 (30/09) | ConfigScreenFactory passa a aceitar buttonOption. |

| 5.2.0 (05/10) | ForgeRegistrar.createRegistry passa a gerar **registries vanilla-mapped** no lugar dos específicos Forge; MixinExtras incluído para Forge, efeito binário exato NeoForge não atestado. |

| 5.3.0 (12/10) | Adiciona AssetRegistry com resource reload, stringFieldOption em ConfigScreenFactory, Deferred com Lazy e melhorias na inicialização de DeferredImpl. |

| 5.4.0 (16/10) | Distribuição também oferece variante **Lite sem dependências embarcadas**, além do arquivo completo de 7,5 MB; são alternativas de empacotamento, nunca novos mods top-level. |

**QA bloqueante para instalar:** consumer ABI com Obscuria, Kotlin/embedded dependencies, conflito de mods aninhados com top-level, registry persistence IDs e migração de mundos, config serialization, resource/datapack reload, server/client boot e full-pack restart. O source/anúncio de breaking change é suficiente para documentar histórico, não para autorizar upgrade direto.

Fontes: https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/9202578 ; https://www.curseforge.com/minecraft/mc-mods/fragmentum-neoforge/files/9202578/additional-files .

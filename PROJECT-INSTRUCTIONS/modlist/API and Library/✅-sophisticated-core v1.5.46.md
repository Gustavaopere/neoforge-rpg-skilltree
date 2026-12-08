# Sophisticated Core — 1.5.46

## Propriedades vigentes — 07/12/2026

- **Mod:** Sophisticated Core
- **Arquivo JAR instalado (declarado):** `sophisticatedcore-1.21.1-1.5.46.2518.jar`
- **Versão instalada declarada:** `1.5.46` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #518.
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** 1.5.44 → 1.5.46.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção de JAR local.
- **Estado da pesquisa:** versões e deltas verificáveis registrados; lacunas explicitadas; sem homologação runtime.
- **Dependências / Compatibilidade/Riscos:** contrato incremental abaixo; divergências documentais interlotes não impedem a atualização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?page=1&version=1.21.1).
- **Procedência:** declaração do usuário e fontes oficiais; metadata/hash novo não relido.

## Auditoria incremental e contrato vigente

Catálogo oficial filtrado confirma 1.5.45.2513 (06/12) e 1.5.46.2518 (07/12), NeoForge 1.21.1. [Linha upstream](https://github.com/P3pp3rF1y/SophisticatedCore/commits/1.21.x/): [89a2dd5](https://github.com/P3pp3rF1y/SophisticatedCore/commit/89a2dd5e915246ccf592e5cb37ce563f66caa3c7) acrescenta displays de recipes com alternância de ingredientes/resultados; [a462ea9](https://github.com/P3pp3rF1y/SophisticatedCore/commit/a462ea994b407b3d06dedc54b406d75b33410fc0) corrige entradas repetidas no tooltip JEI. Associação cronológica aos builds .45/.46 plausível, pin binário individual não demonstrado; ficha CF 10109396 inacessível. Versão base 1.5.46 e build 2518 no filename; metadata não relida. Backpacks, Storage e integrações aguardam seus lotes; testar viewers, armazenamento e multiplayer.

## Histórico documental preservado

> O conteúdo abaixo antecede 07/12/2026; versões, JARs e status antigos são históricos. Prevalece o estado vigente acima.

## Registro anterior — Sophisticated Core — 1.5.44

## Propriedades vigentes — 01/12/2026

- **Mod:** Sophisticated Core
- **Arquivo JAR instalado (declarado):** `sophisticatedcore-1.21.1-1.5.44.2506.jar`
- **Versão instalada declarada:** `1.5.44` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #518 (preservada).
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** `1.5.43` → `1.5.44`.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção do JAR local.
- **Estado da pesquisa:** sequência publicada e deltas verificáveis identificados; limites binários e de QA registrados; não equivale a homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** Sophisticated Storage 1.6.22 exige Core >=1.5.35 conforme auditoria anterior; satisfeito numericamente. Testar Storage, Backpacks, JEI, upgrades, fluids e Thirst Was Reclaimed; sem ABI/runtime.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9893448
- **Procedência:** declaração do usuário, publicações oficiais e histórico Git; sem novo hash ou metadata física.

## Auditoria incremental e reconciliação

**1.5.44.2506 — 29/11/2026, Release, NeoForge 1.21.1:** [CF 9893448](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9893448). Corrige exclusões de visualizadores de receitas relacionadas a controles de armazenamento; testar visibilidade de categorias/itens e integração JEI, sem inferir mudança de regras de transferência ou autoridade de inventário. Catálogo filtrado mostra .43 como predecessor, sem publicação intermediária encontrada. Versão base 1.5.44; build distribuído .2506. Não confundir com builds 26.x. Mantém-se o requisito documentado Storage >= Core 1.5.35, numericamente satisfeito; ranges e ABI reais a verificar. As lacunas históricas .40/.41 continuam registradas.

## Histórico documental preservado

> Todo o material abaixo é histórico. Campos atuais, versões, status de instalação, recomendações de bloqueio, nomes de JAR e SHA antigos não prevalecem sobre as propriedades vigentes acima. Nenhum teste de Minecraft foi executado nesta sincronização.

# Sophisticated Core — 1.5.43

## Propriedades vigentes — 27/11/2026

- **Mod:** Sophisticated Core
- **Arquivo JAR instalado (declarado):** `sophisticatedcore-1.21.1-1.5.43.2504.jar`
- **Versão instalada declarada:** `1.5.43` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #518 (preservada).
- **Categoria CurseForge / pasta:** API and Library.
- **Função:** Biblioteca comum de inventário, upgrades, armazenamento e fluidos do ecossistema Sophisticated.
- **Atualização/Status:** `1.5.42` → `1.5.43`.
- **Estado no pack:** instalação declarada pelo usuário, sem nova leitura física.
- **Estado da pesquisa:** Publicações identificadas e deltas disponíveis auditados/reutilizados; limites de evidência indicados. Sem homologação de runtime.
- **Dependências / compatibilidade / riscos:** Requisito Core >=1.5.35 da Storage 1.6.22 registrado no lote 2: 1.5.43 satisfaz numericamente; não atesta ABI/runtime. Testar fluid/slot transactions, buckets, upgrades, linked storages/controllers, Storage Create Integration, Backpacks e Thirst Was Reclaimed. Nenhum JAR local ou QA.
- **Fonte:** [publicação ou catálogo oficial CurseForge](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9806995).
- **Procedência:** declaração expressa do usuário e distribuição oficial; fontes complementares e limitações descritas abaixo. Não atribuir hashes nem metadata do novo JAR sem inspeção.

## Auditoria incremental e reconciliação

1.5.43.2504 — 25/11/2026, Release: corrige falha de preenchimento de baldes vazios durante smelting de esponja molhada. Catálogo oficial mostra 1.5.42.2496 como predecessor NeoForge 1.21.1, sem outra publicação intermediária. Versão base 1.5.43, build .2504 no JAR; metadata não relida. Auditorias anteriores permanecem históricas, inclusive lacuna de source 1.5.40/.41 que não são publicações independentes demonstradas.

## Histórico documental preservado

> Os dados abaixo correspondem aos snapshots e auditorias anteriores. Menções a versão física, atual, candidata, não instalada, hashes e dependências são históricas; as propriedades vigentes prevalecem.

> **Estado vigente — declaração do usuário de 22/11/2026:** `1.5.1` → **`1.5.42`**, NeoForge 1.21.1; JAR oficialmente publicado `sophisticatedcore-1.21.1-1.5.42.2496.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9758568)). Arquivo real local, SHA e metadata não relidos. Posição física histórica #518.

> **Auditoria:** Source/release chain 1.5.2–1.5.38 está documentada nas auditorias anteriores; 1.5.39.2489 corrige crash de worldgen quando pesos de tiers de backpacks somam zero. A 1.5.42.2496 (22/11) corrige linked storages perdidos por controllers após chunk unload, layout de colunas ocultas e crash de Stonecutter Upgrade ao mudar input. Não foram individualizados os deltas próprios de eventuais etapas intermediárias 1.5.40 e 1.5.41: lacuna de auditoria granular expressa, sem falsificar release ou funcionalidade.

> **Dependências:** Biblioteca de Sophisticated Backpacks (3.26.22 declarado), Sophisticated Storage (1.6.20 declarado), integrações e demais consumidores; ranges mínimos exatos dependem de metadata dos JARs e não podem ser inventados.

> **Riscos:** Shared linked inventory/fluid storage, concessões/segurança de acesso, memory slots, anti-dupe, stonecutter, compat Backpacks/Storage e multiplayer. Versão base documental 1.5.42, sufixo JAR .2496; metadata novo não inspecionado nem QA executado.

> **Contexto histórico:** registros abaixo com “instalado”, “atual” ou “não instalado” anteriores a 22/11/2026 descrevem o snapshot de setembro ou auditorias antigas. Os campos vigentes e esta declaração prevalecem. Não foram realizados testes de runtime, save ou multiplayer.

---


> **Snapshot físico histórico — 27/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física **#518**: JAR `sophisticatedcore-1.21.1-1.5.1.2341.jar`, mod id `sophisticatedcore`, runtime `1.5.1`, SHA-1 `a256b4d3c1218754a3172253e6bda644551be6a5`.
- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1

## Propriedades do banco

- **Mod:** Sophisticated Core
- **Arquivo JAR instalado (declarado):** `sophisticatedcore-1.21.1-1.5.42.2496.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9758568)), sem leitura do arquivo local.
- **Versão instalada declarada:** `1.5.42` (anterior `1.5.1`, NeoForge/Minecraft 1.21.1); metadata novo não lido.
- **Estado no pack:** `1.5.42` declarada instalada pelo usuário, como autoridade do inventário documental; JAR local e QA não verificados.
- **Estado da pesquisa:** alvo/JAR e cadeia histórica conferidos conforme seção vigente; lacunas específicas indicadas sem certificação indevida.
- **Decisão:** Manter
- **Categoria:** Biblioteca
- **Função:** Shared core/library for the Sophisticated ecosystem, centralizing reusable inventory/storage, upgrade, filtering/settings, serialization/sync and common infrastructure consumed by Backpacks/Storage/addons.
- **Dependências:** Biblioteca de Sophisticated Backpacks (3.26.22 declarado), Sophisticated Storage (1.6.20 declarado), integrações e demais consumidores; ranges mínimos exatos dependem de metadata dos JARs e não podem ser inventados.
- **Sobreposição:** Infrastructure library; no standalone storage system to compare. Removing it while consumers remain would break the Sophisticated stack.
- **Compatibilidade/Riscos:** Shared linked inventory/fluid storage, concessões/segurança de acesso, memory slots, anti-dupe, stonecutter, compat Backpacks/Storage e multiplayer. Versão base documental 1.5.42, sufixo JAR .2496; metadata novo não inspecionado nem QA executado.
- **Observações:** JAR físico `sophisticatedcore-1.21.1-1.5.1.2341.jar`, runtime 1.5.1. It has no independent gameplay proposition; value/necessity derives from consumers. Previous 1.4.x/1.5.1.2333 references are historical.
- **Procedência:** modlist(1).txt física atual de 27/09/2026 + CurseForge official Sophisticated Core 1.5.1.2341 + direct installed consumers in current modlist.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9758568
- **Atualização/Status:** 22/11/2026 — `1.5.1` → `1.5.42` por declaração de instalação. Source/release chain 1.5.2–1.5.38 está documentada nas auditorias anteriores; 1.5.39.2489 corrige crash de worldgen quando pesos de tiers de backpacks somam zero. A 1.5.42.2496 (22/11) corrige linked storages perdidos por controllers após chunk unload, layout de colunas ocultas e crash de Stonecutter Upgrade ao mudar input. Não foram individualizados os deltas próprios de eventuais etapas intermediárias 1.5.40 e 1.5.41: lacuna de auditoria granular expressa, sem falsificar release ou funcionalidade.
- **Histórico da decisão:** Mantido as core estrutural do ecossistema Sophisticated. Revalidated on 11/09/2026 against physical runtime 1.5.1.2341 and direct installed consumers.
- **Data da última decisão:** 2026-08-22

# Dossiê operacional — padrão Alex's Mobs

> **ESCOPO CANÔNICO.** Runtime físico: `sophisticatedcore-1.21.1-1.5.1.2341.jar`, mod id `sophisticatedcore`, versão `1.5.1`, NeoForge 1.21.1. É a **library compartilhada** do ecossistema Sophisticated e possui consumers diretos instalados; a decisão vigente **Manter** é preservada.

## 1. Identidade e papel
- **Mod:** Sophisticated Core.
- **JAR:** `sophisticatedcore-1.21.1-1.5.1.2341.jar`.
- **Mod id:** `sophisticatedcore`.
- **Versão:** `1.5.1`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Ambiente:** Client & Server como library compartilhada.
- **Papel:** infraestrutura comum para os mods Sophisticated.
## 2. Consumers físicos comprovados
No snapshot atual, consumers inequívocos incluem:
- Sophisticated Backpacks `3.26.3`;
- Sophisticated Storage `1.5.91`;
- Sophisticated Backpacks Create Integration `0.2.0`;
- Sophisticated Storage Create Integration `0.1.21`.
Outros addons do pack também usam APIs/conteúdo do ecossistema.
## 3. Necessidade estrutural
Sophisticated Core não tem proposta de gameplay independente. Sua presença é justificada pela árvore de dependências dos consumers.
Removê-lo enquanto Backpacks/Storage permanecem não é uma otimização válida; tende a resultar em dependency failure/class loading errors.
## 4. Shared upgrade infrastructure
A família Sophisticated compartilha conceitos de upgrades, slots, filters e settings. Core centraliza abstrações reutilizadas para que Backpacks e Storage não mantenham implementações incompatíveis do mesmo sistema.
O consumer continua owner do container concreto; Core fornece a infraestrutura.
## 5. Inventory/storage contracts
Core participa dos contratos comuns de inventory/storage utilizados pelos consumers. Mutation real deve continuar server-authoritative e passar pelo container/provider apropriado.
A library não deve criar um segundo inventário independente apenas por expor helpers/capabilities.
## 6. Filters e settings
Settings de upgrades/filtros precisam serializar, sincronizar e persistir de forma consistente entre consumers.
Uma alteração de Core pode afetar vários mods simultaneamente; por isso bugs de filter/settings em Backpacks e Storage podem ter causa compartilhada.
## 7. Serialization
State comum de upgrades/settings/components depende de schemas/codecs/serialization da linha. Update com mudança incompatível pode produzir:
- defaults inesperados;
- state perdido;
- data antiga não reconhecida;
- modifiers/upgrades reaplicados.
Backup e teste de mundo são obrigatórios antes de update major do stack.
## 8. Network/sync boundary
GUI e state de container precisam ser sincronizados entre servidor/cliente. Core fornece infraestrutura comum para essa comunicação onde usada pelos consumers.
Cliente não deve ser authority de stack count, upgrade install ou filter funcional.
## 9. ABI/API boundary
Como library, o maior risco é **version skew**: consumer compilado contra API diferente da disponível em runtime.
Sintomas típicos incluem `NoSuchMethodError`, `NoClassDefFoundError`, registry failures ou comportamento silenciosamente quebrado após update parcial.
## 10. Update policy do stack
Atualizar Core isoladamente sem checar Backpacks/Storage/integrations é alto risco. O caminho seguro é tratar versões do ecossistema como conjunto compatível e validar requirements publicados.
A modlist física, não uma versão upstream isolada, continua authority do runtime atual.
## 11. Client / server
Mesmo sem gameplay próprio, Core pode conter infraestrutura usada nos dois lados. Dedicated server precisa carregar a versão compatível quando consumers server-side dependem dela.
Client-only removal não é seguro se o modpack distribui consumers que referenciam classes comuns.
## 12. Lifecycle compartilhado
Regression surfaces:
- game bootstrap/registries;
- login/network handshake;
- container open/close;
- install/remove upgrade;
- data/config reload quando aplicável;
- save/restart;
- chunk load de storage colocado;
- assembly/disassembly via integrations Create.
## 13. Relação com Backpacks
Backpacks usa Core para infraestrutura comum, mas mantém ownership de backpack inventory, tiers e lifecycle portátil/placed.
Bug reproduzível apenas em backpack pode estar no consumer; bug idêntico em Backpack + Storage sugere investigar Core/shared layer.
## 14. Relação com Storage
Sophisticated Storage reutiliza o mesmo ecossistema de upgrades/settings em containers estacionários.
Core não decide topology/controller/storage block state específico; esses pertencem a Storage.
## 15. Create integrations
As duas bridges Create dependem de Core além de seus providers específicos. Movement/contraption state pode exercitar serialization/capability paths compartilhados.
Update parcial de Core pode quebrar integrations mesmo quando Backpacks/Storage básicos ainda parecem funcionar.
## 16. Addons externos
Ars Sophisticated Compatibility e outros addons presentes podem consumir APIs do ecossistema. Isso amplia o blast radius de mudanças de Core.
Compatibilidade precisa ser avaliada por requirements/boot/runtime, não por nome semelhante.
## 17. Performance
A library em si não deve ser avaliada por “conteúdo visível”. Custo deriva dos consumers e dos paths compartilhados executados.
Profiling deve apontar método/consumer/path concreto antes de culpar/remover Core.
## 18. Riscos técnicos
1. **ABI drift:** consumer espera método/classe diferente.
2. **Version skew:** apenas um membro do stack é atualizado.
3. **Serialization regression:** settings/upgrades perdem state.
4. **Packet mismatch:** GUI/state diverge client↔server.
5. **Registry mismatch:** upgrade/type não registra corretamente.
6. **Shared bug blast radius:** Backpacks e Storage quebram simultaneamente.
7. **Addon incompatibility:** third-party integration usa API antiga.
8. **Partial update false-positive:** boot funciona, feature específica quebra depois.
## 19. Matriz de testes
- [ ] Dedicated server inicia com Core 1.5.1 e todos consumers físicos.
- [ ] Backpacks abre/edita upgrades/settings sem erro.
- [ ] Storage abre/edita upgrades/settings sem erro.
- [ ] Create integrations carregam e executam assembly básico.
- [ ] Addon externo Sophisticated relevante carrega sem linkage error.
- [ ] Save/restart preserva filters/settings dos dois consumers principais.
- [ ] Multiplayer container sync não gera ghost stacks.
- [ ] Upgrade install/remove sincroniza cliente e servidor.
- [ ] Dependency/version scan confirma requirements do stack antes de qualquer update.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 20. Evidências e limites
- Modlist física atual: Core 1.5.1.2341 e consumers diretos instalados.
- CurseForge oficial: Sophisticated Core é a library dos mods Sophisticated e a build física é Release 1.21.1.
- Catálogo atual: Backpacks, Storage e bridges Create dependem explicitamente do Core.
- **Limite:** classes/APIs internas específicas não foram inventadas sem source exato; o dossiê documenta o contrato compartilhado observado/publicado e mantém runtime tests pendentes.

## 21. Atualização upstream 1.5.2.2343 — não instalada
A versão física continua **1.5.1.2341**. O CurseForge lista **sophisticatedcore-1.21.1-1.5.2.2343.jar** como release NeoForge 1.21.1 de 27/09/2026.

Entre a build física 2341 e a release 2343, o source oficial registra como mudança funcional principal **shared linked storage support**. Esse contrato compartilhado é relevante porque Backpacks, Storage e as integrações Create consomem infraestrutura do Core; a bridge Sophisticated Backpacks Create Integration 0.2.1.171 publicada no mesmo ciclo declara atualização de sua integração de linked storage para o Core mais recente.

Não se atribui esse comportamento ao runtime 1.5.1 instalado. Uma promoção deve ser feita de forma coordenada com os consumers Sophisticated para evitar version skew de API/serialization/link state.

Gate de regressão: linked storage entre Backpacks/Storage, Create integrations, save/restart, chunk unload/reload, multiplayer sync, filtros/upgrades sobre storage compartilhado e abertura de inventories montados.

Fontes upstream: https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?page=1&pageSize=20&version=1.21.1 ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/f5ec6fb7636a867f87e37cc388077be20221abfe

> **Atualização/Status — valor histórico preservado do Notion:** RECONCILIADO EM 27/09/2026 — Sophisticated Core 1.5.1.2341 permanece físico; consumer Sophisticated Backpacks reconciliado para 3.26.3.


## 22. Atualizações upstream 1.5.4.2356 → 1.5.5.2363 — não instaladas
A cadeia posterior ao runtime físico `1.5.1.2341` foi revisada até a release mais recente de 03/10/2026. Para NeoForge 1.21.1, as releases relevantes são **1.5.2.2343 → 1.5.4.2356 → 1.5.5.2363**; não há release pública 1.5.3 nessa sequência do CurseForge.

### 1.5.2.2343 — shared linked storage
Já documentada acima: introduz infraestrutura compartilhada de **linked storage**, ampliando o contrato de persistência, sincronização e integração consumido por Backpacks/Storage e bridges.

### 1.5.4.2356 — migração e memory settings
O changelog/source upstream corrige problemas com impacto direto em integridade de dados:
- **Backpacks e Storages perdendo item data ao migrar mundos**;
- **crash nas memory settings ao desmarcar slots**.

O source adiciona normalização de ItemStacks legados via DataFixer antes de reconstruir inventories, inclusive preservando contagens estendidas e custom data. Isso torna save migration um gate obrigatório para qualquer promoção do Core.

### 1.5.5.2363 — links de storage
O source oficial da 1.5.5 corrige **storage links perdendo conexões quando um barrel era quebrado**. É uma correção de consistência da malha de linked storage/controller, não apenas cosmética.

### Política para este pack
O runtime físico documentado continua **1.5.1.2341**. A 1.5.5.2363 é a mais recente disponível, mas Sophisticated Core é uma library compartilhada e não deve ser atualizada isoladamente sem validar version skew com os consumers físicos. O snapshot atual contém, entre outros, Sophisticated Backpacks 3.26.3.2158 e Sophisticated Storage 1.5.91.2127, além das integrações Create.

**Recomendação:** tratar a promoção como atualização coordenada do ecossistema Sophisticated. O fato de existirem releases mais novas dos consumers não autoriza alterá-los nesta tarefa, porque eles não fazem parte do lote solicitado.

### Gate de regressão adicional
- cópia/migração de mundo antigo com inventories preenchidos;
- nested backpack/custom data e stacks com contagem não trivial;
- memory settings: select/unselect individual e all;
- linked barrels: break/place/relink, chunk unload/reload e restart;
- multiplayer container sync e absence de ghost/lost stacks;
- Backpacks + Storage + ambas as Create integrations no mesmo runtime.

Fontes upstream: CurseForge Sophisticated Core 1.5.4.2356 e 1.5.5.2363; commits oficiais `0c393553fb16a8195bb2f8a7a4b656176680734b` e `1a284cdd4445897264ff0131344ded6f1ddcacc7` em `P3pp3rF1y/SophisticatedCore`.

## 23. Atualizações upstream 1.5.6.2374 → 1.5.7.2381 — 10/10/2026

**Autoridade física:** `sophisticatedcore-1.21.1-1.5.1.2341.jar` / 1.5.1. As seções 21–22 deste dossiê já preservam a cadeia **1.5.2.2343 → 1.5.4.2356 → 1.5.5.2363**: shared linked storage, prevenção da perda de item data em migração de mundo, crash de memory settings ao desmarcar slots e perda de storage links após quebra de barrel. **Não existe release pública 1.5.3 para NeoForge 1.21.1 no índice verificado.**

### 1.5.6.2374 (05/10/2026)
O arquivo `sophisticatedcore-1.21.1-1.5.6.2374.jar` foi publicado para NeoForge 1.21.1, mas **o changelog técnico específico não foi isolado com segurança nesta auditoria**. Não atribuir à 1.5.6 features/fixes vistos em versões vizinhas ou de outro Minecraft.

### 1.5.7.2381 (06/10/2026)
O arquivo `sophisticatedcore-1.21.1-1.5.7.2381.jar` é a release pública mais recente NeoForge 1.21.1 identificada em 10/10. Changelog publicado:
- corrige **dimensões do ícone do Ender Linker** na interface;
- atualiza **traduções espanholas**.

O primeiro fix é visual, mas o comportamento de linked storage continua sendo o risco fundamental herdado da série 1.5.2–1.5.5. Não deduzir correção de corrupção de dados na 1.5.7 quando o upstream só documenta correção do ícone.

### Contrato de atualização e gate
Sophisticated Core deve ser promovido **coordenadamente** com Sophisticated Backpacks (físico 3.26.3, upstream 3.26.9), Sophisticated Storage (físico 1.5.91, upstream 1.6.2), bridges Create (Storage Create físico 0.1.21; Backpacks Create físico 0.2.0) e Sophisticated JEI Index. Em cópia do mundo verificar migração e fidelidade de data components, linked barrels/backpacks, break/relink, controller, memory slot selection, Ender Linker icon scaling em GUI grande/pequena, multiplayer concurrent sync, reload, chunks e save/restart. Compatibilidade não pode ser inferida de arquivo CurseForge recente nem de CI documental.

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?version=1.21.1 ; https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9083874

**Estado:** físico permanece 1.5.1.2341, disponível 1.5.7.2381; **promover somente após confirmação de manifests e teste de integração**.

## Reauditoria de publicação e compatibilidade — 13/10/2026

**Projeto:** Sophisticated Core. **Última release pública identificada para Minecraft 1.21.1 / NeoForge:** `1.5.11.2394` (`sophisticatedcore-1.21.1-1.5.11.2394.jar`). **Referência oficial:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all.

Release NeoForge 1.21.1 de 12/10/2026, sucedendo 1.5.7.2381 e versões anteriores. Biblioteca compartilhada: migrar somente após alinhar Sophisticated Backpacks 3.26.12, Sophisticated Storage 1.6.4 e duas bridges Create (Backpacks 0.2.3; Storage 0.1.23). Changelog granular desta build não foi estabelecido; não inferir semântica de upgrades/handlers. Validar serialização de NBT/data components, capabilities, networking menus, automação, filtros, limite de stack, movimentação com contraptions, load/unload e mundos persistentes; rollback com backup.

**Autoridade física:** permanece o JAR/versão registrados nas seções históricas deste dossiê e na `modlist(1).txt`; NÃO foi disponibilizada nova lista física nem realizada instalação/teste in-game. **Recomendação:** atualização física pendente de reconciliação de dependências, SHA e validações; não interpretar o número publicado como versão instalada. **Filename `.md`:** ✅ herdado e versão do JAR físico preservados conforme protocolo canônico.

## Contrato upstream coordenado — 13/10/2026

**Autoridade física preservada:** `sophisticatedcore-1.21.1-1.5.1.2341.jar`, runtime `1.5.1` e SHA-1 históricos do snapshot; não houve dump novo ou alteração de JAR. **Candidato upstream, não instalado:** `sophisticatedcore-1.21.1-1.5.11.2394.jar`, NeoForge 1.21.1, publicado em 12/10/2026. [CurseForge oficial](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?version=1.21.1).

O [source 1.21.x pinado em `400660f2d4e6165076977b09e66cae26a7f2dfd3`](https://github.com/P3pp3rF1y/SophisticatedCore/tree/400660f2d4e6165076977b09e66cae26a7f2dfd3) declara `mod_version=1.5.11`, Minecraft `[1.21.1,1.21.2)` e NeoForge `[21.1.229,)` em `gradle.properties`. O [template NeoForge](https://github.com/P3pp3rF1y/SophisticatedCore/blob/400660f2d4e6165076977b09e66cae26a7f2dfd3/src/main/templates/META-INF/neoforge.mods.toml) inclui JEI opcional/client-only e mixin Create condicionado ao mod Create. O pack histórico registra NeoForge 21.1.250 e Create 6.0.10, que atendem os respectivos pisos numéricos.

**Dependentes candidatos:** Backpacks 3.26.12.2208 e Storage 1.6.5.2176 declaram Core `[1.5.9,)` obrigatório nos templates, após expansão do Gradle; a versão 1.5.11 está acima desse piso. Ambas as bridges Create exigem suas bases específicas, sem Core como dependência direta no template, mas usam suas APIs transitivamente. O changelog exclusivo Core 1.5.11 não foi isolado, portanto não são atribuídos novos métodos não documentados.

**QA pendente:** verificar o manifesto expandido do JAR publicado, ID `sophisticatedcore`, hash, Java/NeoForge, contratos com Sophisticated JEI Index 1.2.3, Thirst Upgrade, Ars Compat e create_sophback_compat; migrar cópia de mundo com item data/NBT/data components, storage links, memory settings, linked upgrades, menus multiplayer e save/restart. Rollback requer JARs e mundo coerentes. **Estado: PENDENTE de validação binária/runtime; nenhuma instalação/teste executado.**


## Compatibilidade estática dos targets de mixin Reclaimed 3.0.6 — 13/10/2026

**Status: targets presentes no SOURCE candidato; aplicação binária/runtime NÃO VERIFICADA.** A instalação histórica permanece `sophisticatedcore-1.21.1-1.5.1.2341.jar` / runtime `1.5.1`, SHA-1 e versão física previamente certificados no inventário, sem novo acesso ao JAR. A revisão abaixo usa apenas a [branch oficial do Core `1.21.x`, commit `400660f2d4e6165076977b09e66cae26a7f2dfd3` de 13/10/2026](https://github.com/P3pp3rF1y/SophisticatedCore/tree/400660f2d4e6165076977b09e66cae26a7f2dfd3), cujo `gradle.properties` indica `mod_version=1.5.11`; **não equivale a extrair o JAR publicado `1.5.11.2394`**. O source de [Thirst Was Reclaimed `3.0.6` commit `3a4326893b726010bbd7580c557de3d8447fc8a9`](https://github.com/mlus-asuka/Thirst-Was-Reclaimed/tree/3a4326893b726010bbd7580c557de3d8447fc8a9) é o consumidor dos alvos; o pack mantém **Reclaimed `3.0.5`**, que ainda não contém esses mixins específicos de tanques.

**Matriz de correspondência entre source e mixin:**

| Mixin upstream em Reclaimed 3.0.6 | Elemento-alvo observado no source Core 1.5.11 | Evidência e limite |
|---|---|---|
| `MixinTankUpgradeWrapper`: `@Inject(method="getCustomFluidHandler", at=@At("RETURN"), require=1)` | `TankUpgradeWrapper.getCustomFluidHandler(ItemStack)` privado estático e map `CUSTOM_FLUIDHANDLER_FACTORIES` | **Método e campo existem**; ainda sem bytecode local, remapping aplicado ou prova de injeção |
| `MixinTankUpgradeWrapper`: `@Redirect(method="fill", target=FluidStack.setAmount(int), require=1)` | `TankUpgradeWrapper.fill(FluidStack, FluidAction, boolean)` chama `contents.setAmount(contents.getAmount() + toFill)` apenas para tanque não vazio e `EXECUTE` | **Ponto de chamada presente**; validação de descritores e contagem da injeção depende do JAR real |
| `MixinSwapEmptyFluidContainerHandler`: `@Inject(method="<init>", at=@At("RETURN"), require=1)`; `@Inject(method="fill", at=@At("RETURN"), require=1)` | Classe interna `TankUpgradeWrapper$SwapEmptyFluidContainerHandler`, construtor e `fill(FluidStack, FluidAction)` estão presentes | **Elementos presentes**; não confundir nome de classe interna com uma API pública estável |
| `MixinSwapEmptyFluidContainerHandler`: `@Redirect(method="*", target=ItemStack.isSameItemSameComponents, require=1, allow=1)` | Há chamada à comparação em `SwapEmptyFluidContainerHandler.drain(FluidStack, FluidAction)` | **Callsite presente**; o wildcard e o método compilado precisam de validação Mixin real |
| `MixinSwapEmptyFluidContainerHandler`: `@ModifyVariable(method="drain(FluidStack,FluidAction)", at=@At("HEAD"), argsOnly=true, require=1)` | `SwapEmptyFluidContainerHandler.drain(FluidStack, FluidAction)` presente | **Assinatura Java compatível no source**; index de variável, descriptor gerado e conflito com outros transformers não testados |

**Interação que explica mistura de purezas:** o Core `fill(...)` rejeita fluidos com componentes diferentes usando `FluidStack.isSameFluidSameComponents`; o Reclaimed [`MixinFluidStack`](https://github.com/mlus-asuka/Thirst-Was-Reclaimed/blob/3a4326893b726010bbd7580c557de3d8447fc8a9/src/main/java/cn/mlus/thirst/foundation/mixin/MixinFluidStack.java) intercepta esse comparador globalmente para **água**, removendo de cópias somente o componente `ThirstComponent.PURITY` ao comparar. O mixin tem trava `ThreadLocal` para não recursar. A lógica de Reclaimed [`MixinTankUpgradeWrapper`](https://github.com/mlus-asuka/Thirst-Was-Reclaimed/blob/3a4326893b726010bbd7580c557de3d8447fc8a9/src/main/java/cn/mlus/thirst/foundation/mixin/sophisticated/MixinTankUpgradeWrapper.java) tenta então conservar a pureza **mínima/mais suja** durante o `EXECUTE`. **Implicação de QA:** conferir em **todo provider de fluidos do pack**, não só Sophisticated, que ignorar diferenças de pureza na comparação não permita bypass de qualidade da água, vazamento de componentes ou mutações em `SIMULATE`.

**Limite dos testes upstream:** [`tests/sophisticated/README.md`](https://github.com/mlus-asuka/Thirst-Was-Reclaimed/blob/3a4326893b726010bbd7580c557de3d8447fc8a9/tests/sophisticated/README.md) registra **2 GameTests** usando NeoForge `21.1.215`, Core `1.3.89.1239`, Backpacks `3.25.14.1410`; o autor aponta bloqueio para validar Core histórico `1.5.1.2341`. **Não extrapolar** passes para Core `1.5.11`, Backpacks `3.26.12` ou Reclaimed `3.0.6` no modpack real. [Source dos GameTests](https://github.com/mlus-asuka/Thirst-Was-Reclaimed/blob/3a4326893b726010bbd7580c557de3d8447fc8a9/tests/sophisticated/java/cn/mlus/thirst/compat/sophisticated/SophisticatedPurityGameTests.java) verifica pureza 0–3 em bottle, tank, simulação, inserção inválida, serialização e mixing.

**Gate de promoção NÃO EXECUTADO:** obter hashes/manifestos e bytecode dos JARs publicados Core `1.5.11` e Reclaimed `3.0.6`; executar bootstrap cliente e servidor com Mixin diagnostics e conferir cada `require=1` efetivamente aplicado; testar tanks e água de purity 0–3 nos dois sentidos, `SIMULATE` sem mutações, remainders de garrafas/buckets, serialização/recarga, pipes Create, outros fluid handlers, contraptions e multiplayer. Registrar logs reais; reverter juntos Core/Reclaimed/Backpacks e backup do mundo ao detectar quebra. **Classificação: correspondência estrutural source POSITIVA; compatibilidade efetiva PENDENTE.**

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Sophisticated Core
- **Último candidato 1.21.1 / NeoForge localizado:** **1.5.17.2426 (Release, 21/10)**
- **Estado:** **CANDIDATO COORDENADO**
- **Gate de promoção:** Não atualizar isoladamente. Validar junto de Backpacks, Storage, bridges Create e consumers; exigir anti-dupe, linked inventories, reopen/save/restart, chunk unload e dedicated server.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/8839323

## Auditoria acumulada — lote 11–20 (22/10/2026)

**Físico:** Sophisticated Core 1.5.1 (o dossier registra divergências internas de build e não as apaga). **Última release NeoForge Minecraft 1.21.1:** 1.5.17.2426 (21/10). Não confundir com 1.5.18 para 26.x nem com builds Forge 1.20.1.

### Marcos intermediários e suas evidências

| Release / período | Fonte e delta verificável |

|---|---|

| 1.5.2.2343 (setembro) | Shared linked storage para Sophisticated. |

| 1.5.4.2356 (outubro) | Correções de migração de inventários e estados de memory settings (detalhes nas seções 21–22 deste dossier). |

| 1.5.5.2363 (outubro) | Link de storages perde conexão ao quebrar barrel: fix de source. |

| 1.5.6.2374 (05/10) | Melhorias de estado e sincronização de storages linked; consultar seção 23 do dossier. |

| 1.5.7.2381 (06/10) | Ender Linker icon dimensions e traduções; consultar seção 23. |

| Releases posteriores 1.5.8–1.5.17 (outubro, culminando em 1.5.17.2426 em 21/10) | O catálogo oficial 1.21.1 comprova 1.5.14.2413 (17/10), 1.5.15.2417 e 1.5.16.2422 (19/10), 1.5.17.2426 (21/10); source branch 1.21.x registra a sequência detalhada abaixo. A associação exata de cada commit a cada artefato exige tags/manifesto e permanece NÃO RESOLVIDA; não se presume que o commit anterior à data pertença necessariamente à release imediata. |

### Sequência de mudanças source na janela 06/10–21/10

- 06/10: localizações, e icon sizing para Ender Linker.

- 10/10: grupos linked compartilhados Backpacks/Storage e fix de depósitos de controller após chunk unload.

- 12/10: item actions deixam de contornar claim protection.

- 13/10: controller deposit com filtros de mod deixa de perder itens; acesso de claims obrigatório em endpoints.

- 15/10: handlers de controller passam a extrair novos itens após refresh.

- 16/10: loaded-block-entity lookup evita carregar chunks indevidamente.

- 19/10: wrapper caches para storage stacks copiadas deixam de crescer; crafting upgrade recipe transfer não pode void leftover items.

- 21/10: pump upgrades deixam de acessar tanques próximos contornando claims.

**Risco cumulativo:** perda/duplicação de item em linked storage, controller transfers, chunk unload, filter, leftover recipe, memory settings, claim bypass, fluid/pump e version skew. Cotejar em conjunto Core, Backpacks, Storage, bridges Create, Thirst Reclaimed/mixins, JEI e dedicated server; fazer cópia de mundo, controlar hashes dos três JARs e testar save/restart e multiplayer. O source publicado não é teste de integração nem prova de qual build empacotou cada commit.

**Fontes primárias:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?page=1&pageSize=20&version=1.21.1 ; https://github.com/P3pp3rF1y/SophisticatedCore/commits/1.21.x ; commits: https://github.com/P3pp3rF1y/SophisticatedCore/commit/a25986c3b ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/9bdc66d50 ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/10b92475f ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/646973452 ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/149104468 ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/3094ea5fa ; https://github.com/P3pp3rF1y/SophisticatedCore/commit/176692b25 .

**Limite pendente para certificação da auditoria integral por release:** matriz pública individual dos pacotes 1.5.8–1.5.13 e 1.5.14–1.5.17 com changelog de cada build; por ausência desse mapeamento, este item segue **BLOQUEADO para remoção da lista de acompanhamento**. Os fatos verificados não são uma licença para inferir changelog.

## Matriz de publicação e correções upstream — 23/10/2026

**Versão física do snapshot:** `sophisticatedcore-1.21.1-1.5.1.2341.jar`, metadata runtime `1.5.1`. **Última publicação NeoForge 1.21.1:** `sophisticatedcore-1.21.1-1.5.17.2426.jar`, 21/10/2026. Esta matriz identifica **todas as doze publicações efetivamente listadas** após o artefato instalado; números como 1.5.3 e 1.5.8–1.5.10 não correspondem a releases publicadas nesse filtro e não recebem changelog fictício.

| Release 1.21.1 | Data | Fonte/alteração técnica sustentada |
|---|---|---|
| 1.5.2.2343 | 27/09 | **Shared linked storage**; implementação de armazenamento vinculado compartilhado (commit `f5ec6fb76`) |
| 1.5.4.2356 | 02/10 | Correções de migração de mundos com perda de item e crash ao desmarcar slots de memória (commits `0c393553f`, `55a74398b`, Oct 1) |
| 1.5.5.2363 | 02/10 | Correção de storage links desconectando após quebra de barril (commit `1a284cdd4`) |
| 1.5.6.2374 | 05/10 | Corrigida sincronização de settings de linked storage e preservação dos grupos quando endpoints desaparecem (commit `3127d3e66`) |
| 1.5.7.2381 | 06/10 | Correção de ícone Ender Linker e atualização da tradução espanhola (commits `8a3966f36`, `15394b3e1`) |
| 1.5.11.2394 | 12/10 | Commits da janela Oct 10–12: grupos compartilhados de links, controller deposits após unload de chunk e item actions não respeitando permissões de claims (`5452f932d`, `16b0bbc36`, `176692b25`). Verificar vinculação exata de cada commit ao binário |
| 1.5.12.2400 | 13/10 | Commit Oct 13: correção de depósitos do controller com filtros de conteúdo de mods (`3094ea5fa`), mais cleanup de código (`400660f2d`) |
| 1.5.13.2404 | 15/10 | Correção de controllers incapazes de extrair itens novos após refresh do handler (`149104468`) |
| 1.5.14.2413 | 17/10 | Correção confirmada no **changelog exato do JAR**: consultar block entities carregadas não deve carregar chunks indevidamente (`646973452`) |
| 1.5.15.2417 | 19/10 | Release confirmada; mudanças entre publicações 1.5.14 e 1.5.16 incluem crescimento indevido de wrapper cache para stacks copiados e perda de leftover em recipe transfers; **atribuição individual a 1.5.15 não pinada ao binário** |
| 1.5.16.2422 | 19/10 | Release confirmada; mesmos commits de janela Oct 19 (`10b92475f`, `9bdc66d50`); **atribuição individual a 1.5.16 não pinada ao binário** |
| 1.5.17.2426 | 21/10 | Corrigido Pump Upgrade ignorando claims ao acessar tanques próximos (`a25986c3b`) |

**Fontes de autoridade:** filtro de todas as releases exatas da linha https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?gameVersionTypeId=6&page=1&pageSize=20&version=1.21.1 ; fonte da correção 1.5.14 https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9229216 ; histórico oficial de commits https://github.com/P3pp3rF1y/SophisticatedCore/commits/1.21.x .

**Impactos relevantes para adicionar à avaliação do pack:** claims/permissions (Pump e Item Actions) têm implicações de proteção de bases e acesso não autorizado; fix de queries de block entities reduz chunkloads incidentais e risco de impacto de servidor; refresh dos handlers/linked groups evita perda/aparente inacessibilidade de itens; wrappers de storages copiados devem ser checados quanto ao consumo de memória; recipe transfer exige teste de leftovers e de conservação de itens. Dependentes/backpacks/storage devem atualizar de modo coordenado, principalmente pela ABI/shared linked storage e mixins de Thirst Was Reclaimed 3.0.6.

**Limite de completude:** a sequência de **releases** está integralmente inventariada e os commits relevantes do período estão nominados. Entretanto a prova 1:1 sobre **qual das builds 1.5.15 e 1.5.16 contém cada correção de 19/10** ainda requer changelog/compare/tag específico. Nenhum teste in-game realizado e nenhuma promoção do JAR; **continuar item 12 pendente para a exigência de auditoria release-by-release estrita**.

## Reconciliação por commit e versão explícita — 23/10/2026 (Core 1.5.8–1.5.17)

**Autoridade física histórica permanece:** posição **#518**, `sophisticatedcore-1.21.1-1.5.1.2341.jar`, mod id `sophisticatedcore`, runtime **1.5.1** (build 2341 no filename). **Projeto oficial CurseForge 618298**, categorias atuais **API and Library**, coerentes com a pasta. A última Release publicada para **Minecraft 1.21.1/NeoForge** continua **`sophisticatedcore-1.21.1-1.5.17.2426.jar`**, 21/10/2026; versões 1.5.18 publicadas para **Minecraft 26.x** não se aplicam automaticamente. A matriz anterior já inventariou os **12 JARs** posteriores ao instalado. Esta revisão encerra especificamente o mapeamento de versões `1.5.8/1.5.9` e `1.5.15/1.5.16`, antes indicado como incompleto.

### Evidência mais forte: o próprio commit altera `mod_version`

Os commits abaixo pertencem à branch oficial **`P3pp3rF1y/SophisticatedCore:1.21.x`** para Minecraft 1.21.1 e contêm mudança de versão explícita **no mesmo diff que a correção de código**. Isso permite separar os deltas de source por versão com mais precisão que apenas a data do commit:

| Commit oficial | Transição em `gradle.properties` | Correção identificada |
|---|---|---|
| `5452f932d` | `1.5.7 → 1.5.8` | Grupos linked compartilhados entre Backpacks/Storage e mudanças da janela de 10/10 já analisadas |
| `16b0bbc36` | `1.5.8 → 1.5.9` | Controller deposit após chunk unload e demais fixes daquela janela |
| `176692b25` | `1.5.9 → 1.5.11` | Ações de itens precisam respeitar proteção/claims (janela 12/10) |
| `3094ea5fa` | `1.5.11 → 1.5.12` | Controller deposit com filtros de conteúdos de mods, sem perda de itens |
| `149104468` | `1.5.12 → 1.5.13` | Controller consegue extrair novos itens após refresh de handlers |
| `646973452` | `1.5.13 → 1.5.14` | Consultas a block entities carregadas não devem acionar carregamento de chunk |
| **`10b92475f53f`** | **`1.5.14 → 1.5.15`** | **Corrige crescimento indevido de cache de wrappers de storage stacks copiadas** |
| **`9bdc66d50911`** | **`1.5.15 → 1.5.16`** | **Corrige descarte/perda de sobras ao transferir receitas de crafting upgrade** |
| `a25986c3bd74` | `1.5.16 → 1.5.17` | Pump Upgrades não devem ignorar permissões/claims ao acessar tanques próximos |

**Atenção ao limite da sequência publicada:** a existência dos commits de source **1.5.8 e 1.5.9 não significa que foram publicados JARs NeoForge 1.21.1 com esses números**. Na lista CurseForge filtrada, o próximo arquivo após **1.5.7.2381** é **1.5.11.2394**; portanto os deltas presentes no source entre 1.5.7 e 1.5.11 são tratados como **conteúdo acumulado na primeira release publicada 1.5.11**, não como dois releases adicionais. Números `1.5.10` e `1.5.3` também não devem originar releases imaginárias.

### Deltas exclusivos 1.5.15 e 1.5.16 — pendência anterior corrigida

**1.5.15.2417 — Release NeoForge 1.21.1 de 19/10; commit source `10b92475f53f`.**

- `StorageWrapperRepository` deixa de acumular wrappers compartilhados inadequadamente para **ItemStacks copiados**; a implementação passa a organizar cache UUID por **ThreadGroup** com valores fracos, em vez de misturar wrappers de grupos de threads.
- Adiciona tratamento de listeners e callbacks de refresh com remoção/limpeza apropriada para caches de upgrades e inventários; isso deve ser testado para impedir referências obsoletas e efeitos de refresh duplicados.
- O source incorpora testes unitários direcionados à separação por thread group e limpeza dos caches. **Não afirmar que os testes rodaram neste modpack**.
- **Evidência direta:** https://github.com/P3pp3rF1y/SophisticatedCore/commit/10b92475f53f .

**1.5.16.2422 — Release NeoForge 1.21.1 de 19/10; commit source `9bdc66d50911`.**

- Corrige fluxo server-side de **recipe transfer** do crafting upgrade que podia **destruir itens remanescentes** ao devolver ingredientes/leftovers ao inventário.
- O método de reinserção passa a usar `Slot.safeInsert` e a carregar explicitamente o **stack restante** após cada inserção, em vez de mutar manualmente contadores ou tratar parte não inserida como consumida.
- O source contém teste de regressão para transferência de itens do inventário de crafting a um handler existente. **Não confundir teste do repositório com QA executada neste pack**.
- **Evidência direta:** https://github.com/P3pp3rF1y/SophisticatedCore/commit/9bdc66d50911 .

A sequência documental fica agora **1.5.14.2413 → 1.5.15.2417 (wrapper cache/thread groups) → 1.5.16.2422 (recipe transfer/leftovers) → 1.5.17.2426 (Pump/claims)**, com identidade técnica de cada uma demonstrada nos respectivos source commits. Os números do JAR/build provêm do catálogo CurseForge, enquanto os números `mod_version` provêm dos commits — ambas as evidências são necessárias e mantidas **distintas**. Não houve comparação de bytecode de JARs instalados/candidatos.

### Impactos operacionais e testes pendentes

- [ ] Atualizar Core **junto** a Sophisticated Storage, Backpacks, bridges Create e demais consumers. Storage candidata **1.6.9.2199** declara **Core ≥1.5.12**, ao passo que o Core instalado permanece 1.5.1.
- [ ] Reproduzir e medir o comportamento de **cached wrappers** com stacks copiados, diferentes thread groups e resource/world restart; verificar retenção de memória e listeners stale.
- [ ] Testar crafting upgrade recipe transfer, restos/ingredientes, inventário quase cheio, slots incompatíveis, rollback e reabertura, comprovando conservação de itens em todas as operações.
- [ ] Validar Controller deposit/filter/linked groups/chunk unload, anti-dupe, multiusuário e integridade de dados de itens.
- [ ] Validar autorização de claims em ações/pumps, chunkload indireto, configs e boot de dedicated server.
- [ ] Fazer backup de mundo/registries antes de qualquer promoção, conferir metadata dos JARs e hashes binários das versões candidatas; nenhuma dessas verificações de runtime foi executada nesta revisão.

**Conclusão documental:** todas as publicações posteriores à build física **1.5.1.2341** já estavam enumeradas; a lacuna de autoria das correções **1.5.15/1.5.16** foi resolvida com **transições de `mod_version` no próprio diff oficial**, e as mudanças não publicadas 1.5.8/1.5.9 foram reconciliadas sem criar artefatos. **O histórico de releases da linha alvo está suficientemente discriminado para retirar o item #12 da fila de *pesquisa de changelogs***. **Não representa autorização para instalar Core novo, declarar compatibilidade/QA concluída, ou alterar o número instalado.**

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?page=1&version=1.21.1 ; https://github.com/P3pp3rF1y/SophisticatedCore/commits/1.21.x ; commits pinados na tabela e nas seções anteriores.

## Auditoria incremental completa do source Sophisticated Core 1.5.18 → 1.5.38 (17/11/2026)

**Baseline físico preservado:** posição #518, `sophisticatedcore-1.21.1-1.5.1.2341.jar`, mod id `sophisticatedcore`, versão runtime **1.5.1**, SHA-1 `a256b4d3c1218754a3172253e6bda644551be6a5`. Projeto oficial CurseForge **618298**, autor P3pp3rF1y; categoria **API and Library**, pasta correta.

**Escopo temporal:** a auditoria anterior do dossier já fecha as **12 publicações** desde **1.5.2** até **1.5.17.2426**, inclusive diffs de version bumps dos commits source. Esta seção cobre **todas as 21 etapas de versionamento** da branch oficial `1.21.x` após 1.5.17, até **1.5.38**. A última release **publicada** para Minecraft **1.21.1 / NeoForge** é **1.5.38.2484, 16/11/2026**, [CurseForge file 9651537](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9651537); **não instalada**.

**Proveniência objetiva:** para cada etapa abaixo, o commit pertence à [branch oficial `P3pp3rF1y/SophisticatedCore:1.21.x`](https://github.com/P3pp3rF1y/SophisticatedCore/commits/1.21.x); o arquivo `gradle.properties` foi **consultado no hash daquele commit** e declarou `mod_version` igual ao número na primeira coluna. O próprio commit descreve o delta. A coluna distribuição evita tratar **versões internas de source** como **JARs NeoForge 1.21.1 publicados**: algumas mudanças foram incorporadas em uma publicação posterior, sem artefato individual.

| Etapa de source | Data do commit | Delta oficial e relevância para consumidores Sophisticated | Evidência | Distribuição 1.21.1 NeoForge |
|---|---|---|---|---|
| **1.5.18** | 25/10/2026 | Evita transferências redundantes de fluidos entre endpoints linked do mesmo grupo | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/732e1226bc80) | Publicada 1.5.18.2431 |
| **1.5.19** | 27/10/2026 | Evita invalidação desnecessária do estado de render após alterar configurações de backpacks linked | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/745fd17c6ebd) | Publicada 1.5.19.2434 |
| **1.5.20** | 28/10/2026 | Corrige void de overflow de storage bloqueado por slots vazios reservados | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/22eb8cb35e67) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.21** | 29/10/2026 | Corrige requisições forjadas que contornavam restrições de acesso a inventário; relevante para autorização/multiplayer | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/cf8aa31f6e71) | Publicada 1.5.21.2439 |
| **1.5.22** | 30/10/2026 | Corrige Magnet Upgrade deixando entidades de item vazias até o próximo tick | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/7327a1bc8af9) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.23** | 31/10/2026 | Corrige transferências de receitas Crafting Table para backpack/storage no EMI | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/94fd15fdf42f) | Publicada 1.5.23.2446 |
| **1.5.24** | 31/10/2026 | Adiciona evento de coleta pelo jogador para itens capturados via Magnet Upgrade; relevante a pickup/event attribution | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/eab5aada0a86) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.25** | 01/11/2026 | Corrige atualizações de inventário que expunham conteúdo inconsistente a storage conectado | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/3fb877a131c1) | Publicada 1.5.25.2451 |
| **1.5.26** | 02/11/2026 | Corrige Chipped backpack upgrades após troca de dimensão | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/6d18a793d3bf) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.27** | 03/11/2026 | Corrige ConcurrentModificationException intermitente em Compacting Upgrades durante mutações de inventário | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/2934ed45360c) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.28** | 04/11/2026 | Preserva configurações de upgrades na migração de mundos desde 1.20.1 | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/81839a8a5a28) | Publicada 1.5.28.2458 |
| **1.5.29** | 04/11/2026 | Corrige desconexões em transferência JEI ao faltar JEI no servidor; sinaliza dependência client/server | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/4d4fb894f19d) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.30** | 05/11/2026 | Corrige Cooking Upgrade ao processar receitas que dependem do item de entrada | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/8f4ae7f45dcc) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.31** | 05/11/2026 | Corrige vários Compression Upgrades consumindo indevidamente slots adicionais de inventário | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/94e7e6b60709) | Publicada 1.5.31.2460 |
| **1.5.32** | 07/11/2026 | Corrige Jukebox Upgrade de backpack continuar tocando após morte do jogador | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/d260efde7e97) | Publicada 1.5.32.2464 |
| **1.5.33** | 10/11/2026 | Corrige sorting que ignorava/mudava configurações de memory slots cobertos por upgrades | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/bea5c6235a79) | Publicada 1.5.33.2470 |
| **1.5.34** | 11/11/2026 | Corrige controller extraction perdendo itens quando atravessa limites de chunks carregados | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/e1b9be9890a0) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.35** | 12/11/2026 | Adiciona shared fluid storage: armazenamento de fluidos linked entre endpoints | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/b3cd0c429dd0) | Publicada 1.5.35.2473 |
| **1.5.36** | 12/11/2026 | Corrige Ender Linkers para vincular só um storage item/tank de um stack | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/c30230aa54d0) | Etapa source; sem JAR NeoForge separado identificado |
| **1.5.37** | 13/11/2026 | Corrige atualizações redundantes de battery sem transferência de energia | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/3c94fcb7ec2e) | Publicada 1.5.37.2482 |
| **1.5.38** | 15/11/2026 | Permite mover verticalmente botões de transferência nas telas de storage | [Commit do autor](https://github.com/P3pp3rF1y/SophisticatedCore/commit/136991bd3cf4) | Publicada 1.5.38.2484 em 16/11 |

**Cadeia de releases individualmente identificadas após 1.5.17 no catálogo oficial:** **1.5.18.2431 → 1.5.19.2434 → 1.5.21.2439 → 1.5.23.2446 → 1.5.25.2451 → 1.5.28.2458 → 1.5.31.2460 → 1.5.32.2464 → 1.5.33.2470 → 1.5.35.2473 → 1.5.37.2482 → 1.5.38.2484**. As versões de source entre elas (1.5.20, .22, .24, .26–.27, .29–.30, .34 e .36) foram revisadas para identificar o efeito acumulado **sem inventar um JAR para cada número**. Fontes da distribuição: [catálogo CurseForge do alvo MC 1.21.1](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/all?version=1.21.1) e [último arquivo exato](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9651537).

**Prioridades práticas para o modpack:** (1) **autorização/segurança:** 1.5.21 evita requisições de inventário indevidas em servidor; (2) **integridade/economia:** slots reservados, overflow, sort, recipes, compacting e connected storage exigem testes de conservation/no-dupe; (3) **eventos e listeners:** nova emissão de pickup em Magnet Upgrade pode alterar contagens de quests, efeitos e integração com RPG Skill Tree; (4) **armazenamento distribuído:** shared fluid storage e Ender Linkers com tank/item stacks têm comportamento novo, refresh e limites de chunk; (5) **render/network/GUI:** migração, rede JEI não instalada no servidor, left/right storage screens, client packet validation, jukebox após morte, cache de wrappers, dimension changes; (6) **energia:** correção de battery no data sync. Não atribuir automaticamente as APIs ou comportamento a consumers que ainda executam a versão física 1.5.1.

**Gate de promoção física obrigatório:** Sophisticated Backpacks **3.26.3**, Sophisticated Storage **1.5.91**, addons Create, Thirst Was Reclaimed e JEI físico devem ser testados em cópia do pack e mundo. Inspecionar `neoforge.mods.toml` / dependências de cada JAR candidato, version skew e save migration, multiplayer, controllers/claims, inventário remanescente e slots reservados, deadlocks/CME, fluid transactions, magnet/quests, Ender Links, recipes com JEI/EMI, client e dedicated server. **Nenhum teste ou upgrade foi realizado.**

**Resultado documental:** a sequência de **12 publicações após 1.5.17** foi conciliada, e **todas as etapas de source 1.5.18–1.5.38** foram examinadas individualmente com versão do `gradle.properties` e commit do autor. **O JAR e o nome de dossier `✅-sophisticated-core v1.5.1.md` continuam na instalação 1.5.1**, com atualização física pendente e não presumida.

## Auditoria incremental — Sophisticated Core 1.5.39.2489 (22/11/2026; upstream)

A baseline #518 permanece `sophisticatedcore-1.21.1-1.5.1.2341.jar`, runtime `1.5.1`. As etapas de source/distribuição **1.5.2–1.5.38** já estão auditadas acima.

A nova [release **1.5.39.2489** para NeoForge Minecraft 1.21.1, file ID 9692552](https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9692552), **18/11/2026**, traz uma correção específica: **evita crash de mundo quando os pesos configurados de todos os tiers de backpacks somam zero**. O [commit upstream da branch 1.21.x](https://github.com/P3pp3rF1y/SophisticatedCore/commit/72d9f83f1b62401609c5842ff595b4511b2bf3dc) descreve o mesmo erro. Não inferir novas funções de armazenamento de uma correção de pesos. A série de Minecraft 26.x não é alvo válido do pack 1.21.1.

**QA:** validar patch no binário, pesos zero/válidos, worldgen e loot, Sophisticated Backpacks/Storage, outros consumers, migração de configs, instância dedicada e multiplayer. Nenhum JAR foi instalado/testado. Nome v1.5.1 e pasta `API and Library` inalterados.


## Sincronização documental de 22/11/2026 — Sophisticated Core 1.5.42

**Estado atual declarado:** `1.5.1` → `1.5.42`; arquivo oficial `sophisticatedcore-1.21.1-1.5.42.2496.jar` (NeoForge 1.21.1), https://www.curseforge.com/minecraft/mc-mods/sophisticated-core/files/9758568. Posição original #518. Nenhum novo JAR, hash ou metadata do PC foi consultado.

**Versões auditadas / lacunas:** Source/release chain 1.5.2–1.5.38 está documentada nas auditorias anteriores; 1.5.39.2489 corrige crash de worldgen quando pesos de tiers de backpacks somam zero. A 1.5.42.2496 (22/11) corrige linked storages perdidos por controllers após chunk unload, layout de colunas ocultas e crash de Stonecutter Upgrade ao mudar input. Não foram individualizados os deltas próprios de eventuais etapas intermediárias 1.5.40 e 1.5.41: lacuna de auditoria granular expressa, sem falsificar release ou funcionalidade.

**Dependências aguardando sincronização e testes:** Biblioteca de Sophisticated Backpacks (3.26.22 declarado), Sophisticated Storage (1.6.20 declarado), integrações e demais consumidores; ranges mínimos exatos dependem de metadata dos JARs e não podem ser inventados. Divergências em outros dossiers ainda não atualizados são pendências documentais, não bloqueio automático nem prova de compatibilidade.

**Riscos e limites:** Shared linked inventory/fluid storage, concessões/segurança de acesso, memory slots, anti-dupe, stonecutter, compat Backpacks/Storage e multiplayer. Versão base documental 1.5.42, sufixo JAR .2496; metadata novo não inspecionado nem QA executado.

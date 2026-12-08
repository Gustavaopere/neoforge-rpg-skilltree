# Easy NPC: Core — 7.22.2

## Propriedades vigentes — 07/12/2026

- **Mod:** Easy NPC: Core
- **Arquivo JAR instalado (declarado):** `easy_npc-neoforge-1.21.1-7.22.2.jar`
- **Versão instalada declarada:** `7.22.2` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #239.
- **Categoria CurseForge / pasta:** Adventure and RPG + API and Library.
- **Atualização/Status:** 7.20.0 → 7.22.2.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção de JAR local.
- **Estado da pesquisa:** versões e deltas verificáveis registrados; lacunas explicitadas; sem homologação runtime.
- **Dependências / Compatibilidade/Riscos:** contrato incremental abaixo; divergências documentais interlotes não impedem a atualização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?page=1&pageSize=20&version=1.21.1).
- **Procedência:** declaração do usuário e fontes oficiais; metadata/hash novo não relido.

## Auditoria incremental e contrato vigente

Catálogo CF indexado confirma basename NeoForge 1.21.1; cópia aberta retorna cache 7.21.0, [modpack publicado no CF](https://www.curseforge.com/minecraft/modpacks/minefield-mods/files/10112953) corrobora JAR Core 7.22.2. [Changelog compartilhado oficial da família 1.21.1](https://modrinth.com/mod/easy-npc-core/version/sjXFjTMw) também publicado para Fabric; artefato Fabric não é prova do JAR NeoForge. 7.21.0 (22/11): preserva dados de itens em trades/migração 1.20.1, corrige interação mão vazia sem Config UI, crash/validação de skins remotas, integração de armas, comando custom skin/SET_SKIN, transmissão de skins, OPEN_INVENTORY_SCREEN, seleção automática de ataque e sanitização de arquivos. 7.22.2 (05/12): valida voo, targeting por team/tag/UUID, facções, profissão após reload, limite de execução por jogador, condições de diálogo/visibilidade, objetivos, nametag por distância/oclusão. Corrige crash de pasta de skins ausente, persistência de ações Reset Pose/Restart Animation, pose/escala/visibilidade; `/easy_npc teleport` para owner/GM, objetivo clear_target, efeitos registrados nos impactos de projéteis; melhora performance de NPC sem skin e refatora UI. Publicações 7.22.0/.1 independentes não demonstradas. Bundle #240 já 7.22.2; Config UI #241 7.20.0 aguarda item 39. Alinhar protocolo cliente/servidor; EME opcional conforme histórico, ranges novos não demonstrados. Backup, permissões, trades e QA pendentes.

## Histórico documental preservado

> O conteúdo abaixo antecede 07/12/2026; versões, JARs e status antigos são históricos. Prevalece o estado vigente acima.

## Registro anterior — Easy NPC: Core — 7.20.0 (instalação declarada 22/11/2026)

> **Estado vigente — 22/11/2026:** versão `7.20.0`, JAR oficial `easy_npc-neoforge-1.21.1-7.20.0.jar`; **atualização declarada pelo usuário**. [Arquivo CurseForge](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1). A modlist física antiga continua fonte da posição ordinal, não da versão atual declarada.

> **Conteúdo e dependências:** Cadeia 7.12.2–7.20.0 auditada: NPC skins/presets, comandos, projéteis personalizados e condições por jogador; 7.20.0 corrige crashes de skin ID e falhas ao carregar NPCs. Easy NPC Bundle/Config UI e Easy Model Entities aguardam sincronização nos lotes respectivos. Requisitos de outros módulos pendentes em lotes posteriores não impedem esta atualização documental.


> **Autoridade física atual — 24/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#239**: JAR `easy_npc-neoforge-1.21.1-7.12.1.jar`, mod id `easy_npc`, runtime metadata **vazia**, SHA-1 `ed56854e39545cefdde1fe6695d9f52a31393bdc`.

## Propriedades do registro

- **Mod:** Easy NPC
- **Arquivo JAR instalado (declaração do usuário):** `easy_npc-neoforge-1.21.1-7.20.0.jar`; [CurseForge](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1).
- **Versão instalada declarada:** `7.20.0` (anterior `7.12.1`), Minecraft 1.21.1 / NeoForge. A metadata do JAR anterior não apresentava versão (histórico); a versão atual vem de declaração e filename oficial.
- **Categoria:** RPG, QoL
- **Função:** Core server-authoritative do Easy NPC para criar, persistir e controlar NPCs customizados, diálogos, ações, trading, aparência/skins, comportamento e integrações do ecossistema.
- **Dependências:** NeoForge 1.21.1. Easy NPC Config UI 7.12.1 e Easy NPC Bundle 7.12.1 estão fisicamente presentes. O filename/publicação identifica Core 7.12.1, mas a coluna `mod version` da modlist física está vazia. Epic Fight 21.17.3.1 está presente e é uma integração suportada pela linha Easy NPC.
- **Estado no pack:** `7.20.0` declarada instalada pelo usuário; GitHub sincronizado, JAR local não foi inspecionado.
- **Estado da pesquisa:** releases até `7.20.0` auditadas documentalmente; nenhum teste runtime ou QA de dependências do conjunto executado.
- **Compatibilidade/Riscos:** NPC persistente é state crítico: riscos de duplicate restore, stale index/file state, backup stutter, owner-login restore, follow/look target após logout, action/trade double execution, custom model/pose interference e UI/client divergindo do servidor. A linha 7.11.0 contém correções explícitas para várias dessas superfícies.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all
- **Procedência:** posição e JAR anteriores do snapshot físico; versão `7.20.0` declarada pelo usuário e filename oficial [CurseForge](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1). Sem leitura direta do PC.
- **Observações vigentes:** `easy_npc-neoforge-1.21.1-7.20.0.jar` / `7.20.0` conforme declaração; antigas referências a `7.12.1` são snapshots históricos.
- **Atualização/Status:** 22/11/2026 — `7.12.1` → `7.20.0`; nome do dossier e JAR oficial sincronizados. Cadeia 7.12.2–7.20.0 auditada: NPC skins/presets, comandos, projéteis personalizados e condições por jogador; 7.20.0 corrige crashes de skin ID e falhas ao carregar NPCs. Easy NPC Bundle/Config UI e Easy Model Entities aguardam sincronização nos lotes respectivos.
- **Decisão:** Manter
- **Sobreposição:** Pode sobrepor funções narrativas/trading de outros sistemas de NPC/quest, mas Easy NPC é o provider direto dos NPCs criados nele. Epic Fight integra combate/animação; Config UI edita o state; nenhum deles deve duplicar ownership do NPC.
- **Data da última decisão:** 2026-09-06

# Dossiê operacional — padrão Alex's Mobs
> **Autoridade física:** `easy_npc-neoforge-1.21.1-7.12.1.jar` · mod id `easy_npc` · NeoForge 1.21.1 · SHA-1 `ed56854e39545cefdde1fe6695d9f52a31393bdc`. **A coluna ****`mod version`**** da modlist física está vazia.** O identificador `7.12.1` vem do filename/build e da publicação oficial correspondente.
## 1. Papel no modpack
Easy NPC Core é o provider central de NPCs customizados do projeto. Ele mantém a entidade/NPC, persistência, diálogos, ações, trading, aparência, comportamento e APIs correspondentes. O Config UI é a superfície de edição; o Bundle é distribuição/dependência.
## 2. Authority / ownership
- **Easy NPC Core:** identidade e state do NPC, persistência, comportamento, dialogs/actions/trades, presets e integrações próprias.
- **Servidor:** authority final sobre mutações, posição, inventário/trade, ações e save.
- **Config UI:** edição/apresentação/configuração; não deve manter cópia autoritativa independente.
- **Epic Fight:** combate/animação quando a integração correspondente atua.
- **Easy Model Entities:** model/render integration quando configurada; não assume ownership do NPC persistente.
NPCs criados no Easy NPC não devem ser recriados por scripts externos como uma segunda entidade paralela para representar o mesmo personagem.
## 3. Versionamento fail-closed
A modlist física confirma o JAR `easy_npc-neoforge-1.21.1-7.12.1.jar` e o mod id `easy_npc`, mas o campo de versão runtime continua vazio.
A publicação oficial identifica o artefato como **7.12.1** para NeoForge 1.21.1. Portanto a ficha preserva a distinção obrigatória:
- **JAR/build/publicação:** 7.12.1;
- **metadata runtime na modlist:** não declarada;
- **Minecraft:** 1.21.1;
- **loader:** NeoForge.
Nenhuma ausência de metadata foi preenchida por inferência.
## 4. Criação e edição de NPCs
O core suporta criação e edição de NPCs customizados com propriedades de aparência, comportamento e interação. O fluxo normal usa comandos e/ou Config UI/config wand quando o módulo visual está instalado.
Toda alteração persistente precisa terminar em um único state server-side; fechar/reabrir a tela não pode duplicar NPCs ou reexecutar ações.
A 7.12.0 adicionou/ajustou superfícies importantes:
- botões **Set Home Here** e **Reset Home**;
- export de preset preservando **NPC ID e posição**, para que o import possa restaurar o mesmo NPC;
- opção **Block Vehicles** para impedir NPCs em boats, minecarts e chairs modded;
- profession selection em todas as skin configurations e uma skin built-in adicional por tipo;
- client settings para ocultar nametag atrás de paredes e `highlightEnabled` para outlines do wand;
- API access a movement, actions e presets e condição `Exists`.
## 5. Diálogos e interações
O projeto suporta diálogos e interações configuráveis. Diálogo é uma camada de apresentação/flow; qualquer action disparada pelo diálogo precisa ser validada no servidor e ser idempotente quando o usuário clica duas vezes, reloga ou sofre latency.
Quests externas podem consumir o resultado, mas não devem presumir que mostrar uma linha de diálogo significa que uma action server-side foi concluída.
A 7.12.0 alterou o API dialog call para reportar **unknown dialog label** em vez de sucesso incondicional, reduzindo falso positivo de integração.
## 6. Actions
Easy NPC permite associar ações a interações/eventos do NPC. Como essas ações podem alterar gameplay, a regra é execução exatamente uma vez no servidor com validação de contexto/permissão.
Riscos típicos: ação disparada em client + server, action repetida ao reabrir diálogo ou state parcialmente salvo após unload.
## 7. Trading
Trading é um subsystem próprio relevante do core. Offers, conditions e settlement precisam permanecer server-authoritative; item/currency não pode ser consumido/entregue duas vezes em concorrência multiplayer.
Ao integrar economia/quests, consumir o resultado do trade em vez de implementar outra transação sobre a mesma GUI.
A 7.12.0 passou a tocar o som **Trade completed** para trades concluídos; isso é feedback de apresentação, não uma segunda authority de settlement.
## 8. Skins e aparência
A linha Easy NPC suporta skins por nome de jogador/URL e outras opções de aparência. Recurso visual remoto precisa ter fallback controlado; falha de textura não deve apagar o NPC nem alterar seu state gameplay.
Model/skin providers externos podem tocar a mesma render surface e precisam de precedence clara.
A 7.12.1 adiciona sorting, match count, reload, auto-close, NPC ID e tooltips nas superfícies de presets/skins.
## 9. Humanoid NPCs e custom models
A 7.11.0 já continha ajuste para humanoid NPCs ignorarem custom player models/animations/poses em rotas onde esses transforms causavam interferência. Isso continua herdado pela 7.12.1.
A 7.12.0 alterou a dependência opcional de Easy Model Entities para **EME 2.4.0+**. O pack atual possui `easy_model_entities-neoforge-1.21.1-2.4.0.jar`; o campo runtime desse mod também aparece vazio na modlist, mas o filename/build satisfaz exatamente o piso publicado. Não interpretar isso como garantia de compatibilidade visual completa sem teste.
## 10. Persistência, índice e identidade de NPCs
NPCs são conteúdo persistente do mundo. A linha 7.11.0 já registrava correções para stale NPC data, sincronização entre índice e arquivos, writes redundantes, warnings de unload e cenários de restore/duplicação.
A 7.12.0 preserva NPC ID/position em presets exportados e corrige owner list/objectives perdidos em imports/spawn eggs; também corrige automatic-backup restore que podia devolver NPC sem owner.
A 7.12.1 corrige **unstable preset IDs**, leaks de rate limit no spawn e o fluxo **Spawn New** que podia empilhar NPCs no mesmo ponto.
A integridade do índice/state é parte da authority do core. Não editar arquivos manualmente em produção sem backup e formato documentado.
## 11. Backup / restore
A 7.11.0 já continha correções de stutter e caminhos de restore que podiam ressuscitar/duplicar NPCs.
Na linha instalada:
- 7.12.0 faz import de preset atualizar o NPC original na posição armazenada; criar cópia passa a exigir **Import as new NPC** ou preset item;
- 7.12.1 sempre mostra **Restore**, inclusive para datapack presets, com tooltip explicando a indisponibilidade quando aplicável;
- quando restore não é permitido, 7.12.1 **recusa** a operação em vez de spawnar uma cópia;
- mensagens de import/export foram corrigidas para não omitir/wrongly report replacements.
Upgrade continua devendo ser validado em cópia do mundo antes de promover o save principal.
## 12. Follow/look target e logout
A 7.11.0 corrigiu server freeze quando NPC seguia/olhava player que desconectava. Esse comportamento continua herdado pela 7.12.1 e torna logout/reconnect durante follow/look um regression gate obrigatório.
Target references precisam ser invalidadas quando a entidade/player deixa o mundo.
## 13. Presets
Preset é template de configuração, não um NPC runtime até ser instanciado.
A 7.12.0/7.12.1 altera materialmente o fluxo:
- ID e posição são preservados em export;
- import padrão atualiza o NPC original em vez de gerar clone;
- spawn/import preservam owner list/objectives;
- `Restore` é visível com reason tooltip;
- preset browser deixa de recarregar a cada keystroke/leakar NPCs/limpar seleção;
- sorting, filter order e clipping em janelas pequenas foram corrigidos;
- `/easy_npc preset import data` sem posição deixa de ser interpretado incorretamente como default preset;
- `matching <pattern>` permite batch imports com limites, confirmação e posição clicável;
- sorting, match count, reload, auto-close, NPC ID e tooltips foram adicionados.
Aplicar preset a NPC existente deve ter semantics claras de merge/replace e nunca gerar segunda entidade por acidente.
## 14. Chat bubbles e sons
A linha 7.11.0 inclui correções de chat bubbles com Iris/shaders, formatting/macros/traduções e `minLightLevel`.
A 7.12.0 adiciona **Sound configuration** para dialogs, speech, swimming, eating e fall damage, com seleção pesquisável, volume e pitch. Esses elementos são apresentação/feedback; a mensagem/dialog/action state continua associado ao core.
Em servidor dedicado, renderer de chat bubble e GUI sonora não devem ser necessários para processar interação.
## 15. Epic Fight
O Easy NPC possui suporte integrado ao Epic Fight na linha moderna. O pack instala **Epic Fight 21.17.3.1** e addons relacionados.
A authority precisa ser dividida: Easy NPC mantém NPC/AI/action state; Epic Fight controla seu framework de combate/animação quando aplicado. Não executar dano/animation event em duplicidade nas duas camadas.
## 16. Cobblemon mixin — limite de presença
O JAR físico declara `easy_npc.cobblemon.mixins.json`, demonstrando uma superfície opcional de integração. **Cobblemon não foi confirmado na modlist física atual**, portanto essa compatibilidade não é tratada como ativa no pack.
Mixin opcional no JAR não prova provider instalado.
## 17. Config UI e Bundle
O pack contém fisicamente:
- `easy_npc_bundle-neoforge-1.21.1-7.12.1.jar` / runtime `7.12.1`;
- `easy_npc_config_ui-neoforge-1.21.1-7.12.1.jar` / runtime `7.12.1`.
Core/Bundle/Config UI estão, portanto, alinhados pela versão de build. O Bundle organiza dependências/distribuição; o Config UI fornece ferramentas gráficas/networking de configuração. Nenhum dos dois é um segundo provider de NPC state.
## 18. Client / Server
- NPC identity/state/position/actions/trades: server-authoritative;
- dialogs e screens: client-facing com commit validado no servidor;
- skins/models/chat bubbles/sounds: apresentação client-side;
- networking: deve carregar intenção/state de forma side-correct;
- dedicated server não pode depender de renderer/GUI para salvar ou tickar NPC.
## 19. Lifecycle
Validar:
- criação e remoção;
- save/restart;
- chunk unload/reload;
- player login/logout;
- owner login/restore;
- follow/look target disconnect;
- dimension change;
- death/respawn quando aplicável ao tipo;
- dialog/action/trade;
- preset apply/import/export/batch import;
- backup/restore;
- Config UI open/save/cancel;
- spawn rate limit;
- atualização de versão.
## 20. Multiplayer / idempotência
Dois jogadores podem interagir com o mesmo NPC. Actions e trades precisam liquidar exatamente uma vez. O NPC não pode existir duplicado por restore/login/import race. State visual deve convergir após reconnect sem criar clone server-side.
Wand outlines da linha 7.12.0 são restritos a holder/owner/admin; outros jogadores não devem ver outlines, e NPCs invisíveis devem permanecer ocultos para eles.
## 21. Riscos
1. duplicate NPC restore/import;
2. stale index/file state;
3. backup stutter em mundo grande;
4. owner-login restore mover/ressuscitar NPC indevidamente;
5. follow/look target stale causar freeze;
6. dialog action double execution;
7. trade double settlement;
8. custom model/pose transform duplicado;
9. chat bubble/shader regressions;
10. skin URL/resource failure;
11. Epic Fight dano/animação duplicados;
12. Config UI editar state stale;
13. optional integration classloading sem provider;
14. tratar `7.12.1` como metadata runtime quando a coluna física está vazia;
15. preset browser/spawn leaks ou unstable IDs regressarem;
16. restore/import gerar cópia quando deveria atualizar/recusar;
17. batch import exceder limites/position context.
## 22. Matriz de testes
1. \[ \] Dedicated server boot com Core + Config UI + Bundle 7.12.1.
2. \[ \] Criar NPC, salvar, reiniciar e confirmar identidade única.
3. \[ \] Chunk unload/reload repetido.
4. \[ \] Follow/look player → logout → reconnect.
5. \[ \] Remover NPC → backup/restore controlado sem ressurreição indevida.
6. \[ \] Export/import preserva ID/posição/owner conforme semântica da 7.12.x.
7. \[ \] Restore indisponível recusa sem spawnar cópia e mostra reason tooltip.
8. \[ \] Preset browser search/sort/filter não leaka NPCs nem limpa seleção indevidamente.
9. \[ \] Spawn New não empilha clones por rate-limit/ID instável.
10. \[ \] `matching <pattern>` respeita limites/confirmação/posição.
11. \[ \] Dois players abrindo diálogo simultaneamente.
12. \[ \] Action exactly-once sob double click/latency.
13. \[ \] Trading concorrente sem dupe/loss.
14. \[ \] Skin por player/URL com recurso válido e inválido.
15. \[ \] Humanoid NPC com CPM/EMF/ETF/EME presentes; EME 2.4.0 smoke-test.
16. \[ \] Epic Fight combat/animation smoke-test.
17. \[ \] Chat bubbles com shader do perfil atual.
18. \[ \] Config UI save/cancel/reopen.
19. \[ \] Backup periódico em mundo com muitos NPCs.
**Esta catalogação não afirma que esses testes foram executados.**
## 23. Evidências
- modlist física atual de 21/09/2026: Core 7.12.1 por filename/build, mod id, **campo de versão runtime vazio**, SHA-1; Config UI/Bundle 7.12.1; Easy Model Entities 2.4.0 por filename/build; Epic Fight presente;
- publicação oficial Easy NPC Core: escopo de NPC/dialog/trading/actions/skins/API e Release 7.12.1 para NeoForge 1.21.1;
- changelog 7.11.0: estabilidade, backup/restore, stale state, follow/look logout, humanoid models, presets e chat bubbles;
- changelog 7.12.0: ID/posição de preset, owner restore, import sem cópia, sound config, vehicle blocking, skin/client settings, API/conditions e piso EME 2.4.0+;
- changelog 7.12.1: restore/import/export/preset browser/spawn state, IDs/rate-limit, batch import e UX de presets/skins.
> **Boundary canônico:** Easy NPC Core é authority do **NPC persistente e de suas operações**. UI, renderers, model providers e combat frameworks são consumidores/adapters, não uma segunda fonte de verdade.

## 24. Atualizações upstream 7.12.2 → 7.14.0 — não instaladas
A versão física do pack continua em **7.12.1**. A sequência pública posterior para NeoForge 1.21.1 auditada nesta rodada é **7.12.2 → 7.13.0 → 7.14.0**.

### 7.12.2
- corrige o hitbox da **Fairy**, que era pequeno demais e fazia name tag/speech bubble ficarem dentro do corpo;
- corrige NPCs escalados mantendo hitbox e eye level antigos, o que afetava hits, cliques e look targeting;
- adiciona limites na leitura de **nomes, listas e NPC data em network packets**, evitando payloads superdimensionados sem bound;
- impede aplicação de posições, escalas, atributos, nomes e durações inválidos;
- faz Fairy ocupar o espaço do próprio modelo para colisão e interação;
- alinha Skeleton, Stray e Bogged à altura de hitbox vanilla;
- altera a **network protocol version**, exigindo cliente e servidor na mesma versão.

### 7.13.0
- corrige tags de cor/formatação aparecendo como texto literal em nomes de botões de diálogo;
- corrige preview do editor exibindo nomes minúsculos como translation key crua;
- corrige o item **Move EasyNPC** para owners fora do creative;
- corrige `/easy_npc owner set` reportando sucesso quando a troca de owner falhava;
- corrige crash na tela de URL/player skin quando ocorre erro de download da skin;
- corrige pesquisa do preset browser que podia ficar sem resultados depois de scroll;
- adiciona `@initiator`, `@npc` e `@score()` em nomes de botões de diálogo;
- altera novamente a **network protocol version**, exigindo cliente e servidor na mesma versão;
- adiciona testes automáticos de cliente com Client Runtime Interface Toolkit;
- inclui refatoração ampla do core e cleanup interno.

### 7.14.0
- corrige o issue #846, preservando **custom poses para jogadores que só passam a observar o NPC depois**;
- corrige **attribute e trading settings** ausentes para late viewers;
- alterações de **max uses, XP e trading type** passam a aparecer nas trading screens imediatamente, sem exigir reload;
- alterações via `/easy_npc sound set` passam a alcançar jogadores sem reload do NPC;
- adiciona GameTests cobrindo poses/settings após respawn e para jogadores novos.

Esses deltas endurecem a regra de state replication: um NPC já existente precisa apresentar o mesmo pose/attribute/trading/sound state para observadores antigos, novos e recém-respawnados. Isso é particularmente relevante para quests/NPCs persistentes do pack.

**Mudança operacional crítica:** tanto 7.12.2 quanto 7.13.0 alteram o protocolo de rede. O pack físico contém Core, Bundle e Config UI em 7.12.1; uma promoção para 7.14.0 deve atualizar o conjunto Easy NPC de forma coordenada, sem misturar versões.

Impactos adicionais relevantes para este pack: o ajuste de hitbox/eye level deve ser regressado junto de Epic Fight e modelos/escala customizados; os novos bounds de network data e validações de posição/escala/atributos endurecem a fronteira cliente-servidor e merecem teste em presets/imports existentes.

Gate de regressão: dedicated server + client alinhados em 7.14.0; Fairy e NPCs escalados com hitbox/eye level corretos; Skeleton/Stray/Bogged; packets com dados excessivos/inválidos; diálogo/macros; owner commands; preset search; skin error handling; import/restore; integração com Easy Model Entities; late viewers/respawn preservando pose, attributes, trading settings e sound state.

Fontes upstream: changelogs oficiais Easy NPC: Core; releases 1.21.1 7.12.2, 7.13.0 e 7.14.0 publicadas no CurseForge. Nenhum teste acima foi executado nesta atualização documental.

## Reauditoria de publicação e compatibilidade — 13/10/2026

**Projeto:** Easy NPC: Core. **Última publicação oficial NeoForge 1.21.1 identificada:** `7.15.0`; artefato de referência: `easy_npc-neoforge-1.21.1-7.15.0.jar`. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all.

Release NeoForge 1.21.1 de 12/10/2026; a modlist histórica identifica Core `easy_npc-neoforge-1.21.1-7.12.1.jar` (#239) mas **metadata runtime sem versão**. Preservar explicitamente essa divergência histórica; não preencher a metadata ausente por inferência. Upgrade 7.12.1→7.15.0 junto do Easy NPC bundle e Config UI, sem misturar artefato core/bundle e sem contagem duplicada JarJar. Validar entidades/NPC dialogs, actions/server permissions, saved NPC configs, scripts/reload, client GUI e world migration. As adições confirmadas pelo changelog oficial 7.15.0 estão discriminadas na reavaliação técnica abaixo; não atribuir API signatures sem inspecionar source.

**Autoridade física:** estado histórico do JAR documentado neste dossiê e `modlist(1).txt` permanece intacto; novo dump do pack, hashes, metadata e testes runtime não foram fornecidos. **Decisão:** candidato upstream (ou revalidação sem release nova), não uma atualização instalada. **Filename:** preservar prefixo ✅ e versão física histórica no nome até evidência da instalação.

## Complemento crítico — changelog Easy NPC 7.15.0 e bloqueio da linha 1.21.1

A release 7.15.0 do **Core** (e do bundle vinculado) declara fixes que alteram comportamento persistente, não só interface:

- Preset import via `/execute` ou command blocks fica silencioso; limites de NPC também se aplicam ao spawner default.
- Sons de resource packs podem ser escolhidos na configuração; NPCs deixam de nascer canhotos aleatoriamente.
- Botões de diálogo com mesmo label em diálogos distintos deixam de compartilhar indevidamente o lock.
- Corrige NPCs deletados/duplicados que voltavam, vazamentos de memória, problemas de proprietário/GUI e falta do mob patch Epic Fight para NPC Wither Skeleton.
- **Correção histórica:** `Set Home Here`, `Reset Home`, preservação de ID/posição e atualização do NPC original por importação são novidades da **7.12.0**, anteriores ao JAR físico 7.12.1; não devem ser atribuídas à 7.15.0.
- Muda política de backup: dados de mundos e NPCs mortos expiram em **30 dias** conforme `storage.cfg`; revisar política local de retenção/backup antes do upgrade.
- **Novo requisito declarado para 7.15.0:** mesma versão do mod em cliente/servidor **e Easy Model Entities 2.5.0+**. O catálogo oficial consultado mostra Easy Model Entities 2.5.0 **para Minecraft 26.1.2**, mas a última publicação NeoForge **1.21.1** confirmada é **2.4.0**. **BLOQUEADO** migrar a tríade Easy NPC 7.15.0 no Minecraft 1.21.1 até sair build da dependência no alvo ou existir confirmação oficial inequívoca de compatibilidade alternativa. Não usar o JAR 26.1.2 em 1.21.1.

**Fontes e segregação por loader:** [changelog oficial da série 7.15.0](https://www.curseforge.com/minecraft/mc-mods/easy-npc/files/9151672) (**esta página específica corresponde ao JAR Fabric 1.21.1; NÃO é o artefato NeoForge**); [bundle Easy NPC: releases filtradas por Minecraft 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc/files/all?version=1.21.1) (confirmar `easy_npc_bundle-neoforge-1.21.1-7.15.0.jar`); [Core: releases filtradas por Minecraft 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1) (confirmar `easy_npc-neoforge-1.21.1-7.15.0.jar`); [Easy Model Entities: arquivos por loader/MC](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/all) (última build NeoForge 1.21.1 identificada: 2.4.0). **Matriz obrigatória:** backup de NPCs, teste de import preservando UUID/owner/home, prevenção de respawn duplicado, scripts/commands, Resource-pack sounds, lock local de diálogo, retenção de backup, Epic Fight NPC poses, client+dedicated server na mesma versão.

## Reavaliação de conteúdo 7.15.0 — fontes primárias e gates — 13/10/2026

### O que realmente foi ADICIONADO em 7.15.0 (não instalado)

- **Novas ações/objetivos:** `Jump`, `Assist Owner` e `Follow Nearest Player`. O changelog confirma a introdução, mas não fixa cooldown, distância, seleção de alvos ou precedence com objetivos anteriores; esses parâmetros devem ser derivados do JAR/config antes de criar contratos de datapack ou quests.
- **Inventário de NPC:** introduz item pickup e drops na morte. Este é um novo domínio de persistência/loot, sujeito a armazenamento duplicado, perda de itens e concorrência com looting, fake players, hoppers, claims ou mods que alterem death drops. Não afirmar regras de pickup/stack, permissões ou drop chances sem código/metadata.
- **Interação/apresentação:** `Sit on Shoulder`, boss bar, modo de animação `Hold` e preset **Bank Teller**. O `Sit on Shoulder` do NPC não deve ser automaticamente confundido com a capacidade de shoulder sitting da versão EME 2.5.0 em Minecraft 26.1.2; atribuir cada comportamento ao respectivo provider depois de verificar integração.
- **Operação/extensibilidade:** `/easy_npc debug core loglevel` e novos métodos de API para addons. As assinaturas e efeitos dos métodos novos não foram inspecionados, portanto **ABI e addon builds ficam em gate de compatibilidade**.

### Fixes 7.15.0 e mudanças desde o baseline 7.12.1

- Importação silenciosa de presets via `/execute` ou command blocks; limite de NPC aplicado também ao spawner padrão; áudios de resource packs selecionáveis.
- Locks de botões de diálogo agora isolados por diálogo, mesmo se labels coincidirem; corrige também NPCs deletados/duplicados reaparecendo, memory leaks e problemas de owner/UI.
- Correção de NPCs nascendo canhotos aleatoriamente e patch Epic Fight ausente para Wither Skeleton NPC.
- **7.14.0 anterior:** late-viewers recebem pose, atributos, trading settings e som atualizados, sem exigir reload; **7.13.0 anterior:** macros `@initiator`, `@npc`, `@score()` e nova versão do protocolo de rede.
- **Correção de atribuição histórica:** `Set Home Here`, `Reset Home`, export de ID/posição e import de presets atualizando o NPC existente são da **7.12.0**, portanto **já antecedem o JAR histórico 7.12.1**. Não computar como novidades 7.15.0.

### Dependência e decisão de promoção

**Changelog 7.15.0** declara alinhamento exato da versão Easy NPC no cliente/servidor e **Easy Model Entities 2.5.0+**. Até esta reauditoria, o artefato EME publicado para **NeoForge Minecraft 1.21.1** permanece **2.4.0**, ao passo que EME 2.5.0 NeoForge encontrada pertence a **Minecraft 26.1.2**. O histórico 7.12.0 citava EME 2.4.0+, mas isso **não** autoriza ignorar o novo requisito. A declaração na release é suficiente para suspender a promoção por risco, embora a natureza hard/optional exata de EME 7.15.0 dependa de examinar o `neoforge.mods.toml` e o comportamento de fallback do JAR alvo. **Decisão: BLOQUEADO em configuração atual até validação oficial/runtime; não substituir 2.4.0 por build 26.x.**

### Gate de aceitação em cópia de teste

1. Core + Bundle + Config UI sincronizados em versão e client/server handshake (network protocol 7.13+).
2. Criar NPC com inventário, coletar itens no chão, matar e inspecionar drops; repetir em unload/reload, morte/revivificação, dois clientes, player claim, respawn e rollback, verificando ausência de dupe/loss.
3. Testar Jump, Assist Owner e Follow Nearest Player com hostiles, alvos inválidos, vários players, pathfinding, shutdown/relog e prioridade de outros objetivos.
4. `Sit on Shoulder` e `Hold` contra EME, GeckoLib/EMF/ETF/Epic Fight; observar âncoras, escala, colisão e transforms, sem assumir alteração de hitbox.
5. Boss bar criar/remover/reconectar com rastreio correto e sem vazamento após unload/death; testar Bank Teller/trading/loot junto a Economy e MineColonies se aplicável.
6. Diálogos com labels duplicadas; import via command blocks e `/execute`; default spawner sob limite de NPCs; presets antigos, owners e posicionamento.
7. Testar sound resources/F3+T, Wither Skeleton Epic Fight mob patch, logs e permissão de `/easy_npc debug core loglevel`.
8. Verificar arquivo `storage.cfg` e políticas de expiração de backup de 30 dias **antes** de atualizar; backup externo independente do mod obrigatório.
9. Confirmar EME target 1.21.1, requisito exato no manifesto do Core 7.15.0 e smoke de dedicated server; não registrar nenhum teste como executado nesta documentação.

**Autoridades:** [changelog oficial Easy NPC, branch Minecraft 1.21.1](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/CHANGELOG.md) (seções 7.15.0, 7.14.0, 7.13.0 e 7.12.0); [Easy NPC Core — arquivos NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1); [Easy Model Entities — arquivos oficiais](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/all); [EME 2.5.0 NeoForge para Minecraft 26.1.2 — não compatível como JAR de 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/9152252).

**Estado físico:** `modlist(1).txt` continua sendo a última autoridade disponível. Sem novo dump/JAR/SHA, nenhuma destas funções de 7.15.0 pode ser declarada instalada ou testada. Não renomear o dossiê versionado `✅-` até confirmar nova instalação.

## Auditoria declarativa NeoForge 7.15.0 — 13/10/2026

### Dependência EME: tipo e faixa publicados no source

O `core/NeoForge/src/main/resources/META-INF/neoforge.mods.toml` declara `[[dependencies.easy_npc]] modId = "easy_model_entities"`, **`type = "optional"`**, **`versionRange = "[2.5.0,3.0.0)"`**, `ordering = "AFTER"`, `side = "BOTH"`. Logo, **EME não é estritamente obrigatória quando ausente**, mas **se estiver instalada deve cumprir a faixa de compatibilidade**: a própria documentação NeoForge 1.21.1 explicita que `optional` não exige presença e ainda valida a versão de dependência presente.

O último snapshot físico contém **`easy_model_entities-neoforge-1.21.1-2.4.0.jar`**. **2.4.0 fica fora de `[2.5.0,3.0.0)`**. Portanto, Easy NPC Core **7.15.0 + EME física 2.4.0 é combinação não aprovada pelo contrato declarativo**; não assumir que a label opcional permita ignorar incompatibilidade. O campo de versão runtime da EME aparece vazio no dump histórico, agravando a necessidade de verificar o valor que o loader efetivamente atribui ao JAR.

### Caminhos tecnicamente distintos

1. **Manter o pack atual** (Core/Bundle/UI 7.12.1 + EME 2.4.0) até uma build EME 2.5.0+ para **NeoForge Minecraft 1.21.1** ser publicada/verificada.
2. **Avaliar ausência de EME somente em cópia descartável**, pois o manifesto declara a dependência como opcional. **Não recomendar removê-la do pack real**: há conteúdo, model entities e mundos potencialmente dependentes, e remover o provider pode provocar perdas, degradação visual ou dados órfãos. Um teste de boot isolado não certifica ausência de perda funcional.
3. **Alternativa upstream explícita:** uma release do Core para 1.21.1 com faixa compatível ou confirmação oficial sobre fallback. Não fabricar versão, editar manifestos do JAR ou aplicar mod de outro Minecraft como workaround.

**Estado:** `BLOQUEADO — incompatibilidade de faixa de versão com EME presente`. As descrições anteriores que tratavam a natureza `optional` do manifesto como **não verificada** foram superadas por esta leitura do source; isso **não** comprova o conteúdo binário nem substitui smoke client/dedicated-server.

**Código-fonte lido (branch oficial `1.21.1`, 13/10/2026):** [manifesto NeoForge Core](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/core/NeoForge/src/main/resources/META-INF/neoforge.mods.toml), [manifesto NeoForge Config UI](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/config-ui/NeoForge/src/main/resources/META-INF/neoforge.mods.toml), [manifesto NeoForge Bundle](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/bundle/NeoForge/src/main/resources/META-INF/neoforge.mods.toml), [build.gradle do Bundle NeoForge](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/bundle/NeoForge/build.gradle), [gradle.properties do Core](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/core/gradle.properties), [documentação oficial NeoForge 1.21.1 — dependências opcionais](https://docs.neoforged.net/docs/1.21.1/gettingstarted/modfiles/), [CurseForge EME 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/all?version=1.21.1), [Modrinth EME 2.4.0 NeoForge 1.21.1](https://modrinth.com/mod/easy-model-entities/version/KIk2E6sP). **Limite:** estes arquivos são source da branch 1.21.1; o manifesto do **binário publicado 7.15.0** ainda não foi extraído e comparado byte a byte, nem houve boot do perfil.


## Alternativa intermediária — Core 7.14.0 + EME 2.4.0 (13/10/2026)

**Source oficial pinado:** no commit [`2c7fb934c6626224220227e6db5150edd891cdd3`](https://github.com/MarkusBordihn/BOs-Easy-NPC/commit/2c7fb934c6626224220227e6db5150edd891cdd3), imediatamente anterior à release 7.15.0 da branch 1.21.1, [`core/gradle.properties`](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/2c7fb934c6626224220227e6db5150edd891cdd3/core/gradle.properties) define **`version=7.14.0`**, **`minecraft_version=1.21.1`**, **`easy_model_entities_version=2.4.0`** e a versão Modrinth NeoForge EME **`KIk2E6sP`**, que corresponde à publicação 2.4.0 para NeoForge 1.21.1. O [manifesto do Core 7.14.0](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/2c7fb934c6626224220227e6db5150edd891cdd3/core/NeoForge/src/main/resources/META-INF/neoforge.mods.toml) declara `easy_model_entities` como `type = "optional"` e `versionRange = "[2.4.0,3.0.0)"` (BOTH/AFTER). A [Config UI no mesmo commit](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/2c7fb934c6626224220227e6db5150edd891cdd3/config-ui/NeoForge/src/main/resources/META-INF/neoforge.mods.toml) declara a mesma faixa. Esse contrato é **compatível por versão declarativa** com o **filename/build EME 2.4.0 da última fotografia física**; não confirma a versão lida pelo loader no runtime ou compatibilidade integral.

**Conteúdo da 7.14.0:** conforme [CHANGELOG oficial 1.21.1](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/2c7fb934c6626224220227e6db5150edd891cdd3/CHANGELOG.md), corrige sincronização de custom poses, atributos, configurações de trading e mudanças de som para observadores que entram depois; introduz game tests para poses/configurações após respawn e para novos observadores. A 7.13.0 mudou o protocolo de rede, exigindo **mesma versão em cliente e servidor**. Assim, se a 7.14.0 for escolhida, promover **Core, Config UI e Bundle de forma coordenada** e conferir dependências do Bundle, sem assumir que o JAR tem ou não JarJar.

**Matriz de decisão:** (A) **7.15.0 + EME 2.4.0: BLOQUEADO** pela faixa `[2.5.0,3.0.0)`; (B) **7.14.0 + EME 2.4.0: CANDIDATO CONDICIONAL**, com compatibilidade de faixa apenas no source pinado; (C) **7.15.0 + EME 2.5.0 1.21.1: PENDENTE DE PUBLICAÇÃO/ARTEFATO**. O [source EME 1.21.1 já contém 2.5.0](https://github.com/MarkusBordihn/BOs-Easy-Model-Entities/blob/7305984c57845b97d0190bfc6d4b3e0363ca5aaf/gradle.properties), mas seu binário correspondente não foi localizado nas publicações oficiais consultadas.

**Gates para a opção B:** obter os três JARs NeoForge 1.21.1 7.14.0 de origem oficial; extrair manifests e inventário de `META-INF/jarjar/` e `META-INF/jars/`; verificar mod IDs únicos, versão runtime EME, dependências e SHA-256; fazer backup de mundo/NPCs; boot cliente + dedicated server; dois clientes na mesma versão; teste com NPCs existentes, preset import/restore, poses e trading para cliente tardio, som/sincronização, save/restart, Epic Fight e shader stack. **Nenhum desses testes foi executado nesta análise.** Não alterar JAR, modlist física ou filename versionado antes desses gates.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Easy NPC: Core
- **Último candidato 1.21.1 / NeoForge localizado:** **7.16.0 (Release, 17/10)**
- **Estado:** **CANDIDATO COORDENADO**
- **Gate de promoção:** Promover junto de Bundle + Config UI e EME compatível. A publicação EME 2.6.0/1.21.1 remove o bloqueio anterior de ausência de 2.5+, mas persistência, inventory/actions, networking, backups, models e Epic Fight ainda exigem QA.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all


## Revisão incremental por release — 22/10/2026 (7.12.1 instalada → 7.17.0 publicada)

**Evidência física inalterada:** Core `7.12.1` (JAR e posição certificados no snapshot `modlist(1).txt`). **Candidato publicado:** `easy_npc-neoforge-1.21.1-7.17.0.jar` (CurseForge, 21/10/2026). Esta seção é uma revisão de **todas as linhas intermediárias do changelog da família**, não uma instalação. O changelog é do **Core**; recursos não são atribuídos automaticamente ao Bundle ou à Config UI.

| Release na cadeia | Mudanças relevantes para o pack | Consequência / teste |
|---|---|---|
| `7.12.2` | Correções de hitbox/eye level para NPCs escalonados, Fairy e mobs esqueleto; limites e validação de campos de pacotes (nomes, listas, posição, escala, duração); mudança do protocolo de rede. | Validar collision/interactions após scale, payloads inválidos e paridade cliente-servidor. A presença no changelog **não prova** arquivo separado de cada módulo publicado nessa versão. |
| `7.13.0` | Novas macros de diálogo `@initiator`, `@npc`, `@score()`; correções de skin, permissões de mover/owner, busca de presets, botões; nova versão do protocolo. | Testar diálogos com macros e reconexão/mismatch em multiplayer. |
| `7.14.0` | Sincronização tardia de poses, atributos, trading e sons; GameTests após respawn/late viewer. | Entrar com segundo cliente após criação/edição do NPC; conferir trading sem reload. |
| `7.15.0` | Objetivos `Jump`, `Assist Owner`, `Follow Nearest Player`; inventário com pickup/death drops, `Sit on Shoulder`, boss bar, `Hold`, Bank Teller, APIs; conserta NPCs deletados/duplicados, memória e lock de diálogo; retenção de dados/backup configurável em 30 dias. | Exigir backup externo, teste de inventário sem dupe/loss, owner/IDs, AI, persistência, Epic Fight e model/render. EME opcional exigia `[2.5.0,3.0.0)` quando presente. |
| `7.16.0` | Corrige objetivos duplicados/reativados, melee ignorando Attack Speed, NPCs sobre ombro perdidos/invisíveis, chase sem limite; limita export de presets a 10/min em `security.cfg`. Introduz `/easy_npc revive`, `/easy_npc shoulder`, `objective … priority`, shoulder offset, cooldowns e API de revive; preserva prioridade de objetivos de addons e altera valor padrão de ataque do Iron Golem. | Testar prioridade/addons, revival sem duplicação, EME, ataques, shoulder, limites de export e persistência; manifesto **source 7.16** exige EME opcional `[2.6.0,3.0.0)`. |
| `7.17.0` | Corrige regravação desnecessária de arquivos em chunk unload; gravação de equipment/nome/inventário/diálogo/objetivos; export quebrado no shutdown; follow para alvo em outra dimensão; `root` em comandos de escala/rotação/posição, `name clear`, render da cabeça/ombreira. Introduz `/easy_npc attribute` e `/easy_npc debug stats file_storage`; reduz carga de `/easy_npc list` e o payload de sincronização de NPCs no ombro. **Light Level padrão muda de 7 para 0 inclusive em NPCs existentes com valor default**; valor 0 acompanha a luz ambiente. Primeiro save após upgrade regrava/faz backup dos NPCs carregados; saves externos passam a ser coletados na cadência horária e shutdown. | Comparar antes/depois de NPCs e texturas/iluminação, gravar/modificar objetos, parar servidor durante export, unload/restart, trocar dimensão, checar render/client disconnect e contabilizar escrita de arquivos. Para manter o visual antigo, configurar Light Level 7 explicitamente. |

**Distinção de evidência:** publicação `7.17.0` e changelog da série em CurseForge estão confirmados. A branch upstream `1.21.1` consultada ainda expõe `version=7.16.0`; **não inferir que o source HEAD inspecionado corresponde ao JAR 7.17.0**. O manifesto NeoForge `7.17.0`, SHA, dependências JarJar efetivas e testes runtime não foram inspecionados. Para a promoção, comparar os **três módulos Core + Bundle + Config UI 7.17.0**, EME `2.6.0` disponível para NeoForge 1.21.1, NeoForge/Java, client/server e os limites de `storage.cfg`, `security.cfg`, backups/mundo; `7.17.0` permanece **CANDIDATO, NÃO INSTALADO / NÃO APROVADO**. Os bloqueios históricos de EME 2.4.0 para a linha 7.15 não autorizam automaticamente a 7.17: eles foram superados **apenas quanto à existência de candidato EME 2.6.0**, sem validação do conjunto.

**Fontes:** [CurseForge Core — arquivos 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1); [changelog distribuído com Core 7.17.0, arquivo 9282416 — Fabric, usado *somente* para notas comuns, não como JAR NeoForge](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/9282416/additional-files); [CHANGELOG oficial da branch 1.21.1](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/CHANGELOG.md); [manifesto source 7.16.0](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/core/NeoForge/src/main/resources/META-INF/neoforge.mods.toml); [CurseForge EME 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/all?version=1.21.1).
## Fechamento incremental 7.17.1–7.19.0 — 17/11/2026 (somente documentação)

**Autoridade física preservada.** O último inventário top-level documentado continua sendo `easy_npc-neoforge-1.21.1-7.12.1.jar` (#239, SHA-1 `ed56854e39545cefdde1fe6695d9f52a31393bdc`); a coluna de versão runtime no snapshot está **vazia**. O nome `✅-easy-npc v7.12.1.md` identifica a instalação histórica, não uma promoção para `7.19.0`. Não houve novo dump físico, inspeção do novo JAR ou execução de testes.

A cadeia intermediária **7.12.2 → 7.13.0 → 7.14.0 → 7.15.0 → 7.16.0 → 7.17.0** já foi registrada individualmente na revisão de 22/10 acima. Esta revisão acrescenta as publicações **7.17.1 (24/10), 7.18.0 (02/11) e 7.19.0 (14/11)**, todas representadas na listagem oficial para **NeoForge / Minecraft 1.21.1**. Os resumos do changelog são da família Easy NPC Core; não significam implementação própria do Bundle ou Config UI.

| Release | Delta verificado no changelog oficial | Relevância para a documentação |
|---|---|---|
| **7.17.1 — 24/10/2026** | Refatora o empacotamento para remover testes distribuídos no artefato, reduzindo seu tamanho (o autor informa até 20%). | **Irrelevante para mecânicas/contratos de gameplay**; útil apenas à comparação de tamanhos e composição binária. Não atribuir novos recursos. |
| **7.18.0 — 02/11/2026** | Introduz condições de visibilidade **por jogador** (inclusive scoreboard), projéteis customizados com dano/trail/impact, objetivo **Projectile Attack** sem arma, novos tipos/múltiplos disparos/knockback/efeitos, comandos `projectile`, `boss_bar` e `objective … set attack type`, além de som **Ranged Attack** e limites de explosão em `npc_base.cfg`. Corrige NPCs perdidos ao carregar com **LetMeDespawn**, ataque ranged de NPCs com melee/ranged, rotação entre objetivos, boss bar após troca de dimensão, condição Scoreboard alterando score ausente, e interface de skin. Itens de preset agora são consumidos no survival; objetivos stroll/home/look pausam durante combate e por 3 s depois. | **Relevância alta**: novas superfícies de combate, visibilidade condicional, persistência, inventário, servidores e potencial integração com Epic Fight/quests. Testar autorização, projéteis/limites de explosão, scoreboard sem side effects, save/load, drops, cooldowns e desserialização de presets antigos. |
| **7.19.0 — 14/11/2026** | Corrige camadas de skin escondidas afetando outros NPCs do mesmo tipo, poses customizadas sobrescritas em zombie-like/enderman, cabeças/corpos ocultos reaparecendo em animações/profissões, zombified piglins queimando de dia, e pequenos defeitos de tela/nomes/ordem de poses. | **Relevante para aparência, identidade visual, animações e sobrevivência de NPCs**; demais correções de layout/localização não exigem ampliação de mecânica. Regressar skins entre NPCs, presets com partes ocultas e renderização junto a Epic Fight/EME. |

**Dependências, compatibilidade e decisão:** a família **Core / Config UI / Bundle 7.19.0** aparece publicada para NeoForge 1.21.1, mas o pack permanece no trio **7.12.1** mais **Easy Model Entities 2.4.0** do snapshot. A partir da linha 7.16 o changelog informa EME opcional **2.6.0+**; por isso **não promover Core 7.19.0 sobre EME 2.4.0**. Existe publicação EME **2.5.0** para NeoForge 1.21.1 e documentação anterior registra candidato EME 2.6.0, porém a escolha e validação do conjunto não foram feitas neste dossier. É indispensável confirmar o manifesto **do binário** 7.19.0, módulos e dependências do Bundle, faixa EME, compatibilidade Epic Fight e versão de cliente/servidor antes de uma promoção. As builds de Minecraft 1.21.11/26.x não são substitutos para 1.21.1.

**Matriz de QA pendente (não executada):** backup restaurável do mundo e da pasta de NPCs; migração do trio Core/UI/Bundle sem versões misturadas; EME compatível e teste de modelos; criação/edição/salvamento e restart de NPCs; objetivos de combate e visibilidade por jogador; projéteis customizados com limites e proteção contra duplicação; scoreboard; NPCs em outro dimension; comandos novos e configuração `npc_base.cfg`; multiplayer com dois clientes; controle de revives/shoulder/inventory; visual de skin/pose/corpo oculto; regressões com Epic Fight e LetMeDespawn (se presente). Nenhum desses gates está aprovado.

**Fonte primária por versão:** [CurseForge — arquivos Core, filtro Minecraft 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1); [CurseForge — changelog cumulativo oficial 7.19.0 (página do Bundle *Fabric* 1.21.1, utilizada somente para notas comuns; não é prova de binário NeoForge)](https://www.curseforge.com/minecraft/mc-mods/easy-npc/files/9613278); [CurseForge — Core 7.17.0 NeoForge 1.21.1, com notas individuais até 7.17.0](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/9282411); [CurseForge — EME 2.5.0 NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-model-entities/files/9149416); [repositório oficial Easy NPC](https://github.com/MarkusBordihn/BOs-Easy-NPC).

**Conclusão da pesquisa documental:** todas as versões listadas no histórico entre a instalação 7.12.1 e a publicação 7.19.0 estão descritas no dossier, incluindo a 7.17.1 (sem mudança funcional). **Somente a atualização documental foi concluída.** Atualização de JARs, homologação do conjunto, backups/migração e runtime permanecem pendentes.

## Auditoria incremental upstream — Easy NPC: Core 7.20.0 (22/11/2026; não instalada)

**JAR do Core top-level:** #239 `easy_npc-neoforge-1.21.1-7.12.1.jar`. O número **7.12.1 vem do filename/publicação**; o metadata/runtime registrado no inventário é **sem versão**, divergência que não deve ser escondida. A cadeia **7.12.2–7.19.0** já foi auditada acima. O [CurseForge Core com filtro 1.21.1](https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1) publicou **`easy_npc-neoforge-1.21.1-7.20.0.jar`** em **18/11/2026**.

O [changelog do desenvolvedor, branch 1.21.1, seção 7.20.0](https://github.com/MarkusBordihn/BOs-Easy-NPC/blob/1.21.1/CHANGELOG.md) documenta:
- Correção de crash para skin ID ausente e de NPCs/spawners/presets que falhavam ao carregar quando outros mods deixavam IDs persistidos inválidos.
- Correção de perda de NPC sobre o ombro ao interromper a soltura.
- Proteção contra transformações vanilla indevidas de NPCs por raio, congelamento, afogamento ou ataques de zombies; evita bebês e passageiros involuntários, efeitos/equipamentos aleatórios e perda do gear configurado em presets.
- Itens recolhidos somente quando a habilidade/config permite; skeleton NPCs deixam de recorrer indevidamente a melee/ranged vanilla; correções em comportamentos específicos de enderman, slime, fox, chicken, cat, creeper e ghast.
- Otimização da seleção de NPCs-alvo por hostis em processamento server-side; **sem benchmark reproduzido na instância**.

**Impacto documental:** integridade de entidades/skins/presets, ownership de shoulder e equipamentos, combate e performance de alvos, principalmente em mundo persistente com mods interferentes. **Gate adicional:** o pack mantém Core/Bundle/Config UI `7.12.1` e EME `2.4.0`, enquanto a linha recente documentou EME 2.6.0+ como dependência/integração opcional. Não misturar módulos nem homologar sem manifestos, backup/restore, migração, serialização, cenas combate/scoreboard, cliente/servidor e comportamento de skins. **Nenhum JAR foi instalado, nenhuma alteração de runtime foi testada; nome e categoria do dossier preservados.**

## Sincronização documental — 22/11/2026

**Atualização declarada:** `7.12.1` → `7.20.0`; JAR `easy_npc-neoforge-1.21.1-7.20.0.jar`. Cadeia 7.12.2–7.20.0 auditada: NPC skins/presets, comandos, projéteis personalizados e condições por jogador; 7.20.0 corrige crashes de skin ID e falhas ao carregar NPCs. Easy NPC Bundle/Config UI e Easy Model Entities aguardam sincronização nos lotes respectivos.

**Fonte:** https://www.curseforge.com/minecraft/mc-mods/easy-npc-core/files/all?version=1.21.1. As expressões “não instalado” nas seções antigas retratam o snapshot anterior ao pedido atual; não implicam que o JAR novo tenha sido testado ou extraído do computador.

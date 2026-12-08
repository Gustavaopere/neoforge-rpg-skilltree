# Knight Lib — 2.1.1

## Propriedades vigentes — 07/12/2026

- **Mod:** Knight Lib
- **Arquivo JAR instalado (declarado):** `knightlib-neoforge-1.21.1-2.1.1.jar`
- **Versão instalada declarada:** `2.1.1` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #359.
- **Categoria CurseForge / pasta:** API and Library (categorias oficiais reconferidas).
- **Atualização/Status:** 2.0.5 → 2.1.1.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** Catálogo CF confirma ambas as publicações consecutivas; JAR e changelogs oficiais diretamente recuperados.
- **Dependências / Compatibilidade/Riscos:** Companions! consumidor histórico, mínimo histórico >=2.0.1; não inferir ABI nem novo mínimo. Validar demais consumers e cliente/dedicated server. Sem QA. Dependências aguardando sincronização documental não bloqueiam esta atualização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/10058217).
- **Procedência:** declaração do usuário e publicação; sem hash/metadata local novo.

## Auditoria incremental e contrato vigente

2.1.0 (22/11/2026; [CF 9760679](https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9760679)): eventos client-side de render de passageiros e swings personalizados de armas; blacklist/whitelist de essência passa a aceitar tags de entidades e entidades permitidas podem soltar essência mesmo não sendo monstros. Tela de config aprimorada com entradas de lista, correção de persistência ao reeditar valores e comentários de defaults. Corrige interrupção de animation controllers client por update tags/pacotes de block entity, matriz de projeção do estágio GAME_RENDERER_TAIL e bobbing indevido em câmeras de cutscene. 2.1.1 (05/12/2026): corrige dois crashes aleatórios de inicialização NeoForge ao registrar conteúdo concorrente de múltiplos mods e perfis de som persistente no cliente. Testar startup repetido com consumers, animações, tags de essência, configuração e shaders.

## Histórico documental preservado

> Os registros abaixo são históricos; versões e estados anteriores não substituem os campos vigentes. Sem homologação física da nova versão.

## Registro anterior — Knight Lib — 2.0.5 (versão instalada declarada em 22/11/2026)

> **Estado vigente — declaração do usuário de 22/11/2026:** `2.0.1` → **`2.0.5`**, NeoForge 1.21.1; JAR oficialmente publicado `knightlib-neoforge-1.21.1-2.0.5.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296)). Arquivo real local, SHA e metadata não relidos. Posição física histórica #359.

> **Auditoria:** Auditoria por publicação já registra 2.0.2 (particle keyframe locators em shaderpacks), 2.0.3 (UV mirrored east/west), 2.0.4 (automaton modular, Creative/Spectator targeting, plain states, DamageSource e forced exits) e 2.0.5 (Sodium não deve congelar texturas animadas no primeiro frame). Fonte: arquivos CurseForge NeoForge 1.21.1 e upstream Xylonity.

> **Dependências:** Companions! 1.3.4 é consumidor histórico e exige Knight Lib >=2.0.1, mas isso não certifica compatibilidade ABI da 2.0.5 com o consumer; demais integrações devem ser testadas.

> **Riscos:** Mudança da API de automaton na 2.0.4: testar Companions!, AI de consumidores, state transitions, render/shaders, networking, dedicated server e multiplayer. Sem QA real.

> **Contexto histórico:** registros abaixo com “instalado”, “atual” ou “não instalado” anteriores a 22/11/2026 descrevem o snapshot de setembro ou auditorias antigas. Os campos vigentes e esta declaração prevalecem. Não foram realizados testes de runtime, save ou multiplayer.

---


## Propriedades do registro

- **Mod:** Knight Lib
- **Arquivo JAR instalado (declarado):** `knightlib-neoforge-1.21.1-2.0.5.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296)), sem leitura do arquivo local.
- **Versão instalada declarada:** `2.0.5` (anterior `2.0.1`, NeoForge/Minecraft 1.21.1); metadata novo não lido.
- **Categoria:** Biblioteca
- **Decisão:** Sem decisão
- **Estado da pesquisa:** alvo/JAR e cadeia histórica conferidos conforme seção vigente; lacunas específicas indicadas sem certificação indevida.
- **Estado no pack:** `2.0.5` declarada instalada pelo usuário, como autoridade do inventário documental; JAR local e QA não verificados.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296
- **Função:** Biblioteca multiloader de utilidades compartilhadas para networking, configs, eventos, AI, bossbars, camera shake, shaders, spawns, loot, persistent sounds, entity data e registration; bridge concreta para Companions! no pack.
- **Dependências:** Companions! 1.3.4 é consumidor histórico e exige Knight Lib >=2.0.1, mas isso não certifica compatibilidade ABI da 2.0.5 com o consumer; demais integrações devem ser testadas.
- **Compatibilidade/Riscos:** Mudança da API de automaton na 2.0.4: testar Companions!, AI de consumidores, state transitions, render/shaders, networking, dedicated server e multiplayer. Sem QA real.
- **Sobreposição:** Não é substituível por biblioteca genérica sem adaptar consumers. Companions! 1.3.4 é dependente concreto e exige Knight Lib 2.0.1 como versão mínima. Similaridade funcional de networking/config/event APIs com outras libs não implica ABI compatível.
- **Observações:** Runtime físico permanece 2.0.1 e Companions! 1.3.4 exige ≥2.0.1. Releases posteriores 2.0.2 (20/09/2026) e 2.0.3 (23/09/2026) foram verificadas; ambas são fixes de rendering/model/particle, não instaladas.
- **Procedência:** modlist física atual + Knight Lib 2.0.1 instalada + CurseForge oficial 2.0.2 e 2.0.3 NeoForge 1.21.1 + source Xylonity/Knight-Lib + consumer Companions! 1.3.4. Revalidado em 03/10/2026.
- **Atualização/Status:** 22/11/2026 — `2.0.1` → `2.0.5` por declaração de instalação. Auditoria por publicação já registra 2.0.2 (particle keyframe locators em shaderpacks), 2.0.3 (UV mirrored east/west), 2.0.4 (automaton modular, Creative/Spectator targeting, plain states, DamageSource e forced exits) e 2.0.5 (Sodium não deve congelar texturas animadas no primeiro frame). Fonte: arquivos CurseForge NeoForge 1.21.1 e upstream Xylonity.
- **Histórico da decisão:** 2026-08-26 — registro inicial com Knight Lib 1.x e consumer Companions!. 2026-09-10 — Knight Lib 1.6.1 documentada com correção de bossbar links em world reload. 2026-09-12 — Notion registrou 1.6.2 e 2.0.1 como updates externos e bloqueou promoção automática por salto major. 2026-09-16 — modlist física confirma Knight Lib 2.0.1 e Companions! 1.3.4; o changelog do consumer confirma 2.0.1 como versão mínima requerida.
- **Data da última decisão:** 2026-08-26

> **Snapshot físico histórico — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #359: JAR `knightlib-neoforge-1.21.1-2.0.1.jar`, mod id `knightlib`, runtime `2.0.1`, SHA-1 `9a51107e51ef97c81089836382ab50b418ebda53`.

<callout icon="🛡️" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico atual: `knightlib-neoforge-1.21.1-2.0.1.jar`, mod id `knightlib`, versão `2.0.1`. O pack contém **Companions! 1.3.4**, cujo changelog oficial declara que a versão mínima requerida de Knight Lib foi elevada para **2.0.1**. Isso substitui o antigo estado em que 1.6.1 era física e 2.0.1 aparecia apenas como version gate externo.
</callout>
## 1. Papel e authority
Knight Lib é uma biblioteca multiloader que centraliza sistemas comuns reutilizados por mods Xylonity/consumers. Ela é authority da implementação compartilhada de suas APIs; o gameplay específico continua pertencendo ao consumer.
## 2. Consumer físico — Companions!
O pack contém `companions-neoforge-1.21.1-1.3.4.jar`. O histórico do dossiê registrava Companions! 1.3.2 como required consumer de Knight Lib e GeckoLib. A cadeia atual ficou mais forte: o changelog oficial de **Companions! 1.3.4** declara que a versão mínima requerida de Knight Lib foi elevada para **2.0.1**. Logo Knight Lib 2.0.1 é operacionalmente necessária enquanto esse consumer estiver instalado.
## 3. Networking
O README/source auditado documenta canais S2C/C2S por mod com API de envio/recebimento. Packets devem validar side, target e state server-authoritative; um packet repetido não pode liquidar ação de gameplay duas vezes.
## 4. Auto Config
A library oferece TOML config, GUI gerada, hot-reload e compatibilidade com frontends documentados. O consumer continua owner do significado das opções. Hot-reload só deve ser usado em valores cujo lifecycle o consumer realmente suporta.
## 5. Event Bus comum
Knight Lib abstrai eventos entre loaders para código comum. Isso reduz duplicação, mas cria risco de listener duplicado ou ordem diferente após port/update. Eventos que concedem dano/recompensa precisam de idempotência no consumer.
## 6. Automaton AI
O projeto expõe finite-state-machine para AI complexa. Estado da entidade precisa persistir/limpar conforme o consumer; client animation não pode assumir authority sobre transition AI server-side.
## 7. OBB hitboxes experimentais
Há suporte experimental a oriented bounding boxes vinculadas a bones GeckoLib. Como é superfície experimental, colisão/damage/hit detection exige regression test, especialmente com animation speed, scaling e multiplayer latency.
## 8. Camera, bossbars e música
A library inclui camera shake, custom boss bars e music provider. Camera/music são apresentação client-side; bossbar membership/link state depende do server/entidade. A 1.6.1 corrigiu especificamente **bossbar links que não eram limpos em world reload**; esse regression gate histórico deve continuar coberto após o upgrade 2.x.
## 9. Post shaders e rendering
Utilities de post-processing shader podem operar sobre múltiplos targets. Não devem vazar render state nem ser carregadas em dedicated-server path indevido. Compatibilidade com Iris/render stack precisa ser testada pelo consumer que ativa o efeito.
## 10. Spawns, loot e persistent sounds
Biome spawn API e loot helpers atuam sobre registries/data/events de gameplay; persistent sounds vinculam áudio a entities/items/blocks. Spawn/loot settlement permanece server-authoritative; som não é evidência de evento concluído.
## 11. Entity Data e Registrar
A library fornece acesso a persistent entity data e helpers de registration. IDs/schema precisam permanecer estáveis entre updates; remover/renomear field do consumer pode deixar save data stale. Registrar não autoriza duplicate namespace IDs.
## 12. Client / server
A release 2.0.1 é publicada para NeoForge 1.21.1 e classificada como Client & Server. Networking, configs server-relevant, AI, spawns, loot e entity data têm paths server-authoritative. Camera, shaders e parte da UI são client-side. Common code deve separar classes de ambiente corretamente.
## 13. Lifecycle
Validar construction/registration, config load/hot-reload, world join/reload, entity spawn/despawn, bossbar link/unlink, chunk unload, reconnect e server restart. O fix 1.6.1 mantém world reload como regression gate histórico.
### Version gate 1.x → 2.x — resolvido fisicamente
O Notion de 12/09/2026 registrava **1.6.2** e **2.0.1** como versões upstream posteriores à 1.6.1 física e, corretamente, não presumiu compatibilidade binária no salto major. A situação atual é diferente:
- Knight Lib física = **2.0.1**;
- Companions! físico = **1.3.4**;
- Companions! 1.3.3 introduziu compatibilidade com Knight Lib 2.0.0;
- Companions! 1.3.4 elevou a versão mínima de Knight Lib para **2.0.1**.
Portanto, o antigo version gate não é mais um “update disponível”: o par de versões compatíveis está instalado. Isso não equivale a afirmar que todos os testes de runtime abaixo foram executados.
## 14. Changelog exato 2.0.1
A release oficial Knight Lib 2.0.1 para NeoForge 1.21.1 registra uma correção específica: **particle keyframe worldspace transform** não deve usar incorretamente a **inverse view rotation matrix**. Não são atribuídas à 2.0.1 outras mudanças sem evidência explícita.
## 15. Riscos técnicos
- consumer ABI drift no salto 1.x → 2.x, mitigado para o consumer principal pela exigência explícita de Companions! 1.3.4;
- duplicate event/network registration;
- packet aplicado duas vezes;
- hot-reload em opção não hot-safe;
- bossbar link stale após reload;
- OBB hitbox divergir da animação;
- entity data/schema migration quebrar save;
- render/client class em dedicated server;
- particle keyframe worldspace transform regredir;
- remover library mantendo Companions! instalado.
## 16. Matriz de testes obrigatória
- [ ] Dedicated server + cliente iniciam com Knight Lib 2.0.1 e Companions! 1.3.4.
- [ ] Networking S2C/C2S do consumer não duplica settlement.
- [ ] Config parse/GUI funciona e hot-reload respeita limites do consumer.
- [ ] Event listeners não duplicam após reload/reconnect.
- [ ] AI entities mantêm state coerente após chunk unload.
- [ ] OBB hitbox, quando usada, acompanha bones sem hits fantasmas críticos.
- [ ] Bossbars limpam links em world reload — regressão histórica da 1.6.1.
- [ ] Camera/music/shader effects não alteram gameplay authority.
- [ ] Persistent entity data sobrevive restart sem duplicação.
- [ ] Dedicated server não carrega render-only classes.
- [ ] Particle keyframes em worldspace usam transformação visual correta — regressão 2.0.1.
## 17. Evidências e limites
- **Modlist física atual:** Knight Lib 2.0.1 e Companions! 1.3.4.
- **CurseForge oficial:** Knight Lib 2.0.1 NeoForge 1.21.1, file ID 8859434, Release de 11/09/2026; changelog do particle worldspace transform.
- **Source oficial:** Xylonity/Knight-Lib; snapshot indexado declara `version=2.0.1`.
- **Changelog oficial do consumer:** Companions! 1.3.3 adiciona compatibilidade com Knight Lib 2.0.0; 1.3.4 eleva a versão mínima para 2.0.1.
- **Histórico preservado:** subsistemas auditados em 1.6.1, fix de bossbar links em world reload e version gate 1.6.1 → 2.0.1 registrado em 12/09/2026.
- **Limite:** uso efetivo de cada subsystem por cada consumer não foi inferido sem source específico do consumer; nenhum dos testes de runtime acima foi executado nesta catalogação.

## 18. Atualizações upstream 2.0.2 → 2.0.3 — não instaladas

A autoridade física continua em **Knight Lib 2.0.1**. A sequência 1.21.1/NeoForge posterior é **2.0.2** (20/09/2026) → **2.0.3** (23/09/2026).

### 2.0.2
- corrige **particle keyframe locators** que não funcionavam com shaderpacks.

### 2.0.3
- corrige **mirrored box UVs** que atribuíam as texturas east/west às faces erradas.

### Impacto e gate
Os dois deltas são visuais/rendering, mas podem afetar qualquer consumer que use animation/model/particle APIs da library.
- [ ] Consumer Companions! inicia e renderiza models/particles com e sem shaderpack.
- [ ] Particle keyframe locators acompanham bones/positions corretos sob shader.
- [ ] Mirrored boxes apresentam east/west UVs corretas em orientações e animações.
- [ ] OBB/hitbox e gameplay authority não mudam por causa de correções visuais.
- [ ] Dedicated server permanece livre de classloading render-only.

Fontes upstream: Knight Lib 2.0.2 e 2.0.3 para NeoForge 1.21.1; 2.0.3 file ID 8958408. Nenhum teste acima foi executado nesta atualização documental.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Knight Lib
- **Último candidato 1.21.1 / NeoForge localizado:** **2.0.5 (Release, 15/10)**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Biblioteca: identificar e testar consumers, API/registry changes, networking e boot client/dedicated.
- **Fonte primária do dossier reconsultada:** https://github.com/Xylonity/Knight-Lib/tree/1.21.1

## Atualizações NeoForge 1.21.1 por release — 23/10/2026 (2.0.1 → 2.0.5)

**Autoridade física histórica preservada:** `knightlib-neoforge-1.21.1-2.0.1.jar`, mod ID `knightlib`, runtime `2.0.1`, posição #359. **Projeto oficial:** [Knight Lib, CurseForge 1105855](https://www.curseforge.com/minecraft/mc-mods/knight-lib). Categoria temática oficial `API and Library`; a pasta atual corresponde ao projeto. **Releases posteriores verificadas para NeoForge Minecraft 1.21.1:** `2.0.2` (20/09) → `2.0.3` (23/09) → `2.0.4` (02/10) → `2.0.5` (15/10). São quatro artefatos Release, sem releases NeoForge 1.21.1 intermediárias adicionais na listagem consultada.

### 2.0.2 — 20/09
Correção da funcionalidade de **particle keyframe locators com shaderpacks**, já registrada na seção 18 deste dossier. Validar VFX/locators em consumidor real com e sem shaderpacks.

### 2.0.3 — 23/09
Correção da **orientação das UVs de mirrored boxes**: faces east/west utilizavam texturas trocadas, já registrada na seção 18. Revalidar modelos, animações e material por direção.

### 2.0.4 — 02/10 — **automaton interno (mudança de API/comportamento)**
Changelog do **JAR NeoForge 1.21.1 exato**, file ID **9036237**:
- Refatoração do **internal automaton** em estrutura **modular**, com intuito de simplificar implementações;
- O automaton **deixa de procurar jogadores em Creative/Spectator**, restringindo os targets da busca;
- O modelo de estados passa a usar **plain states** em vez de **literal IDs**;
- Os **behaviors de automaton recebem a `DamageSource`** quando são danificados, ampliando o contexto do evento;
- Correção de **forced exits** que podiam congelar o comportamento do automaton.

**Impacto:** potencial mudança de contrato para consumidores da API de AI, incluindo callbacks/state semantics; não assumir compatibilidade binária com `Companions! 1.3.4` somente porque o requisito declarado anteriormente era Knight Lib `>=2.0.1`. Verificar registro de states, seleção de targets, retorno de behaviors e interrupções por dano/forced exits em runtime de teste. Fonte primária: https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9036237 .

### 2.0.5 — 15/10 — **animated textures/Sodium**
Changelog do **JAR NeoForge 1.21.1 exato**, file ID **9190296**: **corrige Sodium congelando as texturas animadas de Knight Lib no primeiro frame**. É uma correção de apresentação/render, com teste recomendado em consumers que usem animated textures, resource reload, shaders e outras etapas de render; não presumir alteração geral de state/AI no patch 2.0.5. Fonte primária: https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296 .

### Matriz de compatibilidade do pack — não executada
- [ ] Fazer cópia da configuração/world; manter `Companions! 1.3.4`, dependente real, e Knight Lib coordenados durante o teste.
- [ ] Iniciar cliente e dedicated server NeoForge 1.21.1; inspecionar incompatibilidades de networking, registries, entity data e event handlers.
- [ ] Exercitar automaton em survival vs creative/spectator, danos com tipos diferentes de `DamageSource`, término de behavior, forced exits e world reload.
- [ ] Verificar que bosses/Companions continuam com AI e efeitos coerentes, sem comportamentos congelados ou entidades procurando targets indevidos.
- [ ] Verificar animated textures com Sodium e shaders, keyframe locators, mirrored UV east/west e resource reload, sem confundir problemas gráficos com lógica de combate.
- [ ] Testar persistência, dimensão/reconnect e multiplayer, além de visual e áudio de consumers reais; não inventar testes concluídos.

**Conclusão documental:** a cadeia **2.0.1 → 2.0.2 → 2.0.3 → 2.0.4 → 2.0.5** está documentada com changelogs por artefato da combinação correta. **A pesquisa das alterações publicadas está concluída para o catálogo de 23/10/2026**, mas **nenhum JAR foi promovido** e a compatibilidade/ABI com Companions! **não foi validada**. Pode sair da lista de *pesquisa documental*; manter gate próprio para instalação/QA futura.

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/all ; https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9036237 ; https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296 .


## Sincronização documental de 22/11/2026 — Knight Lib 2.0.5

**Estado atual declarado:** `2.0.1` → `2.0.5`; arquivo oficial `knightlib-neoforge-1.21.1-2.0.5.jar` (NeoForge 1.21.1), https://www.curseforge.com/minecraft/mc-mods/knight-lib/files/9190296. Posição original #359. Nenhum novo JAR, hash ou metadata do PC foi consultado.

**Versões auditadas / lacunas:** Auditoria por publicação já registra 2.0.2 (particle keyframe locators em shaderpacks), 2.0.3 (UV mirrored east/west), 2.0.4 (automaton modular, Creative/Spectator targeting, plain states, DamageSource e forced exits) e 2.0.5 (Sodium não deve congelar texturas animadas no primeiro frame). Fonte: arquivos CurseForge NeoForge 1.21.1 e upstream Xylonity.

**Dependências aguardando sincronização e testes:** Companions! 1.3.4 é consumidor histórico e exige Knight Lib >=2.0.1, mas isso não certifica compatibilidade ABI da 2.0.5 com o consumer; demais integrações devem ser testadas. Divergências em outros dossiers ainda não atualizados são pendências documentais, não bloqueio automático nem prova de compatibilidade.

**Riscos e limites:** Mudança da API de automaton na 2.0.4: testar Companions!, AI de consumidores, state transitions, render/shaders, networking, dedicated server e multiplayer. Sem QA real.

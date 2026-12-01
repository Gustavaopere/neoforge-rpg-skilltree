# Aeronautics Player Tilt — 0.3.3

## Propriedades vigentes — 01/12/2026

- **Mod:** Aeronautics Player Tilt
- **Arquivo JAR instalado (declarado):** `aero_player_tilt-0.3.3.jar` (basename corroborado por catálogo secundário CF; ficha individual .3 inacessível).
- **Versão instalada declarada:** `0.3.3` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #011 (preservada).
- **Categoria CurseForge / pasta:** Addons + Cosmetic + Create.
- **Atualização/Status:** `0.2.0` → `0.3.3`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local e metadata não reinspecionados.
- **Estado da pesquisa:** publicações e deltas verificáveis documentados, limitações de origem e granularidade explicitadas abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** Sable #486 2.0.5 e Aeronautics Camera Sync #010 1.4.0; source 0.3.3 usa Sable 2.0.3, ACS 1.4.0, Aeronautics 1.3.0 e Create 6.0.10-280 como alvos de build, não inferir mínimos exatos. Integrar Epic Fight/Pehkui, Better Climbing, shaders e colisão server-side.
- **Fonte:** https://github.com/MrLemonHog/aero-player-tilt/blob/088b7b6b42c5d085873598887c74acb4f360f35b/CHANGELOG.md
- **Procedência:** declaração do usuário, fontes oficiais e evidências qualificadas abaixo; sem novo hash de instalação.

## Auditoria incremental e contrato vigente

Reaproveitada e conferida no changelog oficial a cadeia 0.2.1 (compat Physics Mod Pro; camera e sticky tilt); 0.2.2 (Pehkui/Pocket Sized, escala de ray/tilt, crouch); 0.2.3 (ledge height e Magnetic Boots/rotação); 0.2.4 (som e otimização); 0.2.5 (carga dedicada e persistência de teclas); 0.3.0 (API pública de tilt, gravidade, eventos, tag `aero_player_tilt:upright`, listas server-side mobList/itemList e Real Camera); [0.3.1](https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9455293), 05/11 (câmera suave, detach, head clipping, respiração e sliders). **0.3.2** — commit [01ed02e](https://github.com/MrLemonHog/aero-player-tilt/commit/01ed02efa254d92ed82268ed9d7e88bb02365b61) de 28/11: barcos inclinam e carregam riders com tilt, reduz custo server de mobs/itens e de sublevels próximos, compat Better Climbing, corrige mobilidade de montarias em sublevels e preview de inventário sempre ereto. **0.3.3** — [088b7b6](https://github.com/MrLemonHog/aero-player-tilt/commit/088b7b6b42c5d085873598887c74acb4f360f35b), 01/12: não expulsa cliente de servidores sem mod (tilt desativa), corrige ghost blocks ao colocar bloco na borda e sombra do jogador deslocada com shaders. Gradle properties oficial no mesmo pin confirma 0.3.3/NeoForge 1.21.1. [Catálogo secundário espelha CF projeto 1681706](https://modpacks.ch/mods/minecraft/1681706/aeronautics-player-tilt) identifica as publicações .2/.3 e basename .3. A ficha individual CF .3 não foi recuperada; snapshots oficiais acessíveis mostram .1, desatualizados. Alvo corroborado por código do próprio autor e catálogo secundário; não atribuir file ID nem metadata nova. QA de barcos/montarias, autoridade server, servidor sem mod, ghost blocks, tilt/shaders, API e colisões pendente.

## Histórico documental preservado

> O material abaixo representa snapshots e auditorias anteriores. Afirmações de instalação, status, dependências, mecânicas e gates antigos são históricas; prevalecem as propriedades e alterações vigentes acima. Não equivale a QA da versão nova.

# Aeronautics Player Tilt

> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#11**: `aero_player_tilt-0.2.0.jar`, mod id `aero_player_tilt`, runtime `0.2.0`.
> **Reauditoria física — 18/09/2026.** Versão catalogada atual: `0.2.0`. O conteúdo abaixo preserva a página Notion reconciliada; a URL da própria página Notion foi deliberadamente omitida.

## Propriedades do registro

- **Mod:** Aeronautics Player Tilt
- **Arquivo JAR:** aero_player_tilt-0.2.0.jar
- **Versão 1.21.1:** 0.2.0
- **Categoria:** Compat; Visual
- **Função:** Inclina corpo/hitbox do jogador ao frame Sable/Aeronautics, corrige gravity frame em decks inclinados e, na 0.2.0, adiciona Magnetic Boots beta, Sticky Tilt e opção de manter câmera nivelada enquanto o corpo inclina.
- **Dependências:** Required: Sable e Aeronautics Camera Sync 1.4.0+. No pack físico atual: Sable 2.0.5 e Camera Sync 1.4.0. Create Aeronautics é o alvo funcional, não uma terceira hard dependency publicada.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Toca player model, hitbox, collision e gravity frame; 0.2.0 acrescenta wall/ceiling gravity via Magnetic Boots e sticky tilt. Alto risco de composição com Epic Fight, Pehkui, ragdoll/player animation, anticheat/collision e mods que assumem AABB/gravity vanilla. Server config precisa permanecer authority das features experimentais.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/aeronautics-player-tilt
- **Procedência:** modlist física atual + CurseForge oficial Aeronautics Player Tilt 0.2.0, file ID 8882320, 14/09/2026; dependências oficiais Sable + Aeronautics Camera Sync 1.4.0+.
- **Observações:** Runtime físico 0.2.0, release NeoForge 1.21.1 de 14/09/2026. Adiciona `allowMagneticBoots` e `allowStickyTilt` server-side, Rotate Camera toggle, infinity stop para Max Tilt Threshold e ajustes de UI/config.
- **Atualização/Status:** READITADO EM 18/09/2026 — runtime físico atualizado de 0.1.3 para 0.2.0; magnetic boots, sticky tilt, camera rotation toggle e server gates incorporados.
- **Decisão:** Manter
- **Histórico da decisão:** 
- **Sobreposição:** Complementa, não substitui, Aeronautics Camera Sync. Camera Sync fornece orientação de câmera/aim; Player Tilt aplica orientação ao corpo/hitbox/gravidade. Pehkui toca escala da hitbox e Epic Fight/ragdolls tocam pose/modelo, criando superfícies compartilhadas sem prova de incompatibilidade dura.
- **Data da última decisão:** 2026-09-06

## Dossiê técnico de compatibilidade
### 1. Identidade auditada
- **Tipo:** compat física/visual para Sable/Aeronautics.
- **JAR físico:** `aero_player_tilt-0.2.0.jar`.
- **Runtime:** `0.2.0`.
- **Ambiente:** cliente e servidor.
- **Maturidade:** projeto recente; recursos para mobs/dropped items são descritos como experimentais.
### 2. Descrição técnica detalhada
Aeronautics Player Tilt aplica ao corpo do jogador e à sua hitbox a orientação local do deck em que ele está. Sem esse tipo de correção, a câmera pode acompanhar uma contraption inclinada enquanto o corpo/colisão continua vertical em coordenadas globais, produzindo incoerências visuais e físicas.
O mod também altera o tratamento da gravidade relativa ao deck para que um salto sobre uma plataforma inclinada retorne ao ponto esperado do frame local, em vez de derivar como aconteceria sob a gravidade global vanilla. A documentação ainda descreve suporte experimental para inclinar mobs e dropped items por configuração de mundo.
### 3. Superfícies tocadas
- player model/pose;
- hitbox/collision;
- frame de gravidade do jogador sobre sublevel;
- jumping sobre deck inclinado;
- orientação de entidades experimentais;
- integração direta com Camera Sync;
- estado cliente↔servidor de corpo/collision.
### 4. Dependências
**Required na linha atual 0.2.0**
- Sable.
- Aeronautics Camera Sync `1.4.0+`.
**Alvo funcional**
- Create Aeronautics é o ecossistema em que o recurso é usado, mas não deve ser registrado como terceira hard dependency direta da release sem metadata que o declare. O stack chega a Aeronautics por Sable/Camera Sync e pela própria utilização em contraptions.
### 5. Incompatibilidades declaradas
Nenhuma incompatibilidade formal específica foi publicada nas fontes upstream consultadas.
### 6. Sobreposição e riscos no pack
**Aeronautics Camera Sync:** dependência e complemento deliberado. Camera Sync transforma câmera/aim; Player Tilt transforma corpo/hitbox/gravity. Não são alternativas.
**Pehkui:** altera dimensões/escala da entidade. Player Tilt altera orientação da hitbox. A combinação é tecnicamente sensível porque ambos afetam collision geometry; testar escala diferente de 1.0 em decks rotacionados.
**Epic Fight:** modifica pose, animação e lógica corporal de combate. Verificar Battle Mode em decks inclinados, ataques, dodge e hit detection.
**Ragdoll/player animation:** podem substituir ou interpolar transforms do modelo. O risco mais provável é desacordo visual entre modelo e hitbox, especialmente em quedas, morte, revive ou animações especiais.
**Passagens estreitas:** o próprio propósito do tilted hitbox permite atravessar geometria que um AABB vertical não atravessaria. Isso deve ser validado contra collision server-side para evitar desync ou clipping abusável.
### 7. Matriz mínima de validação
1. ficar parado em deck inclinado;
2. andar por gap inclinado de 1 bloco;
3. saltar durante pitch/roll;
4. testar rotação rápida e mudança de deck;
5. Epic Fight Battle Mode/dodge/attack;
6. Pehkui com escala \<1 e \>1;
7. ragdoll/morte/revive sobre contraption;
8. mobs/dropped items experimentais ligados/desligados;
9. multiplayer com cliente+servidor;
10. relog/dimension change mantendo estado limpo.
### 8. O que não faz
- não substitui Camera Sync;
- não controla sustentação/forças da aeronave;
- não é um mod genérico de gravidade para todo o mundo;
- não prova compatibilidade automática com mods que alteram hitbox/pose;
- Create Aeronautics não é registrado aqui como hard dependency direta sem relation específica.
### 9. Evidência
- **Modlist física:** 0.2.0 instalado.
- **Release atual:** 0.2.0 para NeoForge 1.21.1 em 14/09/2026; dependências publicadas permanecem Sable + Camera Sync 1.4.0+.
- **Upstream project description:** body/hitbox tilt, gravity correction e mobs/items experimentais.
- **Análise do pack:** Epic Fight/Pehkui/ragdoll classificados como superfícies de integração a testar, não incompatibilidades formais.
### 10. Atualização instalada — 0.2.0
A release 0.2.0 adiciona novas superfícies de movimento/configuração:
- **Magnetic Boots \[Beta\]:** qualquer face pode se tornar floor, incluindo paredes e teto; novo jump no ar solta o jogador;
- **Sticky Tilt:** evita deslizar de um deck inclinado;
- **Rotate Camera:** permite manter a câmera nivelada enquanto corpo/hitbox continuam inclinando;
- server config `allowMagneticBoots` e `allowStickyTilt` pode desativar as features globalmente.
Mudanças de configuração/UI:
- Max Tilt Threshold ganha stop em infinity;
- settings sob switch desligado ficam ocultos;
- settings bloqueados pelo servidor ficam travados no menu;
- aba `World rules` passa a `Experimental`;
- comentários do config foram reescritos.
Regression gates adicionais:
- [ ] magnetic boots em floor/wall/ceiling respeitam collision server-side;
- [ ] detach por jump não mantém gravity frame stale;
- [ ] sticky tilt não impede movimento legítimo nem cria desync;
- [ ] `allowMagneticBoots`/`allowStickyTilt` do servidor prevalecem sobre cliente;
- [ ] Rotate Camera altera apenas presentation/camera, sem separar aim/hitbox authority indevidamente.

## 11. Revalidação upstream 0.2.0 — 10/10/2026

O projeto CurseForge **Aeronautics Player Tilt** (project 1681706) continua em **`aero_player_tilt-0.2.0.jar`**, release NeoForge 1.21.1 de 14/09/2026, mesma versão da última autoridade física (`aero_player_tilt-0.2.0.jar`, mod id `aero_player_tilt`). O histórico anterior 0.1.x → 0.2.0 já está documentado, inclusive Magnetic Boots beta, Sticky Tilt, camera rotation toggle e server configs; **nenhuma release posterior foi localizada para acrescentar nesta rodada**.

A ausência de bump não equivale a certificação de compatibilidade. O addon altera pose corporal/hitbox/gravity frame de player em decks de sublevel e atravessa APIs Sable/Aeronautics. Testar boots em teto/parede e detach, collision server-authoritative, câmera independente da hitbox, Player Tilt + Camera Sync + Pehkui + Epic Fight, logout/relogin em contraption inclinada, save/restart e dois clientes observadores.

**Fonte:** https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/all

**Estado:** versão física preservada; sem novos JARs nem testes.

## Atualização de publicação e gates — 13/10/2026

**Mod:** Aeronautics Player Tilt. **Última release NeoForge 1.21.1 identificada:** `0.2.0`. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/all.

**Revalidação:** 0.2.0 (14/09/2026) permanece a última release oficial NeoForge 1.21.1 identificada. Mod faz corpo/hitbox acompanharem tilt do deck móvel; depende do stack Sable e Aeronautics Camera Sync 1.4.0+ e tem toggle por keybind `O`. Regressão central é colisão/hitbox, player gravity, câmera, mobs/items experimentais, rotação ship, controle de servidor multiplayer, reinício e quedas através de estruturas inclinadas. Sem novidade publicada posterior comprovada; manter versão física/dossiê.

**Fonte física:** `modlist(1).txt` continua sendo o último snapshot acessível. Não se verificou instalação nova nem JAR/metadata/hash atual; manter versão histórica no filename `✅-... vX.md` e na linha física do índice até novo dump e smoke tests. **Estado:** atualização documental concluída na branch; promoção física **PENDENTE/BLOQUEADA** conforme os gates.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Aeronautics Player Tilt
- **Último candidato 1.21.1 / NeoForge localizado:** **0.2.0**
- **Estado:** **REVALIDADO — sem bump localizado**
- **Gate de promoção:** Manter baseline; futuras mudanças exigem teste de câmera/tilt, Aeronautics physics, Sable sublevels e primeira pessoa.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/aeronautics-player-tilt

## Revisão incremental upstream — 23/10/2026 (0.2.0 → 0.2.3)

> **Escopo exclusivamente documental.** O último JAR top-level documentado continua `aero_player_tilt-0.2.0.jar` (NeoForge 1.21.1). Não houve instalação, teste de runtime ou renomeação deste dossier. As notas anteriores que afirmavam ausência de releases posteriores a 0.2.0 estão **superadas** por esta checagem.

### 0.2.1 — 30/09/2026
- Compatibilidade adicionada com **Physics Mod Pro**.
- Corrigida rotação descontrolada da câmera ao saltar depois de percorrer cantos usando Magnetic Boots.
- Corrigido Sticky Tilt permanecendo ativo após reduzir Max Tilt para 37° ou menos.
- Fonte primária: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9021670

### 0.2.2 — 06/10/2026
- Compatibilidade com **Pehkui** e **Create: Pocket Sized**; raycasts, Sticky Tilt, Magnetic Boots e modelo do jogador passam a respeitar a escala do jogador.
- Corrigidos crash com Create: Pocket Sized 0.20.0 e queda de FPS junto a sublevels reduzidos.
- Corrigidos sneaking preso entre blocos em sublevels escalados e deslizamento para fora de sublevel ao agachar usando Magnetic Boots ou Sticky Tilt.
- Fonte primária: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9080709

### 0.2.3 — 11/10/2026
- Nova configuração de **altura de borda (ledge height)** para Magnetic Boots.
- Transições mais suaves em arestas/cantos, sem salto involuntário na borda; perda de aderência não deve arremessar o jogador e jump pressionado acidentalmente em canto não deve soltar as botas.
- Corrigidos jitter em sublevels estreitos, travamento inclinado em degraus, snap de câmera e tremores no ângulo máximo de tilt ou em sublevels com rotação rápida.
- Fonte primária: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9138420

### Decisão e gates
- As versões intermediárias **0.2.1, 0.2.2 e 0.2.3** possuem notas de release oficiais individualizadas; constituem deltas relevantes ausentes das revisões anteriores.
- Prioridade de QA: Physics Mod Pro; escala Pehkui e Create: Pocket Sized 0.20.0+; câmera após salto/curvas e altas velocidades de rotação; Magnetic Boots em teto/parede, degraus, bordas e sublevels estreitos; Sticky Tilt ao alterar limiar; estabilidade de FPS; hitbox e colisão sincronizadas em servidor e cliente.
- **Candidato 0.2.4:** há indicação em catálogo secundário de publicação em 19/10/2026, mas o release e changelog não foram confirmados diretamente no CurseForge nesta revisão; tratá-lo como **pendente de verificação primária**, nunca como versão instalada ou delta concluído.
- **Situação final:** atualização documental parcial concluída até 0.2.3; revisão até a última versão upstream e compatibilidade prática **pendentes**. **Não retirar o item 54 da lista de acompanhamento.**

## Reconciliação definitiva das fontes primárias — 23/10/2026

> Esta seção **substitui expressamente** a conclusão equivocada da antiga “Correção de evidência de releases” e preserva o histórico por transparência. A listagem `/files/all` consultada anteriormente estava **desatualizada** (snapshot que mostrava apenas 5 arquivos). As páginas de artefatos concretos no **mesmo projeto CurseForge ID 1681706**, autor **mrlemonhog**, provam 0.2.1, 0.2.2 e 0.2.3. Não se tratava de outro mod, fork ou mudança de projeto.

- **0.2.0 instalado**: `aero_player_tilt-0.2.0.jar`, publicação de 14/09/2026, File ID 8882320.
- **0.2.1 — 30/09/2026, File ID 9021670:** compatibilidade Physics Mod Pro, correções de câmera girando após pular em cantos de Magnetic Boots e Sticky Tilt persistindo quando o ângulo máximo é reduzido a ≤37°. Fonte: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9021670
- **0.2.2 — 06/10/2026, File ID 9080709:** compatibilidade com Pehkui e Create: Pocket Sized para dimensões escaladas/raycast/hitbox, correção de crash na Pocket Sized 0.20.0, FPS em sublevels pequenos, sneaking preso e deslizamento em sublevels com Sticky Tilt/Magnetic Boots. Fonte: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9080709
- **0.2.3 — 11/10/2026, File ID 9138420:** parâmetro de ledge height das Magnetic Boots, transições por arestas, correções de aderência involuntariamente perdida, jitter em sublevels estreitos, travamento em degraus, snapping e tremor de câmera/modelo em rotação alta. Fonte: https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9138420
- **0.2.4:** não foi encontrado arquivo oficial neste mesmo projeto com essa versão; a indicação de 19/10 de catálogo secundário era não corroborada e fica descartada até prova primária.

**Conclusão sobre releases:** todas as versões oficiais verificadas de 0.2.0 a 0.2.3 foram revisadas individualmente. A versão instalada física no último dump permanece **0.2.0**; a candidata publicada é **0.2.3**. Não foram instalados JARs nem executados testes, logo a promoção requer smoke test de Sable/Aeronautics, Camera Sync, player collision, Pehkui, Epic Fight, multiplayer e Magnetic Boots. **As descrições 0.2.1–0.2.3 na seção incremental anterior estão corretas**, e a seção intermediária que as invalidava foi refutada pela inspeção dos file IDs acima.

## Auditoria incremental upstream 0.2.4 → 0.3.1 — 18/11/2026

**Autoridade física preservada:** #011, `aero_player_tilt-0.2.0.jar`, runtime 0.2.0, NeoForge 1.21.1. As versões 0.2.1–0.2.3 foram auditadas nas seções anteriores. A 0.2.4, antes não corroborada, foi confirmada no mesmo projeto CurseForge 1681706; a última release localizada é 0.3.1. Categoria oficial: Addons + Cosmetic + Create, sem mudança de pasta.

- [0.2.4 — 19/10/2026, CF 9259082](https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9259082): otimização do tilt de mobs/itens em sublevels; correções de espacialização sonora com câmera inclinada e sons de passos em paredes com Magnetic Boots ou declives com Sticky Tilt.
- [0.2.5 — 24/10/2026, CF 9314071](https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9314071): redução de carga de mobs em dedicated servers e correção da perda de keybinds configuradas após reiniciar.
- [0.3.0 — 29/10/2026, changelog oficial Modrinth](https://modrinth.com/mod/aero-player-tilt/version/0.3.0): nova API pública para leitura de orientação e hitbox inclinada, fontes/settings de tilt, Magnetic Boots, gravidade, mob tilt, eventos e controle servidor. Introduz tag de entity types `aero_player_tilt:upright` para impedir tilt de mobs/itens via datapack e listas de configuração server-side `mobList`/`itemList`, configuráveis como blacklist ou whitelist por ID, tag ou namespace (`modid:*`). Corrige atravessar blocos e solavancos em arestas com Magnetic Boots; corrigida posição/rotação de câmera com Real Camera. O File ID CurseForge 9357976 foi identificado pelo link de release da publicação 0.2.4, mas sua página individual não foi recuperada; o changelog vem da publicação oficial alternativa do mesmo projeto, sem alegação de equivalência binária.
- [0.3.1 — 05/11/2026, CF 9455293](https://www.curseforge.com/minecraft/mc-mods/aero-player-tilt/files/9455293): suavização de câmera/tilt, correção de solavancos em sublevels giratórios, lançamento indevido após perda de suporte das botas em sublevel removido, respiração subaquática incorreta/head clipping e valores de sliders.

**Implicação operacional:** desde 0.3.0 existe superfície de integração pública para consumidores; não assumir que essa API está presente na versão instalada 0.2.0, nem inventar assinaturas, eventos ou permissões. Preferir integração versionada e validar o estado de colisão/gravidade no servidor. As exclusões por tag/lista são relevantes para entidades e itens modded e podem ser usadas sem código conforme a documentação upstream; nenhuma configuração local foi modificada.

**Gates de promoção:** regressão de Epic Fight/Pehkui/Camera Sync, Magnetic Boots em paredes/tetos/arestas, sublevel desmontado em movimento, cabeça sob água/colisão de blocos, som direcional e passos, persistência de keybinds e listas/tag após restart/reload, dedicated server com mobs densos e consumidores da API. Nenhum teste runtime ou instalação executado. Histórico e versão física no filename mantidos.

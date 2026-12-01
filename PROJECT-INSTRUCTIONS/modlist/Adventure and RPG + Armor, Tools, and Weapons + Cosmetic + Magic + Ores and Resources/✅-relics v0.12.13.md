# Relics — 0.12.13

## Propriedades vigentes — 01/12/2026

- **Mod:** Relics
- **Arquivo JAR instalado (declarado):** `relics-1.21.1-0.12.13.jar`
- **Versão instalada declarada:** `0.12.13` — Beta, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #474.
- **Categoria CurseForge / pasta:** Adventure and RPG + Armor, Tools, and Weapons + Cosmetic + Magic + Ores and Resources.
- **Atualização/Status:** `0.12.8` → `0.12.13`.
- **Estado no pack:** instalação declarada pelo usuário; sem nova inspeção física.
- **Estado da pesquisa:** publicações identificadas; deltas e lacunas documentados na seção vigente; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** consultar contrato vigente abaixo; mínimos novos não inferidos, nenhuma pendência de dependência bloqueia a sincronização.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9929862
- **Procedência:** declaração do usuário, publicações oficiais e histórico upstream quando indicado; sem novos hashes ou metadata binária.

## Auditoria incremental e contrato vigente

Todas as publicações posteriores são Beta NeoForge 1.21.1:

- [0.12.9](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9241566) (18/10): mimificação de Shield of Retaliation; corrige spam com tecla não vinculada; possíveis fixes de shader Glitchy Mantle e falling star.
- [0.12.10](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9304148) (24/10): UI creative e crash ao mover relíquia inspecionada; targeting de villagers, otimização Backpacks, efeitos client Glitchy Mantle/Jellyfish Necklace/Leafy Mantle/Ring of Seven Deadly Sins, possível fix Experience Disperser, sparks Roller Skate, compat Stellara, crash dedicated appendHoverText e traduções pt_br/zh_cn/ja_jp.
- [0.12.11](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9339150) (outubro): animações de research UI e partículas/frames de tooltips; corrige FPS ligado ao fog shader e grandes quantidades de XP, tradução zh_cn.
- [0.12.12](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9916916) (29/11): **progressão substituída**. Nível fortalece automaticamente habilidades desbloqueadas; upgrades manuais e respectivos pontos removidos. Níveis/ranks/XP existentes migram, stats recalculados. Rank-up consome XP do jogador e 1 Rank Point do tipo; ranks elevam level cap e desbloqueiam efeitos. Shatter consome cópia e concede 1 ponto + 1 por rank, compartilhado pelo tipo. Locks abertos por personagem/tipo, cada cópia ainda respeita level/rank, alguns locks podem precisar reabertura. Toggle individual de habilidades. Stacking de cópias por stat: diminishing returns 100%/50%/25% para as três primeiras ordenadas; outros stats best-only ou trigger independente; regras de sinergia e tooltips de contribuição. Midnight Mantle skybox, gradients, compat de borda GeckoLib e menus Sophisticated Core; configs antigos usam defaults para stats ausentes. Alerta upstream AE2: cópias idênticas após migração em uma mesma ME cell podem desaparecer; retirar antes da atualização se AE2 presente (não consta como top-level no snapshot histórico).
- 0.12.13 (30/11): stacking entre relíquias distintas no mesmo grupo, tooltip identifica membros; corrige sparks Jellyfish Necklace atingindo dono; possível fix render Glitchy Mask.

Contrato vigente: qualquer descrição histórica de ability points/upgrade manual não é aplicável à .13. Para perks, não duplicar scaling/stacking nativo, nem reintroduzir pontos removidos; revalidar ABI e ownership de Rank Points/locks, persistência e sincronização antes de implementar. Curios e ShatterLib/OctoLib historicamente requeridos; mínimos novos não confirmados. QA de migração de save, addons Reliquified, shatter, locks, stacking e multiplayer pendente.

## Histórico documental preservado

> O conteúdo abaixo corresponde às versões e auditorias anteriores. Afirmações de instalação, dependências, mecânicas, status e gates antigos são históricas; prevalecem as propriedades e mudanças vigentes acima. Não interpretar como QA da nova versão.

# Relics

> **Autoridade física atual — 27/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física **#474**: JAR `relics-1.21.1-0.12.8.jar`, mod id `relics`, runtime `0.12.8`, SHA-1 `1fe7d57ebfa56ebd0aeecfed01075f8b55b94ef7`. Curios `9.5.1+1.21.1`, OctoLib `0.6.2`, Sophisticated Backpacks `3.26.3` e Artifacts `13.2.5` permanecem presentes. A versão do próprio Relics continua `0.12.8`.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Auditoria de migração Notion → GitHub:** 2026-09-15; reauditoria física 2026-09-16

## Propriedades do registro

- **Mod:** Relics
- **Arquivo JAR:** `relics-1.21.1-0.12.8.jar`
- **Versão 1.21.1 / runtime:** `0.12.8`
- **Minecraft / loader:** 1.21.1 / NeoForge
- **Categoria:** RPG; Magia; Exploração
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/relics-mod
- **Função:** Framework/content mod de relics e acessórios únicos com habilidades, progressão/XP próprios e loot configurável; provider-base do ecossistema Reliquified instalado.
- **Dependências:** Required publicado: Curios API e ShatterLib | OctoLib. Pack satisfaz via Curios `9.5.1` + OctoLib `0.6.2`. Sophisticated Backpacks `3.26.3` é integração optional presente; FTB Teams `2101.1.11` também está presente.
- **Compatibilidade/Riscos:** Beta oficial. Riscos: API drift dos addons Reliquified, modifiers/abilities duplicados no lifecycle Curios, target filtering, XP/stat overflow, stale cache/memory retention, dedicated-server classloading e power/loot stacking. Issues/PR upstream citados não foram reproduzidos localmente.
- **Sobreposição:** Compartilha slots/efeitos com Artifacts e outros acessórios, mas Relics mantém authority de sua progressão/abilities. Curios mantém authority dos slots; addons Reliquified estendem conteúdo sem substituir o framework.
- **Observações:** 0.12.8 adiciona Shield of Retaliation, targets configuráveis, FTB Teams e estatística de relic XP; também otimiza cache/corrige leaks e altera Ghostly Mantle, Midnight Mantle e Springy Boot. Artifacts físico atual é `13.2.5`.
- **Procedência:** modlist física de 16/09/2026 + release/dependências oficiais Relics 0.12.8 + source público da linha 1.21 usado apenas para arquitetura + issues/PR upstream marcados como riscos não reproduzidos.
- **Histórico da decisão:**
- **Atualização/Status:** READITADO EM 17/09/2026 — Relics permanece em 0.12.8; integrações físicas reconciliadas para Curios 9.5.1, OctoLib 0.6.2, Sophisticated Backpacks 3.26.3, FTB Teams 2101.1.11 e Artifacts 13.2.5.
- **Data da última decisão:** 2026-08-26

> 💠 **ESCOPO CANÔNICO.** Runtime físico: `relics-1.21.1-0.12.8.jar`, mod id `relics`, versão `0.12.8`, NeoForge 1.21.1. Relics é um sistema de acessórios/relics com habilidades e progressão próprias, loot configurável e integração com Curios. A build 0.12.8 é Beta oficial; isso é maturidade publicada, não evidência automática de incompatibilidade.

## 1. Identidade e papel
- **Mod:** Relics.
- **JAR:** `relics-1.21.1-0.12.8.jar`.
- **Mod id:** `relics`.
- **Versão instalada:** `0.12.8`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Canal oficial:** Beta.
- **Ambiente publicado:** Client & Server.
- **SHA-1 físico:** `1fe7d57ebfa56ebd0aeecfed01075f8b55b94ef7`.
- **Mixin config físico:** `relics.mixins.json`.

## 2. Papel no modpack
Relics adiciona acessórios únicos com habilidades e progressão individual, distribuídos por loot/geração configurável. No pack ele também funciona como **framework/provider** para a família de addons Reliquified instalada logo após esta entrada.

A página deve ser tratada como referência de ownership para XP de relic, levels/ranks, abilities e targeting/configuração do ecossistema Relics.

## 3. Dependências confirmadas
A publicação oficial declara:
- **Curios API** — required;
- **ShatterLib | OctoLib** — required como alternativa de biblioteca;
- **Sophisticated Backpacks** — optional.

No pack atual estão presentes Curios `9.5.1`, OctoLib `0.6.2` e Sophisticated Backpacks `3.26.3`. Portanto a rota de dependência via OctoLib está satisfeita fisicamente.

## 4. Autoridade / ownership
- **Relics:** relic definitions, progression/experience, ability state, target rules, loot/config do próprio ecossistema.
- **Curios:** slot/equip lifecycle e container/accessory plumbing.
- **FTB Teams:** quando integrado, fornece contexto de equipe; não se torna authority da relic.
- **Addons Reliquified:** possuem seus relics temáticos e bridges; não substituem o framework Relics.
- **Sophisticated Backpacks:** continua authority do próprio armazenamento/upgrades; qualquer interação de relic com backpack deve respeitar esse ownership.

## 5. Conteúdo e registries — escopo confirmado
A release 0.12.8 adiciona explicitamente a relic **Shield of Retaliation** e altera sistemas de targeting/configuration, estatísticas de XP e integrações.

O source público da linha 1.21 — não um pin comprovadamente idêntico ao binário 0.12.8 — mostra o projeto inicializando registries/subsistemas para itens, block entities/tiles, blocks, sounds, badges, entities, effects, commands, particles, loot codecs, creative tabs, data components e relic containers. Essa evidência é usada para mapear arquitetura da linha, **não** para afirmar que cada entrada do branch é exatamente igual ao JAR instalado.

## 6. Progressão e experiência
Relics possui progressão própria de relics. A 0.12.8 adicionou uma estatística de **relic experience gained** e otimizou o cache de relic data, corrigindo memory leaks relacionados.

XP/level/rank devem permanecer server-authoritative. Equip/unequip ou relog não podem reaplicar XP, duplicar modifiers ou resetar cooldown/estado de forma incorreta.

## 7. Targeting configurável
A 0.12.8 adicionou configuração dos **targets que uma relic pode afetar**. Isso cria uma fronteira de segurança importante com aliados, villagers, pets, membros de equipe e entidades neutras.

Uma issue upstream aberta para 0.12.8 relata que **Jellyfish Necklace / Electric Discharge** pode atingir villagers apesar de configurações de target. Isso é risco upstream reportado, não reprodução local.

## 8. Loot e descoberta
A documentação oficial posiciona relics como loot apropriado a exploração/dungeons e oferece configuração de generation/chances/characteristics. A existência da API de loot não implica que todos os relics tenham a mesma origem ou chance.

Addons Reliquified podem inserir relics em estruturas/biomas de seus providers, portanto a origem final de loot deve ser testada pelo conteúdo específico.

## 9. FTB Teams
A versão 0.12.8 adicionou integração com **FTB Teams**. O pack possui FTB Teams `2101.1.11`. Essa integração é relevante para identificação de aliados/ownership/targets, mas não autoriza presumir a regra exata de cada relic sem config/runtime.

## 10. Cache e memória
O changelog 0.12.8 cita otimização do relic data cache e correção de memory leaks relacionados. Regression gates:
- equip/unequip repetido;
- login/logout;
- troca de dimensão;
- descarte de player/entity;
- restart de servidor;
- long session com várias relics.

Cache stale não pode reter player/level antigo nem recriar modifiers duplicados.

## 11. Client / Server
Relics é Client & Server. Gameplay, XP, targeting e ability state devem ser validados no servidor; renderer, tooltips, particles e outros feedbacks podem ser client-facing.

Existe um PR upstream posterior à 0.12.8 propondo mover um `appendHoverText` mixin para classe client-only para evitar crash de dedicated server. Isso é **sinal de risco upstream pós-release**, não prova de que o pack atual falha; dedicated server boot é teste obrigatório.

## 12. Lifecycle crítico
Validar:
- acquire/loot de relic;
- equip/unequip em Curios;
- login/relogin;
- death/respawn;
- dimension change;
- XP gain e level/rank progression;
- cooldown start/end;
- team membership change;
- world/server restart;
- config/datapack reload quando aplicável;
- remoção de relic enquanto ability está ativa.

## 13. Multiplayer e idempotência
Para cada evento funcional deve existir uma única aplicação do efeito/XP. Em multiplayer, owner/caster/target precisam ser identificados corretamente e sincronizados. Addons não devem recalcular progressão em paralelo com Relics.

Um jogador desconectando durante cooldown/ability não deve deixar state órfão que afete outro UUID.

## 14. Integrações concretas na modlist
- **Curios 9.5.1:** equip/slot provider obrigatório.
- **OctoLib 0.6.2:** rota de biblioteca requerida presente.
- **FTB Teams 2101.1.11:** integração adicionada na 0.12.8.
- **Sophisticated Backpacks 3.26.3:** integração opcional relevante no pack.
- **Artifacts 13.2.5:** provider de acessórios adicional presente; aumenta a superfície de sobreposição de slots/efeitos, sem substituir Relics.
- **Reliquified Ars Nouveau 0.8.1.**
- **Reliquified Artifacts 1.0.8.**
- **Reliquified Iron's Spells 'n Spellbooks 0.2.7.**
- **Reliquified L_Ender's Cataclysm 0.1.1 + fix 1.0.2.**

Esses addons aumentam a superfície de regressão quando Relics atualiza.

## 15. Delta confirmado da 0.12.8
- nova relic **Shield of Retaliation**;
- targets configuráveis por relic;
- integração FTB Teams;
- estatística de relic XP ganho;
- cache de relic data otimizado e memory leaks corrigidos;
- atualização da fog da **Ghostly Mantle**;
- atualização do sky da **Midnight Mantle**;
- remoção de screen shake da **Springy Boot**.

Esses são regression gates diretamente vinculados à build instalada.

## 16. Riscos técnicos
1. **API drift:** quebra dos addons Reliquified após update.
2. **Duplicate modifiers/abilities:** Curios lifecycle processado mais de uma vez.
3. **XP overflow:** issue upstream relata Experience Disperser parando de evoluir quando estatística distribuída ultrapassa o limite de inteiro 32-bit.
4. **Target filtering:** issue upstream da Jellyfish Necklace/villagers.
5. **Cache stale/memory retention:** área explicitamente corrigida na 0.12.8.
6. **Dedicated-server classloading:** risco indicado por PR upstream posterior.
7. **Power stacking:** Relics + Artifacts + addons + outros acessórios do pack.
8. **Loot duplication:** múltiplos injectors adicionando a mesma recompensa.
9. **State migration:** XP/rank/cooldown ao trocar de versão/framework.

## 17. Matriz de testes
- [ ] Dedicated server inicia com Relics 0.12.8 + Curios + OctoLib.
- [ ] Relic equipada aplica modifier/ability uma única vez.
- [ ] Unequip remove state/modifier sem residue.
- [ ] XP e level/rank persistem após relog/restart.
- [ ] Death/respawn não duplica XP/modifiers.
- [ ] Dimension change mantém owner/state correto.
- [ ] Shield of Retaliation funciona sem double-trigger.
- [ ] Target rules respeitam aliados/villagers/pets conforme configuração usada.
- [ ] FTB Teams não causa friendly-fire indevido nem bloqueia target válido.
- [ ] Sessão longa não demonstra crescimento anômalo relacionado ao relic data cache.
- [ ] Addons Reliquified carregam e suas relics progridem sob o mesmo provider.
- [ ] Experience Disperser é stress-tested para overflow em ambiente controlado.
- [ ] Sophisticated Backpacks interaction não duplica pickup/XP.

Nenhum teste foi marcado como aprovado nesta auditoria documental.

## 18. Evidências e limites
- Modlist física: JAR, mod id, versão, mixin e versões das dependências/integradores presentes.
- Reauditoria física de 16/09/2026: runtime `0.12.8` e SHA-1 `1fe7d57ebfa56ebd0aeecfed01075f8b55b94ef7` confirmados.
- Release oficial 0.12.8: canal, ambiente e changelog exato.
- A 0.12.8 continua sendo a build 1.21.1 mais recente identificada na reauditoria.
- Dependências oficiais: Curios API, ShatterLib/OctoLib, Sophisticated Backpacks optional.
- GitHub público da linha 1.21: arquitetura geral de registries/subsistemas, sem tratá-lo como source pin exato do JAR.
- Issues/PR upstream: riscos conhecidos, explicitamente marcados como **não reproduzidos localmente**.
- **Limite:** não foi enumerada cada relic do mod nem cada config entry; isso exigiria source/JAR audit pinning adicional e não é necessário para inventar conteúdo.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Relics
- **Último candidato 1.21.1 / NeoForge localizado:** **0.12.9 (Beta, 18/10)**
- **Estado:** **BLOQUEADO COMO BETA**
- **Gate de promoção:** Avaliar relic abilities, Curios slots, sync/cooldowns, loot/persistence e compats antes de considerar promoção.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/relics-mod

## Lote 21–30 — histórico 0.12.8 → 0.12.9 (22/10/2026)

**Versão física:** Relics 0.12.8 NeoForge 1.21.1. **Último arquivo publicado:** `relics-1.21.1-0.12.9.jar`, **Beta 18/10/2026** (file 9241566); 0.12.8 também é classificada Beta no CurseForge (file 8158315). Não declarar que 0.12.8 é Release estável.

| Versão | Mudanças efetivamente declaradas |
|---|---|
| 0.12.8 (baseline já instalado) | Shield of Retaliation introduzido; targeting configurável, integração FTB Teams, estatística de experiência, otimizações do cache de Relics e design visual de Ghostly/Midnight Mantle. |
| 0.12.9 (Beta, não instalada) | Nova **mimification do Shield of Retaliation**; evita spam de console quando tecla de habilidades não é vinculada; **possíveis** fixes dos crashes com Glitchy Mantle shader e entidade Falling Star. O upstream usa “potentially”; não transformar em fix garantido. |

**Regressões condicionais:** addons Reliquified, progressão/XP persistente, skills e botões sem keybind, integrações FTB Teams e Curios, Shield of Retaliation, shader/Glitchy Mantle em GPU e Falling Star no servidor, save/restart e sync multiplayer. **Histórico de release encerrado até a Beta 0.12.9; promoção física Beta bloqueada** e sem QA real.

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9241566 ; https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/8158315 .

## 20. Auditoria incremental 0.12.8 → 0.12.11 (17/11/2026)

**Baseline físico preservado:** posição #474, `relics-1.21.1-0.12.8.jar`, mod id `relics`, runtime `0.12.8`, SHA-1 `1fe7d57ebfa56ebd0aeecfed01075f8b55b94ef7`. Projeto oficial [Relics, CurseForge **445274**](https://www.curseforge.com/minecraft/mc-mods/relics-mod), autor **SSKirillSS**; categorias oficiais **Adventure and RPG + Armor, Tools, and Weapons + Cosmetic + Magic + Ores and Resources**, pasta já correspondente. **Candidato NeoForge Minecraft 1.21.1 = Beta 0.12.11, não instalado.** O baseline 0.12.8 também é Beta, e o status Beta sozinho não prova defeito/segurança da migração.

| Arquivo específico (todos NeoForge 1.21.1, canal Beta) | Data | Delta publicado oficialmente e impacto | Fonte |
|---|---|---|---|
| **0.12.9** | 18/10/2026 | Nova **mimification do Shield of Retaliation**; corrige spam do console quando keybind de habilidades está desativado; possíveis correções de crash com shader da **Glitchy Mantle** e entidade **Falling Star**. O autor usa “potentially” para os últimos dois: correções não garantidas. Esta versão já estava parcialmente auditada no dossier. | [CurseForge 9241566](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9241566) |
| **0.12.10** | 24/10/2026 | Corrige interação com relics na **UI do inventário criativo** e crash ao tirar do inventário uma relic sob inspeção; melhora seleção de alvos (incluindo villagers); otimiza **compatibilidade Sophisticated Backpacks**; corrige efeitos client-side de Glitchy Mantle, Jellyfish Necklace, Leafy Mantle e Ring of the Seven Deadly Sins; possível correção da distribuição de XP do **Experience Disperser**; correção de crash de partículas de **Roller Skate**, compatibilidade com mods similares a **Stellara** e crash em dedicated server por `appendHoverText`. Inclui traduções pt_br, zh_cn e ja_jp. **Relevante** para estabilidade do cliente/servidor, UI e os itens já instalados. | [CurseForge 9304148](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9304148) |
| **0.12.11** | 27/10/2026 | Novas animações na **research UI**, partículas e animações de molduras customizadas de tooltip; corrige FPS baixo nessa UI em alguns monitores/PCs devido ao **fog shader**, além de FPS baixo ao acumular grande quantidade de XP. Atualização da tradução zh_cn. O changelog exato **não** anuncia alterações adicionais de ability/progressão. | [CurseForge 9339150](https://www.curseforge.com/minecraft/mc-mods/relics-mod/files/9339150) |

**Cadeia completa de publicações 1.21.1/NeoForge após 0.12.8:** `0.12.9 → 0.12.10 → 0.12.11`. Todas conferidas com as notas dos **três arquivos específicos do CurseForge**, sem transportar changelog de outras versões. Mudanças de UI/research, FPS e crash são documentais relevantes, mas não equivalem a benchmark/QA executados nesta instância.

**Integrações e risco especial do pack:** Sophisticated Backpacks `3.26.3`, Curios `9.5.1`, OctoLib `0.6.2`, FTB Teams e addons **Reliquified** estão presentes. Há também a build de **More Relics 1.7.7-forRelics-0.12.8-1.0**, explicitamente direcionada ao Relics **0.12.8**: essa compatibilidade comprovada do binário instalado **não pode ser presumida após subir Relics para 0.12.11**. Necessária validação conjunta do More Relics, dos addons e da persistência/save migration antes de qualquer promoção física.

**QA ainda não executada:** backup de save, startup NeoForge cliente e dedicated server, abertura e saída da research/creative UI, GPU/fog shader, Experience Disperser, XP alto, Relics/Cu​rios equip/unequip, keybind ausente, Roller Skate, Glitchy/Falling Star, cache de Sophisticated Backpacks, multiplayer, progressão, logout/restart e classes/ABI dos addons. Nenhum JAR mudou.

**Conclusão documental:** todas as releases posteriores ao baseline até **Beta 0.12.11** foram auditadas, mantendo o dossier e JAR **0.12.8**. **A atualização física permanece bloqueada** até homologar addons e saves. O encerramento documental não atesta que o upgrade é seguro.

# Enhanced AI — 4.3.6.0

## Propriedades vigentes — 01/12/2026

- **Mod:** Enhanced AI
- **Arquivo JAR instalado (declarado):** `enhancedai-4.3.6.0.jar`.
- **Versão instalada declarada:** `4.3.6.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #252 (preservada).
- **Categoria CurseForge / pasta:** Mobs.
- **Atualização/Status:** `4.3.4.0` → `4.3.6.0`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local e metadata não reinspecionados.
- **Estado da pesquisa:** publicações e deltas verificáveis documentados, limitações de origem e granularidade explicitadas abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** InsaneLib >=2.5.0.0-alpha era requisito publicado na linha anterior; índice #331 2.4.33.0. Novo range não verificado, pendência de sincronização documental; MPR/Explosion Tweaks condicionais.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9944297
- **Procedência:** declaração do usuário, fontes oficiais e evidências qualificadas abaixo; sem novo hash de instalação.

## Auditoria incremental e contrato vigente

Três releases posteriores, catalogadas oficialmente para NeoForge 1.21.1. [4.3.5.0](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9916450), 29/11: só 30% dos mobs fazem lunge; integração MPR adiciona chance de 5% de zombies mineradores ao ar livre na lua cheia. [4.3.5.1](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9933379), 30/11: adapta integração Explosion Overhaul ao nome Explosion Tweaks. **4.3.6.0**, 01/12: aldeões e wandering traders não quebram veículos; aumenta default do atraso de salto de slimes; animais em fuga não interrompem fuga por comida/reprodução/wander; mineradores param quando o bloco muda; evita fugir de fontes de explosão já extintas; corrige projéteis de fisher/web thrower/witch com alvo vertical; mobs carregando outros mobs atualizam alvo; drowning targets impede dismount do jogador (espectadores sempre podem sair); respeita exclusões de AI por spawn types/tags em targeting, portas, slime jump delay e Slow Falling de witches; magma cube lava speed respeita tag; evita scan de mobs no BreakAnger quando bloco fora da lista. [Changelog oficial pinado](https://github.com/Insane96/EnhancedAI/blob/866013560c20f19f86108a50c3df36c79538a454/changelog.md) recupera notas .1/.0 mesmo com fichas CF individuais inacessíveis. [PR 283](https://github.com/Insane96/EnhancedAI/pull/283) também registra prevenção de goals duplicados em reload. JAR e release 4.3.6.0 confirmados por catálogo oficial e resultado individual indexado; metadata binária não lida. QA de difficulty, pathfinding, exclusões, projéteis, mounts, explosões, villagers, proteção de construção e MSPT.

## Histórico documental preservado

> O material abaixo representa snapshots e auditorias anteriores. Afirmações de instalação, status, dependências, mecânicas e gates antigos são históricas; prevalecem as propriedades e alterações vigentes acima. Não equivale a QA da versão nova.

# Enhanced AI — 4.3.4.0

## Propriedades vigentes — 27/11/2026

- **Mod:** Enhanced AI
- **Arquivo JAR instalado (declarado):** `enhancedai-4.3.4.0.jar`
- **Versão instalada declarada:** `4.3.4.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #252 (preservada).
- **Categoria CurseForge / pasta:** Mobs.
- **Função:** Módulos configuráveis de IA de mobs, objetivos de combate e comportamentos de animais e aldeões.
- **Atualização/Status:** `4.3.3.0` → `4.3.4.0`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local/metadata não relidos.
- **Estado da pesquisa:** auditoria incremental das publicações identificadas; limites de changelog, metadata e procedência indicados abaixo; sem homologação de runtime.
- **Dependências / compatibilidade / riscos:** InsaneLib >=2.5.0.0-alpha era requisito documentado na linha 4.2.6.0+; índice #331 ainda registra 2.4.33.0. Novo mínimo específico não confirmado; pendência de sincronização da biblioteca, sem impedir a atualização. Configuração COMMON→SERVER histórica. Testar lunge, phantom targeting/capture, comportamento de explosões e integração com Explosion Overhaul se presente, proteção de builds e TPS.
- **Fonte:** [publicação ou catálogo de referência](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9842952).
- **Procedência:** solicitação expressa de atualização, fontes oficiais e, onde explicitado, corroboradores secundários; não atribuir hash/metadata da versão nova sem leitura do binário.

## Auditoria incremental das publicações

- 4.3.3.1 — 23/11, [arquivo 9772559](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9772559), Release: força horizontal do lunge multiplicada por dois para compensar resistência do chão. Não equivale necessariamente a duplicar distância percorrida.
- 4.3.4.0 — 27/11, Release: phantoms procuram jogadores horizontalmente dentro de follow range (vanilla 16 blocos), reduzindo círculos sem ataque; posição de entidades capturadas pode ser configurada para ficar pendurada abaixo ou montada acima; integração Angry/Breaching creepers passa a atuar através de Explosion Overhaul, aumentando knockback e destruição de blocos para Angry e destruição para Breaching. Não atribuir nomes de chaves de configuração não publicados. Cadeia 4.2.3.0→4.3.3.0 preservada nas auditorias anteriores.

## Histórico documental preservado

> Os dados abaixo descrevem o snapshot ou a auditoria na sua data original. Menções a versão física, atual, candidata, bloqueada, não instalada, hashes e requisitos anteriores são históricas; as propriedades vigentes acima prevalecem. A declaração atual não constitui teste de execução.

> **Estado vigente, sincronização documental em 22/11/2026:** versão 4.2.3.0 → **4.3.3.0**. JAR de distribuição identificado: `enhancedai-4.3.3.0.jar`. Instalação declarada pelo usuário; o JAR top-level local e seu metadata não foram relidos. [Publicação de referência](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9740957).
> **Delta auditado:** Auditorias anteriores cobrem 4.2.4.0–4.2.7.2; 4.3.1.0 incorpora Villager Golem Repair, Villager Eat to Heal, Bee Hive Navigation e ajustes de creeper; 4.3.2.0 Beta adiciona lunge e Grabbing Phantoms; 4.3.3.0 adiciona Stay Near Dismount para equinos/llamas e corrige classificações em MPR. Não há JAR público separado de 4.3.0.0 no intervalo identificado.
> **Dependências/risco:** InsaneLib >=2.5.0.0-alpha informada na linha 4.2.6.0+; snapshot histórico 2.4.33.0. Dependência aguardando sincronização documental em lote posterior, não impedimento desta atualização. Configurações COMMON migradas para SERVER; necessário reconciliar antes de testes. Novos goals/AI, mob tags, configuração e multiplayer exigem QA; não foi realizado.
> **Limite das evidências:** documentos históricos abaixo descrevem o snapshot físico de setembro de 2026. Os estados antigos não substituem a versão declarada vigente; sem testes de runtime, multiplayer, saves ou compatibilidade. O detalhamento das versões intermediárias consta das seções históricas de auditoria abaixo.


> **Snapshot físico histórico — 24/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#252**: JAR `enhancedai-4.2.3.0.jar`, mod id `enhancedai`, runtime `4.2.3.0`, SHA-1 `763e60f869129a37cb7659e1a25bd3f50f6bd9ea`.

## Propriedades do registro

- **Mod:** Enhanced AI
- **Arquivo JAR instalado (declarado pelo usuário):** `enhancedai-4.3.3.0.jar` ([fonte](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9740957)).
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `4.3.3.0` (versão anterior `4.2.3.0`; novo metadata não extraído).
- **Categoria:** Mobs, RPG
- **Função:** Reformula e amplia comportamentos de IA de mobs, sobretudo hostis vanilla, com módulos configuráveis de perseguição, combate, anti-cheese, breaching/mining/sniping e outras respostas ao ambiente.
- **Dependências:** InsaneLib >=2.5.0.0-alpha informada na linha 4.2.6.0+; snapshot histórico 2.4.33.0. Dependência aguardando sincronização documental em lote posterior, não impedimento desta atualização. Configurações COMMON migradas para SERVER; necessário reconciliar antes de testes.
- **Estado no pack:** `4.3.3.0` declarado instalado pelo usuário em 22/11/2026; inventário GitHub sincronizado, sem inspeção local.
- **Estado da pesquisa:** versão-alvo oficialmente identificada e cadeia intermediária documentada nas auditorias do dossier; ressalvas de changelog, artefato e QA descritas acima.
- **Compatibilidade/Riscos:** Novos goals/AI, mob tags, configuração e multiplayer exigem QA; não foi realizado. Requisitos globais do pack pendentes de sincronização documental; sem QA.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/enhanced-ai
- **Procedência:** posição #252 do snapshot físico histórico; declaração de instalação do usuário e publicação [upstream](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9740957). Nenhum hash/metadata novo local coletado.
- **Observações vigentes:** JAR oficial `enhancedai-4.3.3.0.jar`; Novos goals/AI, mob tags, configuração e multiplayer exigem QA; não foi realizado. Snapshot anterior é histórico.
- **Atualização/Status:** 22/11/2026 — `4.2.3.0` → `4.3.3.0` por declaração do usuário. Auditorias anteriores cobrem 4.2.4.0–4.2.7.2; 4.3.1.0 incorpora Villager Golem Repair, Villager Eat to Heal, Bee Hive Navigation e ajustes de creeper; 4.3.2.0 Beta adiciona lunge e Grabbing Phantoms; 4.3.3.0 adiciona Stay Near Dismount para equinos/llamas e corrige classificações em MPR. Não há JAR público separado de 4.3.0.0 no intervalo identificado.
- **Decisão:** Sem decisão
- **Sobreposição:** Enhanced AI muda comportamento/IA; AI-Improvements reduz custo de processamento de IA. Epic Fight pode patchar entidades/combate. Essas superfícies se cruzam, mas não são equivalentes; validar ownership de goals e combat state.
- **Data da última decisão:** 2026-08-30

# Dossiê operacional — padrão Alex's Mobs
> **Runtime físico confirmado:** `enhancedai-4.2.3.0.jar` · mod id `enhancedai` · versão `4.2.3.0` · NeoForge 1.21.1. **InsaneLib 2.4.33.0** está presente. O changelog oficial específico da build física 4.2.3.0 foi revalidado em 12/09/2026 e é separado abaixo do feature set geral do projeto.
## 1. Papel no modpack
Enhanced AI modifica a lógica comportamental de mobs para torná-los menos previsíveis e mais difíceis de explorar com estratégias simples. O projeto descreve o objetivo por exemplos como **Creepers breaching, Zombies mining e Skeletons sniping**, além de vários módulos configuráveis de reação/combate.
## 2. Authority / ownership
- **Minecraft/entity provider:** entidade, atributos-base, navigation e goals originais.
- **Enhanced AI:** goals/adaptações comportamentais que injeta e seus critérios/configuração.
- **Epic Fight:** combat/animation/entity-patch state quando um mob é patchado por esse framework.
- **AI-Improvements:** otimização de processamento; não define a dificuldade comportamental do Enhanced AI.
Não duplicar um mesmo goal/ataque em KubeJS ou mod próprio apenas porque o comportamento visual parece semelhante.
## 3. Escopo documentado
A documentação pública da linha atual lista módulos/áreas como:
- Anti-Cheese;
- Explosion Avoidance;
- Break Anger;
- Fishers;
- Custom Mob Fleeing;
- Pearlers;
- Biters;
- Item Disruption;
- Melee Attacking;
- Spawning;
- além das assinaturas de breaching/mining/sniping citadas pelo projeto.
Esses nomes representam superfícies configuráveis do projeto. Esta ficha não inventa valores, chances, ranges ou entidades específicas não confirmadas para 4.2.3.0.
Na build física **4.2.3.0**, o changelog oficial confirma especificamente quatro deltas: mobs podem pathfind livremente sobre rails mesmo sem já estarem sobre um rail; Miner mobs podem minerar usando main hand e off-hand por meio da data key `offhand`, cujo default documentado é `true`; Pearler AI volta a ser aplicada mesmo quando a entidade não está equipando pearls; e Fisher AI deixa de encerrar quando perde line of sight do alvo. Esses quatro pontos são regression gates da build instalada, não extrapolações de versões anteriores.
## 4. Vanilla vs modded mobs
A documentação atual informa que, desde a linha v3, o foco padrão é **mobs vanilla**. Entidades modded podem ser incluídas em features relevantes por **Entity Type Tags**, conforme a documentação do projeto.
Consequência operacional: presença de Alex's Mobs, Cataclysm ou outro mob mod não prova que todo mob desses projetos recebe Enhanced AI. A tag/config efetiva é a autoridade.
## 5. Configuração
O projeto é fortemente configurável e apresenta o preset padrão como um aumento moderado de dificuldade, podendo ser ajustado para mais ou menos agressividade.
Antes de balancear o pack, auditar o arquivo de configuração gerado pela build física; não assumir defaults de uma versão anterior. Mudanças de config alteram gameplay e devem ser tratadas como decisão de pack.
## 6. Entity Type Tags
Tags de entity type são a superfície apropriada para opt-in/eligibility de mobs modded quando suportado por cada feature. Isso reduz a necessidade de hardcode por mod id.
Ao customizar, usar ResourceLocations reais e testar `/reload`/restart conforme o mecanismo de dados da build; uma tag malformada pode simplesmente deixar uma integração inativa sem crash evidente.
## 7. Perseguição e anti-cheese
O objetivo do mod inclui reduzir estratégias em que o jogador explora limitações previsíveis da IA. Isso pode mudar navigation, seleção de alvo e resposta ao ambiente.
Não confundir melhora de perseguição com aumento de atributos: velocidade, dano ou alcance devem ser atribuídos apenas quando o módulo/config correspondente realmente o fizer.
## 8. Interação com ambiente
Features como breaching/mining implicam que certos mobs podem responder a obstáculos de forma diferente do vanilla. Em um modpack com construções complexas, claims e máquinas, isso precisa de QA de proteção de blocos e de pathfinding.
Não afirmar que qualquer bloco modded é quebrável sem teste/config/tag correspondente.
## 9. Combate e Epic Fight
Epic Fight 21.17.3.1 está presente e pode substituir/patchar a camada de combate/animação de entidades. Enhanced AI e Epic Fight podem coexistir em níveis diferentes: um decide intenção/goal, o outro pode decidir moveset/combat patch.
O risco é dois providers tentarem controlar o mesmo ataque, target ou movement state. Testar mobs vanilla e mobs explicitamente patchados pelo Epic Fight.
## 10. AI-Improvements
`AI-Improvements 0.5.3` também está instalado. Seu papel é reduzir trabalho/custo de IA, enquanto Enhanced AI adiciona/expande comportamento. Não são duplicatas.
Regressão de performance deve medir TPS/CPU com os dois ativos, porque mais goals podem compensar parte do ganho de otimização.
## 11. Client / Server
Decisões de target, movement, block interaction, ataques e spawn são **server-authoritative**. Cliente renderiza o resultado e não deve decidir se um goal pode executar.
Dedicated server é o cenário de referência para validar compatibilidade; efeitos puramente visuais não devem ser usados como prova de execução da AI.
## 12. Lifecycle
Validar:
- spawn/despawn;
- aquisição/perda de alvo;
- chunk unload/reload;
- server restart;
- dimension change/portal quando aplicável;
- alteração de dificuldade;
- datapack/tag reload quando suportado;
- mudança de config;
- entidade entrar/sair de combate Epic Fight;
- mob persistente após relog dos jogadores.
## 13. Multiplayer
Com vários jogadores, target switching e pathfinding precisam convergir no servidor. Um mob não deve executar duas ações equivalentes por cada observador/client.
Testar dois jogadores atraindo o mesmo mob, logout do alvo, distância extrema e retorno ao chunk.
## 14. Riscos
1. goal duplicado com outro AI/combat mod;
2. pathfinding excessivo aumentar CPU;
3. mob modded incluído por tag sem suportar o comportamento esperado;
4. block breaking/mining afetar construção modded indevidamente;
5. target stale após logout/dimension change;
6. Epic Fight e Enhanced AI disputarem ataque/movement state;
7. AI-Improvements alterar timing e expor race/regressão;
8. config antiga ser reutilizada com semântica diferente;
9. spawn/behavior module ampliar dificuldade além do planejado;
10. regressão específica de 4.2.3.0 em rail pathfinding, off-hand mining, Pearler eligibility ou Fisher line-of-sight.
## 15. Matriz de testes
1. Dedicated server boot com InsaneLib 2.4.33.0.
2. Zombies, Creepers e Skeletons em obstáculos/combate controlado.
3. Anti-cheese em arena reproduzível.
4. Dois jogadores alternando aggro.
5. Logout do alvo durante perseguição.
6. Chunk unload/reload com mob persistente.
7. Mob vanilla patchado pelo Epic Fight.
8. Mob modded somente após opt-in explícito por tag/config.
9. Testar bloco vanilla e bloco modded diante de features de interação ambiental.
10. Medir TPS/CPU com Enhanced AI + AI-Improvements.
11. Restart e revalidação de config/tags.
12. Atualização futura de Enhanced AI em instância de teste antes de promover ao pack.
**Esta catalogação não afirma que esses testes foram executados.**
## 16. Evidências
- modlist física atual: JAR/mod id/versão 4.2.3.0, InsaneLib 2.4.33.0, AI-Improvements 0.5.3 e Epic Fight 21.17.3.1;
- CurseForge oficial da 4.2.3.0: rail pathfinding, off-hand mining via `offhand`, Pearler AI e Fisher line-of-sight;
- CurseForge/GitHub oficiais do Enhanced AI: objetivo, feature set e configuração;
- wiki/projeto: foco vanilla desde v3 e opt-in de mobs modded via Entity Type Tags.
> **Boundary canônico:** Enhanced AI é authority apenas dos **comportamentos que injeta**. O entity provider mantém a entidade-base e Epic Fight mantém seu próprio combat framework quando aplicável.

## 17. Atualização upstream 4.2.4.0 — não instalada

A autoridade física continua em **Enhanced AI 4.2.3.0**. O CurseForge oficial publica **4.2.4.0** para NeoForge 1.21.1 em 22/09/2026, sem release intermediária 1.21.1 entre 4.2.3.0 e 4.2.4.0.

### Deltas oficiais
- corrige **Blow up on death** que não funcionava corretamente (issue #250);
- no **MPR Data Pack**, chance de mobs equiparem armor — tentativa de full set e chance por peça — passa a escalar com profundidade até **+20%** no fundo do mundo, substituindo o bônus fixo abaixo de light level 12;
- bônus de full moon para essa chance sobe de **+10% para +20%**;
- a mesma escala de profundidade e lua cheia passa a valer para chance de equipment (weapons/tools/armor) vir **enchanted**;
- Iron e Diamond armor ficam relativamente mais prováveis que materiais fracos no subterrâneo ou full moon;
- Enderman deixa de teleportar targets para além do próprio **follow range**;
- corrige Fisher mobs que deixavam de atacar e passavam a ignorar line of sight;
- corrige **Better Drowning Swimming Up** que não fazia o mob nadar para cima.

### Impacto para o pack
As alterações do MPR Data Pack mudam a curva efetiva de dificuldade por profundidade e ciclo lunar; isso precisa ser tratado como mudança de balanceamento, não apenas bugfix. Os fixes de Fisher/Enderman/drowning tocam targeting/navigation e podem cruzar Epic Fight, mob patches e otimizações de IA presentes no pack.

### Gate de promoção 4.2.3.0 → 4.2.4.0
- [ ] Blow up on death dispara exatamente uma vez e não duplica damage/explosion hooks.
- [ ] Equipment chance é amostrada em superfície, profundidades intermediárias e fundo do mundo.
- [ ] Full moon aplica o bônus esperado sem double-count com depth scaling.
- [ ] Enchantment chance segue a mesma regra documentada.
- [ ] Iron/Diamond distribution é comparada em cenário underground/full moon.
- [ ] Enderman não move target além do follow range e não deixa target/navigation stale.
- [ ] Fisher mobs respeitam line of sight e retomam/cessam ataque corretamente.
- [ ] Better Drowning Swimming Up produz deslocamento vertical correto.
- [ ] Epic Fight + Enhanced AI não duplicam attack/target state nos mobs afetados.
- [ ] TPS/CPU é comparado com AI-Improvements durante cenário multi-mob.

Fonte upstream: CurseForge Enhanced AI 4.2.4.0, file ID 8946964, NeoForge 1.21.1. Nenhum teste acima foi executado nesta atualização documental.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Enhanced AI
- **Último candidato 1.21.1 / NeoForge localizado:** **4.2.4.0 (NeoForge 1.21.1)**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Validar blow-up-on-death, equipment/enchant scaling por profundidade/lua, Enderman follow range, Fisher LOS, drowning swim-up, interação com Epic Fight/AI-Improvements e performance server-side.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/enhanced-ai

## Auditoria completa de releases 4.2.3.0 → 4.2.5.0 — 23/10/2026

**Baseline top-level preservada:** `enhancedai-4.2.3.0.jar`, posição física #252, NeoForge 1.21.1. O CurseForge oficial **Enhanced AI** (projeto **515276**, Insane96) publica **exatamente duas releases posteriores dessa linha**: **4.2.4.0, 22/09/2026, file 8946964** e **4.2.5.0, 20/10/2026, file 9271399**, ambas Release para **NeoForge 1.21.1**. A versão 4.2.5.0 substitui o candidato incompleto 4.2.4.0 do índice anterior.

### 4.2.4.0 — 22/09/2026
O changelog da publicação exata foi anteriormente discriminado na seção 17 deste dossier: corrige Blow up on Death, Enderman follow range, Fisher line of sight/attack e Better Drowning Swimming Up. Ajusta **MPR Data Pack** (chance de armor/equipment e enchantment escalando com profundidade até +20%, bônus de lua cheia +20%, materiais iron/diamond relativamente mais favorecidos subterrâneo/lua cheia). Fonte: https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/8946964 .

### 4.2.5.0 — 20/10/2026
A página de release **`enhancedai-4.2.5.0.jar`** contém um extenso changelog cujo primeiro cabeçalho interno está escrito **`2.4.5.0`**; isso é **erro tipográfico no texto do changelog**, não um artefato `2.4.5.0` instalado. Filename/loader/file ID explícitos identificam a versão correta **4.2.5.0**.

Mudanças relevantes do changelog do autor, separadas por subsistemas:

- **Healing:** a feature anteriormente limitada ao Snow Golem foi ampliada para **Healed by Snowballs**, potencialmente elegendo outras entidades conforme regra/config.
- **Shielding:** chance de block agora respeita direção frontal, comportamento de vanilla shields, também projectiles/explosions, exceto piercing arrows. Fix offhand substituído indevidamente (por exemplo, pickaxe de miner); hurt shields devem aplicar enchants/propriedades relevantes do portador.
- **Skeleton AI:** evita wandering durante shooting; prioridade do goal de shoot comparável a vanilla (sol/locos como wolves podem interromper ataque); modded bows voltam a funcionar.
- **Targeting:** Better Hurt by Target preserva ordem de prioridades e timing de retaliation; Creepers/Endermen retaliam apropriadamente; `Prevent infighting` não aplica probabilidade invertida; animals mantêm `HurtByTargetGoal`. Better Nearby Targeting respeita custom vanilla goals e goals de outros mods (Polar Bears, Witches, Foxes, Bees) em vez de substituí-los; troca de alvo e perda de percepção deixam de apagar alvo novo cedo demais.
- **Teleport to Target:** destino de teleporte, colisão em paredes, não rerrolar chance em reload; entidades temporariamente ocultas reaparecem e não ficam flutuando/unloaded com objetivos suspensos.
- **Riding/Pick Up and Throw:** escolher montaria e sorteio de chance não deve rerrolar a cada load/chunk unload, o que alterava estatísticas em mundos de longa duração.
- **Actual Blindness:** previne crash ao consultar visibilidade sem entidade olhando (ex. End Crystal/Dragon), e corrige multiplicador duplo de follow range e penalty não removida no expiration.
- **Leaders / reinforcements:** chance de reforços passa a usar damage antes da redução por armor/enchant; `Charge per spawn` não inverte e não aplica uma vez apenas.
- **Warden:** taxa de atualização de anger deixa de variar indevidamente quando Darkness Range está habilitado; previne crash com wardens existentes e volta a permitir sonic boom em entidades previamente carregadas.
- **Witches / Dark Art:** potion selection não buffa inimigos indevidamente; ritual é marcado e executado uma vez, mesmo com interrupção/reload; não deixa vilarejos invulneráveis/tags residuais, egg na mão ou particles ausentes.
- **Drowned/Fisher:** dismount de drowned vivo/morto e cancelamento de goals; evita mob sem dano após unload enquanto afogava alguém; limita Sun Resistant time; corrige velocidade excessiva de recolher vara dos Fisher e interrupção inadequada do goal ao iniciar em alcance.
- **Item disruption:** manipula o slot realmente selecionado, não o primeiro item idêntico do inventário, e bloqueia uso do item interrompido.
- **Outros:** Patrol não deixa mobs presos em waypoint impossível; tempos de detecção de mobs presos em Parkour/Spider Destuck e Creeper Breaching corrigidos; Teleport Anti-Cheese não teleporta em alcance melee; Vehicle Anti-Cheese não bloqueia dismount; forced-explosion Creeper deixa de inflar se perde target; breaching Creepers retêm target 15 s sob Mobs > Targeting off (antes 3 s); Angry Creepers data não reaplicada a cada load.

**Fonte primária detalhada:** https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9271399 (ID 9271399, 20/10/2026; confirmar página exata, não título interno com typo). **Categorias oficiais atuais**: somente `Mobs`, em acordo com a pasta física.

**Impactos novos e testes de risco:** (a) regras de Shielding podem afetar balanceamento de Epic Fight, projetéis de outros mods e shields com encantamentos; (b) goals de alvo/retaliation não devem sobrescrever AI de entidades de addons; (c) não rerrolar chance ao reiniciar ou descarregar chunk é relevante para saves longos; (d) Warden/Witch/Ender Dragon/Drowned requerem casos reproduzíveis e verificação de fix em servidor dedicado; (e) MPR balance em 4.2.4.0 altera equipamento de mobs em lua cheia/altitude; (f) comparar TPS, CPU e aggro com AI-Improvements 0.5.3 e Epic Fight 21.17.3.1 do snapshot.

**Conclusão da pesquisa de releases:** `4.2.3.0 → 4.2.4.0 → 4.2.5.0` **revisadas individualmente** com changelogs primários; versão física continua 4.2.3.0 e **não houve testes runtime ou troca de JAR**. A documentação pode sair da fila de pesquisas de atualização; QA/instalação eventual é outra tarefa.

## Auditoria incremental — 18/11/2026 — 4.2.6.0 a 4.2.7.2

Baseline físico histórico #252: `enhancedai-4.2.3.0.jar`; 4.2.4.0 e 4.2.5.0 já examinadas nas seções anteriores. O [projeto CurseForge](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/all) e as notas cumulativas das publicações NeoForge 1.21.1 identificam a sequência abaixo; categoria Mobs permanece a mesma.

- **[4.2.6.0 — 28/10/2026](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9354160):** passa a exigir InsaneLib 2.5.0.0-alpha. Migração importante de configuração COMMON para SERVER: opções das features devem ser transferidas de `enhancedai/common.toml` para `enhancedai/server.toml`, pois retornam aos defaults; somente MPR Data Pack permanece em common.toml por sua ordem de carregamento. Configuração do servidor sincroniza com clientes, pode ter override por mundo em `saves/<world>/serverconfig/` e alterações durante execução são recarregadas e sincronizadas. Requisitos de ferramenta de miners renomeados: NONE → NO_TOOL, CORRECT_TOOL_FOR_REQUIRED → HARVEST, CORRECT_TOOL_FOR_ANY_BLOCK → MATCHING_TOOL; nomes antigos ainda aceitos para mobs existentes/data keys, mas valores antigos em configuração voltam a HARVEST. MATCHING_TOOL permite minerar blocos sem ferramenta específica (vidro/lã), não tenta minerar sem ferramenta e usa a nova tag de blocos `enhancedai:miner/has_correct_tool`, por padrão os grupos minecraft:mineable/*.
- **[4.2.7.0 — 05/11/2026](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9451891):** dobra a chance de shielding, compensando a restrição frontal; adiciona opção `offhand` (default true) ao Miner Mobs, definindo se mina com a mão secundária ou principal; `equipStonePick` fornece ferramenta na mão escolhida.
- **[4.2.7.1 — 06/11/2026](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9481729):** MPR pode equipar zombies com itens de cobre de Insane's Survival Overhaul, quando presente; corrige propagação de pânico entre animais próximos.
- **[4.2.7.2 — 08/11/2026](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9509081):** drop de bandeira de líder reduzido de garantido para 25%, condicionado à morte do líder por jogador. Rever quests/farming que dependam desse drop; não atribuir mudança à build física.

**Bloqueio de promoção física:** último snapshot registra InsaneLib #331 `insanelib-2.4.33.0.jar`, inferior à exigência declarada a partir de 4.2.6.0. Não atualizar Enhanced AI isoladamente. Fazer backup e diff de configs, migrar valores explicitamente, testar overrides de mundo, sincronização e reload, miners/claims/tags, shielding/Epic Fight, MPR e pânico, estatística de drops e TPS. Confirmar manifesto e compatibilidade da biblioteca antes de instalar. Auditoria documental concluída; instalação e testes não executados.

## Auditoria incremental upstream — Enhanced AI 4.3.1.0 → 4.3.2.0-beta → 4.3.3.0 (22/11/2026; não instaladas)

**Físico:** #252 `enhancedai-4.2.3.0.jar`, runtime 4.2.3.0. O dossier já examinou **4.2.4.0–4.2.7.2**, com migração de COMMON para SERVER config e hard dependency **InsaneLib >=2.5.0.0-alpha** a partir de 4.2.6.0. O modpack ainda registra InsaneLib 2.4.33.0; isso é bloqueio de promoção até revalidar todos os requisitos.

A enumeração oficial para **Minecraft 1.21.1 / NeoForge** entre 4.2.7.2 e a nova release compreende as três distribuições abaixo (o upstream traz seção lógica **4.3.0.0** no changelog 4.3.1.0, mas **não publica artefato 4.3.0.0 individual** nesta linha; não inventar arquivo).

### 4.3.1.0 — 19/11/2026, [CurseForge file 9701292](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9701292), Release

O [changelog oficial do arquivo](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9701292) contém **duas seções lógicas**, 4.3.0.0 e 4.3.1.0:

- **4.3.0.0 (changelog incluído na 4.3.1.0):** novos sistemas **Villager Golem Repair** (armorers/toolsmiths/weaponsmiths reparam Iron Golems com menos de 75% da vida, em raio até 16 blocos, regenerando 25 HP, cooldown 2 s; restrições de horário/ameaça) e **Villager Eat to Heal** (villagers abaixo de 75% HP consomem comidas do inventário, cura proporcional à nutrition, 30 s de cooldown). Novas tags `enhancedai:can_repair_golems`, `enhancedai:villager/can_repair_golems`, `enhancedai:villager/repairable_golems`, `enhancedai:villager/eats_to_heal` e `enhancedai:villager/healing_food`. Melhora IA de subir/centralizar em escadas, velocidade/som de climbing, ataque durante escalada e mineração enquanto escala; corrige blacklist de spawn sem efeito.
- **4.3.1.0:** **Bee Hive Navigation**, bees procuram colmeias antes de se perder (regresso após >12 blocos, esquecem ao passar de 48 blocos ou se o chunk estiver descarregado; `wanderHomeDistance`/`hiveForgetDistance` configuráveis), Angry Creepers passam a ter **50% de resistência a knockback**, e o Follow Range Override deixa de alcançar **Villagers e Wandering Traders**. NPCs antigos mantêm o atributo gravado; o autor indica a recuperação via `/execute as @e[type=minecraft:villager] run attribute @s minecraft:generic.follow_range base set 48`, comando a empregar **somente após backup e teste**, pois altera entidades existentes.

### 4.3.2.0-beta — 20/11/2026, [CurseForge file 9723162](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9723162), Beta

- Adiciona **Lunge at Target** em melee mobs que estejam a 3–5 blocos, após telegraph de 8 ticks, com cooldown por dificuldade **8/5/4 s** (Easy/Normal/Hard), exigindo alvo à vista e diferença de altura até 1,5 blocos. Nova tag `enhancedai:mobs/can_lunge`.
- **Grabbing Phantoms**: phantoms carregam entidade atingida, soltando após receber hits, com aplicação de **Slow Falling** 10 s; tag `enhancedai:phantom/grab_targets`.
- Skeleton/Zombie Horses deixam de ser hostis; configs existentes precisam ser migradas (remover `#enhancedai:config/hostile_horses` da lista `custom_hostile.json` ou regenerar o arquivo).
- Mobs com Fire Resistance deixam de entrar em pânico quando pegam fogo.

### 4.3.3.0 — 21/11/2026, [CurseForge file 9740957](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai/files/9740957), Release

- **Stay Near Dismount:** horses, donkeys, mules e llamas domesticados passam a se manter a até **10 blocos** (config `range`) do ponto de desmontagem, voltando se forem deslocados; montar novamente ou usar leash altera o anchor. Nova tag `enhancedai:animal/stay_near_dismount`.
- Na integração **MPR**, mobs aquáticos deixam de satisfazer `enhancedai:in_overworld_cave` enquanto submersos, prevenindo bônus indevidos de vida/follow range em guardians e chance indevida de zombie miner ao nascer em água.
- Os demais eventuais detalhes da mesma publicação precisam ser confirmados pelo changelog integral; estas notas não alegam inspeção do binário nem garantem que não existam outras correções.

**Impacto/QA:** combate de melee (lunges), phantoms transportando players, creepers explosivos, villager repair/eat em colônias e aldeias, bee pathfinding/hives, ambient hostile spawns, InsaneLib, configs migradas, datapack tags, mob targeting de outros mods, multiplayer/servidor e impacto TPS. **Sem atualização física nem validação de gameplay.** Preservar versão documentada instalada 4.2.3.0 e pasta Mobs.

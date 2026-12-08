# Animal Husbandry — 0.7.0 (dossier histórico)

> **DECISÃO VIGENTE — 07/12/2026: ABOLIDO DO PROJETO.** O proprietário determinou a retirada de Animal Husbandry do pack-alvo e das futuras integrações do RPG Skill Tree. A versão 0.7.0 abaixo é o último estado declarado anterior à decisão, não confirmação de presença atual. Não criar perks, receitas, quests, hooks ou dependências nesse namespace. Preservar apenas este dossier e o ordinal histórico #028. A remoção física e a inicialização de uma cópia do mundo não foram verificadas. Itens/blocos específicos, genética e dados persistidos do provider podem ser perdidos ao abrir um save sem ele; não converter ou apagar saves automaticamente. Architectury API permanece fora do escopo da retirada. A decisão não elimina as mecânicas de reprodução vanilla nem o provedor genérico do Compêndio Natural.

> **Estado atual declarado — 22/11/2026:** `0.4.1` → **`0.7.0`**, arquivo `AnimalHusbandry-neoforge-0.7.0.jar`, confirmado na [página da distribuição](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9680754). Nenhuma execução do Minecraft foi realizada.

> **Conteúdo revisado:** Releases 0.4.2 Sickday, 0.5.0 Fluffy Hoppers, 0.6.0 Farmhands e 0.7.0 Pens & Barns auditadas. 0.7.0: troughs conectados compartilham comida/água por pen, classificação Pen/Barn/Open Pasture, risco de monstros em pastos abertos, animais procuram abrigo de chuva/noite e dormem, pisos e densidade afetam conforto e breeding; porcos em lama/água reduzem tempo de gravidez 25%, rabbits em solo macio geram filhotes mais fortes, traits Tenderfoot/All-Terrain, ajustes Escape Artist/Loudmouth/Hardy, páginas Habitat no Ledger, fixes de dehydration, config, carregamento e performance. Config em animalhusbandry.json.


> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#28**: `AnimalHusbandry-neoforge-0.4.1.jar`, mod id `animalhusbandry`, runtime `0.4.1`, SHA-1 `c39e33ab568636a8f814f609eaf0e7848e5fd5ac`.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na exportação:** Instalado — Dossiê completo
- **Autoridade física usada:** `modlist(1).txt` de 22/09/2026 — autoridade física atual
- **Data da exportação:** 2026-09-09

## Reconciliação da hipótese MineColonies — 07/12/2026

A discussão de 25/08/2026 avaliou compatibilidade dos criadores nativos (Cowhand, Shepherd, Swineherd, Chickenherd) com o antigo provider 0.4.0, sobretudo feeding/breeding/butchering e care/genetics. Foi hipótese de teste, não integração certificada. Retirada do provider cancela a hipótese; preservar MineColonies como authority dos jobs nativos. A auditoria complementar do commit main 20fb7919519b21b271b33aaade3ba8efdda2f8b8 examinou os planos Economy V1, Society Adapter, provider matrix, narrativa, dossiês MineColonies/Compatibility/Tweaks/CreateColonies e os pontos de entrada/runtime economy, Battle Mage e proteção Volcanoes. Não encontrou contrato explícito dependente deste provider. O addon Compatibility documenta extra drops dos Animal Herders, sem requisito identificado de Animal Husbandry. Na PR #247 (50a18e8e781af5cd54d15ac744033fcd1d736f38), examinaram-se planos de jobs, requests, economia, stylepacks e cobertura; nenhum vínculo encontrado nesses arquivos. A busca remota de código é incompleta; não declarar auditoria de todas as branches ou arquivos concluída. CI verifica também planos ativos e narrativa. Teste físico dos criadores e dependências reversas permanece pendente.

## Propriedades do banco

- **Mod:** AnimalHusbandry
- **Arquivo JAR instalado (declarado pelo usuário):** `AnimalHusbandry-neoforge-0.7.0.jar`, [CurseForge](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9680754).
- **Versão instalada declarada para Minecraft 1.21.1 / NeoForge:** `0.7.0`; versão anterior `0.4.1` apenas histórica.
- **Estado no pack:** `0.7.0` declarada instalada pelo usuário e sincronizada no GitHub; não houve inspeção do novo JAR local.
- **Estado da pesquisa:** todas as releases posteriores identificadas para NeoForge 1.21.1 foram revisadas no dossier e a distribuição final está identificada; gameplay/servidor não testados.
- **Decisão:** Excluir do escopo ativo (07/12/2026).
- **Categoria:** Mobs, Comida, QoL
- **Função:** Sistema completo de manejo de livestock: domesticação por alimento preferido, happiness, sickness, hunger, dehydration, grooming, Brush, Animal Medicine, Magnifying Glass, Farm Ledger, Feeding Troughs, Fertility Potion, genética hereditária (traits, color, pattern, yield, fertility, growth, constitution), personalities e comportamentos por espécie como truffle hunting de pigs. Não há evidência suficiente nas fontes auditadas para afirmar um sistema separado de gestação por espécie; a ficha anterior foi corrigida para não inventar isso.
- **Dependências:** Architectury API é requisito declarado; o pack instala `architectury-13.0.11-neoforge.jar`. Minecraft 1.21.1 e Java 21 são requisitos upstream.
- **Sobreposição:** Aprofunda os animais de fazenda existentes em vez de adicionar apenas nova fauna. Sobrepõe qualquer mod que altere breeding/genética/necessidades de livestock, mas não é equivalente a grandes mob packs como Alex's Mobs.
- **Compatibilidade/Riscos:** Early Access e state persistente de care/genetics. Riscos: double breeding, AI contention, texture conflict, herd performance, genetics economy, terrain modification e lifecycle. Upstream 0.4.2 transforma sickness em production/economy state, adiciona contagion/recovery/immunity e corrige Fertility Potion pairing.
- **Observações vigentes:** `0.7.0`, artefato oficial `AnimalHusbandry-neoforge-0.7.0.jar`. JAR antigo, hashes e “não instalada” em seções históricas referem-se a snapshots anteriores a esta atualização.
- **Procedência:** posição ordinal do snapshot físico antigo; usuário confirmou atualização para `0.7.0`; distribuição verificada em [CurseForge](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9680754). Não foi calculado SHA nem aberta instalação local.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/animal-husbandry
- **Atualização/Status:** 22/11/2026 — `0.4.1` → `0.7.0`, alterados JAR/versão/filename/índice por declaração do usuário. Releases 0.4.2 Sickday, 0.5.0 Fluffy Hoppers, 0.6.0 Farmhands e 0.7.0 Pens & Barns auditadas. 0.7.0: troughs conectados compartilham comida/água por pen, classificação Pen/Barn/Open Pasture, risco de monstros em pastos abertos, animais procuram abrigo de chuva/noite e dormem, pisos e densidade afetam conforto e breeding; porcos em lama/água reduzem tempo de gravidez 25%, rabbits em solo macio geram filhotes mais fortes, traits Tenderfoot/All-Terrain, ajustes Escape Artist/Loudmouth/Hardy, páginas Habitat no Ledger, fixes de dehydration, config, carregamento e performance. Config em animalhusbandry.json.
- **Histórico da decisão:** 07/12/2026 — retirada determinada pelo proprietário; dossier preservado exclusivamente como histórico.
- **Data da última decisão:** 2026-12-07

> 🔎 **Escopo canônico.** Runtime físico: `AnimalHusbandry-neoforge-0.4.1.jar`, NeoForge 1.21.1/Java 21. O mod está em **Early Access**. Esta ficha usa apenas mecânicas sustentadas pelo publisher; a antiga afirmação genérica de “gestação específica por espécie” foi removida porque as fontes auditadas não a comprovam.

## 1. Objetivo do sistema
Animal Husbandry transforma animais de fazenda passivos em um sistema de criação de longo prazo. O jogador precisa lidar com domesticação, bem-estar, alimentação, água, grooming, sickness e genética, em vez de apenas alimentar dois mobs e esperar o cooldown de reprodução.

O design é voltado a **livestock management** e pode ser configurado para packs survival mais punitivos ou experiências de farming mais leves.

## 2. Domesticação
Animais são domesticados alimentando-os com seu **preferred food**. A domesticação é pré-condição para algumas ferramentas de inspeção e manejo; changelogs antigos corrigiram inclusive uso indevido de Magnifying Glass/Farm Ledger em animais não domesticados.

Não presumir que “tamed” neste mod significa a mesma interface/classe de Wolf/Cat vanilla. Para integração técnica, verificar attachment/component/capability real usado pelo mod.

## 3. Care needs
O sistema documenta os seguintes estados/necessidades:
- **Happiness** — bem-estar geral.
- **Sickness** — condição de doença que exige manejo/cura.
- **Hunger** — necessidade de comida.
- **Dehydration** — necessidade de água.
- **Grooming** — cuidado físico/manutenção.

Esses valores mudam a criação de “farm automática sem atenção” para rotina de cuidado. Qualquer automação custom deve respeitar os valores reais e não simplesmente resetar timers.

## 4. Brush
A **Brush** é ferramenta de cuidado usada para restaurar/aumentar happiness e manter os animais em boa condição. Deve ser considerada em quests/tutorial do sistema, porque é parte do loop básico de manejo, não item cosmético.

## 5. Animal Medicine
**Animal Medicine** trata animals sick. O sistema de sickness deve ser testado com condições de negligência e cura para descobrir frequência, persistência e consequências na build 0.4.1.

## 6. Magnifying Glass
A **Magnifying Glass** mostra genética e care stats de um animal. É ferramenta de inspeção individual, útil para seleção de reprodutores.

A antiga versão 0.1.1 corrigiu acesso em animals não domesticados; portanto testar o gate na versão atual.

## 7. Farm Ledger
O **Farm Ledger** oferece relatório mais detalhado do animal/herd conforme o sistema atual. Serve como interface de gestão, complementando a Magnifying Glass.

Para qualquer overlay externo que mostre genetics/care, evitar duplicar informação se o Ledger já é a UI canônica.

## 8. Feeding Troughs
**Feeding Troughs** armazenam food e water para que animals se alimentem/bebam com menos interação manual. Isso cria uma superfície de semi-automação de curral.

Validar:
- alimentos aceitos;
- água/enchimento;
- range de detecção;
- consumo por animal;
- prioridade quando mais de um trough existe;
- hopper/pipe compatibility se o block expuser inventory/fluid interfaces.

Não presumir compat de pipes antes de testar.

## 9. Fertility Potion
A **Fertility Potion** aumenta readiness de reprodução e melhora genetics **por um breeding cycle** conforme a descrição oficial. Ela é uma ferramenta de seleção/otimização genética, não buff permanente universal.

Quests/economia devem tratar o item como parte de breeding control e não como potion de combate.

## 10. Genetics — propriedades herdáveis
O publisher documenta herança de:
- **traits**;
- **color**;
- **pattern**;
- **yield**;
- **fertility**;
- **growth**;
- **constitution**.

Essas propriedades tornam cada animal uma unidade persistente com valor reprodutivo. Ao cruzar animais, filhotes herdam combinações/qualidades segundo o sistema do mod.

### Consequências práticas
- **Yield:** influencia produtividade.
- **Fertility:** influencia capacidade/readiness reprodutiva.
- **Growth:** influencia velocidade/desenvolvimento.
- **Constitution:** relaciona-se à robustez/saúde conforme o design do sistema.
- **Color/pattern:** altera aparência e é particularmente sensível a resource packs/animation packs.

Valores/fórmulas exatos precisam ser lidos no source/config/runtime antes de perk ou economia usar multiplicadores numéricos.

## 11. Personalities
O sistema inclui personalities:
- **glutton**;
- **cuddly**;
- **grumpy**;
- **energetic**;
- **none**.

As personalities modificam comportamento/necessidades conforme implementação. Não reduzir a um simples flavor text sem verificar efeitos reais quando o sistema for usado em quests/perks.

## 12. Species-flavored behavior
O mod diferencia espécies por comportamento, yield, growth e trait bonuses. A descrição oficial destaca que não é um wrapper genérico idêntico para todo animal.

### Pigs e truffles
Pigs podem **caçar truffles** em blocos adequados. A busca pode alterar terreno:
- grass → dirt;
- dirt → coarse dirt.

Isso cria produção de recurso + modificação ambiental. Farms de pigs podem degradar visualmente o solo se não forem planejadas.

## 13. Breeding
O breeding passa a considerar estado do animal + genetics e pode ser influenciado pela Fertility Potion. O objetivo é seleção de linhagens, não apenas multiplicação de mobs.

> ⚠️ **Limite de evidência:** as fontes oficiais auditadas falam em breeding control, fertility, inherited genetics e animal care. Elas **não documentam um sistema independente de gestação/pregnancy por espécie**. Não usar essa afirmação em outro chat até o source/runtime comprovar.

## 14. Custom animal textures
Animal Husbandry adiciona custom textures/patterns para representar genetics/traits visuais. A build **0.4.1** foi publicada especificamente com uma nova config permitindo **desativar custom animal textures** quando o usuário quer usar outro texture mod/resource pack.

Isso é crucial nesta instância porque o pack usa uma camada visual extensa.

## 15. Fresh Animations
O projeto possui compatibilidade/resource-pack específico para **Fresh Animations**, necessário para que custom coats/patterns e faces/eyes/eyelids animadas se comportem corretamente quando as duas soluções são usadas juntas. A prioridade do pack de compat em relação ao Fresh Animations precisa ser respeitada conforme instruções do projeto.

No catálogo de resource packs já conhecido do projeto, Fresh Animations e extensões estão presentes, mas **não assumir automaticamente** que o pack específico de compat Animal Husbandry ↔ Fresh Animations está ativo. Isso deve ser verificado na etapa de resource packs.

### Estratégias válidas
1. usar custom textures do Animal Husbandry + compat pack Fresh Animations corretamente priorizado; ou
2. usar a opção 0.4.1 para desativar custom textures e deixar outro sistema visual ser authority.

Não misturar os dois caminhos sem validar resultados.

## 16. Dependência
### Architectury API
Requisito declarado. O pack instala `architectury-13.0.11-neoforge.jar`, atendendo a dependência para NeoForge 1.21.1.

### Java 21
O publisher lista Java 21, alinhado ao ambiente do projeto.

## 17. Configuração
O publisher enfatiza que o sistema é configurável para modpacks. A configuração é a autoridade para intensidade/dificuldade de care e progressão.

Ao integrar com economia/perks, primeiro inventariar config real de:
- care rates;
- sickness;
- breeding/fertility;
- genetics;
- texture toggle;
- species-specific tuning.

Não copiar valores de exemplos upstream sem confirmar a config instalada.

## 18. Sobreposição funcional
### Outros animal/farming mods
Qualquer mod que altere breeding cooldown, AI de feeding, genetics, food tags ou drop yield pode tocar a mesma superfície. Sobreposição precisa ser avaliada por espécie/hook.

### Alex's Mobs Continued
Não é duplicata funcional geral. Alex's Mobs adiciona fauna e comportamentos/ecossistemas próprios; Animal Husbandry aprofunda **livestock management**. Apenas mobs explicitamente suportados pelo husbandry entrariam em cruzamento.

### Fresh Animations/resource packs
É sobreposição visual real, já reconhecida pelo próprio projeto e mitigada por compat pack/config 0.4.1.

## 19. Riscos específicos do pack
1. **Early Access:** bugs/regressões ainda são plausíveis.
2. **Double breeding logic:** outro mod pode disparar breeding sem respeitar fertility/care.
3. **AI contention:** trough seeking pode competir com goals externos.
4. **Texture conflict:** custom genetics coats vs Fresh Animations/resource packs.
5. **Performance:** herds grandes mantêm estados persistentes + AI de cuidado/feeding.
6. **Economia:** high-yield genetics podem multiplicar produção quando combinadas com perks/automation.
7. **Terrain:** truffle pigs podem converter solo de currais.
8. **Persistence:** genetics/care precisam sobreviver relog, chunk unload, dimension transfer e server restart.

## 20. Matriz de validação
1. Domesticar cada espécie vanilla suportada usando preferred food.
2. Confirmar gate de Magnifying Glass/Farm Ledger antes/depois de domesticação.
3. Deixar hunger/dehydration/grooming/happiness variar e registrar consequência.
4. Induzir/observar sickness e curar com Animal Medicine.
5. Usar Brush e medir alteração de happiness.
6. Feeding Trough: food, water, range e consumo.
7. Testar hopper/pipe somente se capability estiver exposta.
8. Reproduzir dois animals com genetics diferentes e comparar filhote.
9. Repetir com Fertility Potion e confirmar efeito limitado ao ciclo.
10. Testar traits, color, pattern, yield, fertility, growth e constitution em várias gerações.
11. Personalities: observar glutton/cuddly/grumpy/energetic.
12. Pig truffle hunting em grass/dirt e transformação do terreno.
13. Custom textures ON sem Fresh Animations.
14. Custom textures ON + Fresh Animations + compat pack, verificando prioridade.
15. Custom textures OFF com Fresh Animations como authority.
16. Resource reload e relog: patterns não devem trocar indevidamente.
17. Chunk unload/reload e server restart: genetics/care persistem.
18. Herd grande: medir tick/AI cost.
19. Outros mods de animal/breeding: detectar double-trigger.
20. Dedicated server: sync de genetics/UI e consistência cliente-servidor.

## 21. Regras para outros chats
- Não afirmar pregnancy/gestation sem source/runtime.
- Genetics numéricas só podem alimentar perks/economia depois de confirmar fórmula real.
- Texture compatibility é parte funcional da ficha, não detalhe cosmético irrelevante.
- Preferir config/API do mod a mixins para balanceamento.
- Qualquer perk que aumente yield/fertility deve considerar genetics base para evitar multiplicadores explosivos.

## 22. Versão 0.4.1
Release NeoForge publicada em 03/09/2026. Mudança confirmada sobre 0.4.0: **config para desativar custom textures dos animais**, atendendo usuários que preferem outros texture mods.

A versão física atual é 0.4.1. A antiga observação da página que dizia runtime 0.4.0 estava incorreta e foi corrigida.

## 23. Fontes e confiança
**Authority física:** modlist 07/09/2026.

**Upstream:** [CurseForge — Animal Husbandry](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry) e release [0.4.1 NeoForge](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/8798239).

**Confiança:** alta para care system, genetics categories, tools, trough, Fertility Potion, personalities, pig truffles, requirements e texture toggle. Fórmulas internas e espécie exata suportada precisam de source/runtime antes de se tornarem contratos técnicos.


## 24. Atualização upstream 0.4.2 — Sickday — não instalada
A autoridade física continua em **Animal Husbandry 0.4.1**. A 0.4.2 NeoForge 1.21.1 foi publicada em 19/09/2026.

### Sickness System Overhaul
- sickness deixa de ser principalmente um killer rápido e passa a ser um **production block severo**: animais doentes param imediatamente de produzir **milk, eggs e wool**;
- starvation damage menor só começa depois de **5 dias consecutivos doente**;
- contagion dinâmica em currais lotados: **10% de chance diária** de infectar animais próximos;
- chance diária de recuperação natural baseada no atributo **constitution**;
- Animal Medicine concede período de vacinação com **100% immunity** por vários dias;
- trait **Hardy** torna o animal imune ao starvation damage da sickness;
- trait **Iron Stomach** impede a disseminação por contagion;
- animais doentes recebem **Slowness** e emitem smoke particles.

### Fertility Potion
- corrige bug de consumo por meio de pairing direcionado em **dois cliques**;
- a potion só é consumida quando dois mates válidos são vinculados com sucesso;
- right-click no ar cancela o boost de animais próximos que estavam aguardando pairing.

### Magnifying Glass
- substitui texto no chat por **hologram acima do animal**;
- hologram desaparece automaticamente após **5 segundos**.

Impacto: 0.4.2 muda economia de produção, transmissão de doença, traits e fluxo de breeding. Nenhum perk/automation externo deve ignorar o production block, curar sickness por duplicação ou consumir Fertility Potion em paralelo. A chance de contagion deve liquidar no provider exatamente uma vez por ciclo diário.

Gate de promoção 0.4.1→0.4.2: milk/egg/wool durante sickness; 5 sick days; contagion em pen lotado; constitution recovery; medicine immunity; Hardy/Iron Stomach; Slowness/particles; two-click pairing válido/inválido/cancel; item consumption exactly-once; hologram 5 s; relog/restart/chunk unload; herd stress; genetics e custom textures.

Fonte upstream: CurseForge file ID 8919786, `AnimalHusbandry-neoforge-0.4.2.jar`.

## Atualizações upstream 0.4.2 → 0.5.0 — 10/10/2026

**Físico:** `AnimalHusbandry-neoforge-0.4.1.jar` / runtime 0.4.1. O CurseForge publicou **0.4.2** em 19/09 e **0.5.0** em 08/10 para Minecraft 1.21.1 NeoForge; a 0.5.0 é o último alvo público verificado, **file ID 9098766**.

### 0.4.2 — Sickday (file 8919786)
- Reformula **sickness**: animais doentes interrompem produção de leite/ovos/lã, ficando comprometida a economia de fazenda.
- Dano leve por fome só começa após **cinco dias consecutivos de sickness**; elimina progressão letal imediata.
- Em cercados lotados, **chance diária publicada de 10%** de contágio a outros animais próximos; não extrapolar para taxa de reprodução real sem simulação.
- Recuperação natural diária baseada no atributo de constitution; **Animal Medicine** fornece imunidade temporária de 100% durante o período de proteção publicado.
- Traits **Hardy** (evita starvation damage associado) e **Iron Stomach** (evita disseminação de contágio), mais Slowness e partículas visuais.
- Corrige consumo de **Fertility Potion** usando pareamento dirigido em **dois cliques**; item só é consumido após criar par válido, e clique no ar cancela boosts pendentes.
- Magnifying Glass passa de mensagem no chat a **holograma sobre o animal**, expirando após cinco segundos.

### 0.5.0 — Fluffy Hoppers (file 9098766)
- Novo sistema de **rabbit genetics**: cinco cores básicas, três padrões primários e até 30 combinações genéticas descritas, com variação associada ao bioma nativo.
- Quatro rabbit traits: **Charmer** (fêmea com aura que recupera felicidade de animais próximos), **Skittish** (cautela/assustadiço), **Lucky** (efeitos sutis de sorte em volta da fazenda) e **Soulmate** (vínculo duradouro com compartilhamento de dano). Magnifying Glass indica vínculo com corações.
- **Angora fluff/yarn** e **Angora hood + set de armadura**. O set completo confere **imunidade a freezing** e **redução do ritmo de fome**. Relevante ao stack de sobrevivência e temperatura do pack; não pressupor override de Cold Sweat sem teste.
- Corrige hologramas persistindo após a morte do animal e **custom blocks não dropando a si mesmos**.
- O autor menciona um resource pack **AH × FA** a ser atualizado futuramente: não registrar a atualização desse pack como já publicada/instalada.

### Regressão prioritária
Testar saúde/produção de animais por dia e densidade; medicine e immunity expiry; fertility potion two-click e cancel; breeding multigeracional de rabbits; biomas BWG; skill buffs com outros mods de perks; Soulmate damage transfer sem duplicar source; hologram lifecycle/dedicated server; Angora set com freezing/Cold Sweat; mortes/drops, save/restart, multiplayer e economia. A natureza de renderização dos hologramas não autoriza alterar lógica server-side a partir do cliente.

**Fontes:** https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/8919786 ; https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9098766

**Estado:** 0.4.2 e 0.5.0 documentadas; sem instalação/testes afirmados.

## Auditoria incremental — 18/11/2026 — 0.6.0 (Farmhands)

Baseline físico #028: `AnimalHusbandry-neoforge-0.4.1.jar`, runtime 0.4.1. Projeto RiftLabs, CurseForge 1550564, categorias **Farming + Genetics + Mobs**. A sequência oficial 0.4.2 (19/09), 0.5.0 (08/10), já auditadas acima, avança até [0.6.0](https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9285066), NeoForge 1.21.1 Release de 22/10/2026.

- Suporte explícito a servidor dedicado e LAN, com correção de crash no startup relacionado aos itens/armaduras próprios.
- Farm Ledger reformulado: páginas de estatísticas, saúde/genética, produção dos últimos sete dias e navegação entre progenitores; alcance de inspeção de 32 passa a 128 blocos.
- Domesticação estabelece ownership persistente e impede ações não autorizadas sobre animais, incluindo alimentação, reprodução, inspeção e dano. Sistema Farmhand compartilha acesso mediante interação com outro jogador usando o Ledger e sincroniza permissões com o rebanho.
- Necessidades, queda de happiness e temporizadores de gestação ficam suspensos enquanto todos os proprietários e farmhands estão offline. A documentação anterior que não comprovava temporizadores de gestação na versão instalada não é retroativamente alterada.
- Transferência por deeds: interação com animal usando livro cria documento de transferência; o documento destaca o animal correspondente, e o adquirente pode assumir sua propriedade, revogando autorizações antigas.

Impacto: mudança significativa da economia/segurança multiplayer. Validar ownership e claims, delegação/revogação, dois compradores simultâneos, reconhecimento de animal e transferências sem duplicar, stasis offline mesmo em chunk carregado, linhagens e produção, raio do Ledger/MSPT, compatibilidade com Cold Sweat e stack agrícola. Não inferir IDs, schema interno ou hard dependencies não publicados. Fonte complementar indicada pelo autor: https://athisworkshop.dev/wiki/animal-husbandry/#changelog . Nenhum teste ou instalação; manter 0.4.1 no nome.

## Correção de evidência — wiki oficial — 18/11/2026

O [histórico oficial](https://athisworkshop.dev/wiki/animal-husbandry/#changelog) confirma que 0.4.0 já introduziu gestação com duração dependente da espécie. Isso corrige a limitação anterior do dossier: não se deve concluir ausência de gestação na 0.4.1 por falta da nota pública anteriormente consultada. A 0.6.0 acrescenta a pausa desses temporizadores quando responsáveis estão offline. Na linha 0.5.0, os seis traits listados para coelhos incluem Escape Artist e Rapid Fleece, além dos quatro destaque anteriores; fluff obtido por brush/brushing post e yarn herda a cor. Em 0.6.0 deeds incluem coordenadas e são consumidos na transferência. A regra de sickness deve seguir a release específica 0.4.2, não uma descrição genérica possivelmente desatualizada da wiki. Nenhuma validação da configuração instalada feita.

## Sincronização da versão declarada instalada — 22/11/2026

**Mudança:** `0.4.1` → `0.7.0` e JAR `AnimalHusbandry-neoforge-0.7.0.jar`.

**Releases e mecânicas relevantes:** Releases 0.4.2 Sickday, 0.5.0 Fluffy Hoppers, 0.6.0 Farmhands e 0.7.0 Pens & Barns auditadas. 0.7.0: troughs conectados compartilham comida/água por pen, classificação Pen/Barn/Open Pasture, risco de monstros em pastos abertos, animais procuram abrigo de chuva/noite e dormem, pisos e densidade afetam conforto e breeding; porcos em lama/água reduzem tempo de gravidez 25%, rabbits em solo macio geram filhotes mais fortes, traits Tenderfoot/All-Terrain, ajustes Escape Artist/Loudmouth/Hardy, páginas Habitat no Ledger, fixes de dehydration, config, carregamento e performance. Config em animalhusbandry.json.

**Fonte:** https://www.curseforge.com/minecraft/mc-mods/animal-husbandry/files/9680754. A declaração atual do usuário substitui o estado de inventário antigo, sem apagar sua proveniência. Dependências de outros lotes serão reconciliadas quando forem solicitadas; não se inferem resultados de QA inexistentes.

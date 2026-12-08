# Create: Food — 3.2.0

## Propriedades vigentes — 08/12/2026

- **Mod:** Create: Food
- **Arquivo JAR instalado (declarado):** `createfood-neoforge-1.21.1-3.2.0.jar`
- **Versão instalada declarada:** `3.2.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #188.
- **Categoria CurseForge / pasta:** Automation + Create + Food (estrutura preexistente preservada).
- **Atualização/Status:** 3.1.0 → 3.2.0.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** Artefato, catálogo e changelog CF oficiais, lista detalhada de recipes da wiki do autor. Nenhuma publicação entre 3.1.0 e 3.2.0 localizada para o alvo.
- **Dependências / Compatibilidade/Riscos:** Create e Farmer's Delight, integrações opcionais presentes conforme pack; mínimos novos não extraídos. KubeJS removido do inventário vigente: referências históricas à integração não indicam instalação. Backup e revisão das recipes/IDs da linha 3.x; sem QA. Dependências aguardando sincronização documental não bloqueiam esta atualização.
- **Fonte:** [Publicação oficial](https://www.curseforge.com/minecraft/mc-mods/create-food/files/9978409).
- **Procedência:** declaração do usuário e fontes de publicação; sem hash/metadata local novo.

## Auditoria incremental e contrato vigente

3.2.0 (02/12/2026): atualização das cadeias culinárias. [Wiki oficial Recipe Changelog](https://github.com/AverageAnime/create-food-multiloader/wiki/Recipe-Changelog#320): compactar queijo gera 1000 mB de whey; misturar cream cheese/liquid cheese gera 250 mB de whey. Trigo moído gera wheat_bran; cana compactada gera bagasse; cane_syrup→molasses rende 18 sugar, molasses→blackstrap_molasses 8 sugar. Sucos geram fruit_pomace (inclui cider/melon de Farmer's Respite); geleia aceita substituição de uma fruta por pomace, compactação 1 fruta + pomace + 2 sugar → 1000 mB. Pressing/rolling pin transforma cocoa_beans em cacao_nibs e cacao_husk; rolling pin processa trigo, cana e frutas. Ricotta aceita em cheesecake_filling, 2 wheat_bran substituem hay bale em horse_feed. Alternativas por tags: whey em líquidos de massas e barras, whey_bucket em água de balde, wheat_bran em farinha de muffin/pumpernickel, whey_powder em milk_powder de barras, bagasse em pulp de papelão, pomace em vinagre, molasses em adoçante líquido, egg_yolk em egg wash; gorduras de fritura e variantes de leite ampliam compat com Fried Delights, Hearth & Harvest, Rustic Delight, Cultural Delights, Farmer's Delight e Delightful Creators. Correções: interações de display não convertem blocos alheios por padrão, tag opt-in createfood:display_interaction_blocks; condição de carregamento para receita de sal com Slice & Dice; bowls/bottles consumidos corretamente em hand crank/valve handle NeoForge; segundo eggshell de boiled_egg passa a chance 25%. Fix de compostagem indicado para Fabric, não atribuir ao NeoForge. Testar produção e conservação de fluidos/subprodutos, tags, receitas automáticas e compat.

## Histórico documental preservado

> Os registros abaixo são históricos; versões e estados anteriores não substituem os campos vigentes. Sem homologação física da nova versão.

## Registro anterior — Create: Food — 3.1.0 (instalação declarada em 22/11/2026)

> **Versão vigente declarada pelo usuário:** 2.7.1 → **3.1.0**, arquivo oficial `createfood-neoforge-1.21.1-3.1.0.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-food/files/9723450)). O novo JAR local e seu metadata/SHA não foram inspecionados nesta sessão.

> **Deltas da cadeia de publicações:** A 3.0.0 migra IDs, removendo itens antigos e alterando recipes/config/fluids; 3.1.0 condiciona packs integrados à presença de addons, reequilibra nutrição, inclui cooking_pot_display, rolling pins, plates, tag de pressing e integração com Farmer's Delight/KubeJS. Deltas intermediários preservados no dossier.

> **Dependências pendentes:** Create, Farmer's Delight, Central Kitchen/Ratatouille quando presentes; integração e migrações de receita dependem de conciliação documental, não bloqueio.

> **Compatibilidade e QA:** Mudança de IDs pode perder itens de saves existentes; preservar backup antes de jogar. Testar recipes, fluids, containers, nutrition, effects, data packs e compat.

> **Leitura do histórico:** referências antigas a versão 'física atual', 'instalada' ou 'não instalada' abaixo descrevem o snapshot e a auditoria anterior, não o estado documental declarado agora. A posição física 188 e o JAR antigo `createfood-neoforge-1.21.1-2.7.1.jar` são mantidos como rastreabilidade.


> **Snapshot físico histórico — 23/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#188**: JAR `createfood-neoforge-1.21.1-2.7.1.jar`, mod id `createfood`, runtime `2.7.1`, SHA-1 `e23381ca8d6e7c95bdea48d4a2b54b817a50eb5a`.

## Propriedades do registro

- **Mod:** Create: Food
- **Arquivo JAR instalado (declarado pelo usuário):** `createfood-neoforge-1.21.1-3.1.0.jar` — publicado no [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-food/files/9723450); arquivo local não relido.
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `3.1.0` (antes `2.7.1`; metadata da nova build não extraído).
- **Categoria:** Comida, Automação, Tecnologia
- **Função:** Grande addon culinário do Create, com muitos alimentos, ingredientes e cadeias de produção/automação, além de compatibilidades condicionais.
- **Dependências:** Create, Farmer's Delight, Central Kitchen/Ratatouille quando presentes; integração e migrações de receita dependem de conciliação documental, não bloqueio.
- **Estado no pack:** `3.1.0` instalado segundo declaração do usuário; documentação sincronizada, sem inspeção local.
- **Estado da pesquisa:** versão-alvo e artefato oficial confirmados; publicações intermediárias documentadas nas seções históricas; binário e QA pendentes.
- **Compatibilidade/Riscos:** Mudança de IDs pode perder itens de saves existentes; preservar backup antes de jogar. Testar recipes, fluids, containers, nutrition, effects, data packs e compat.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/create-food
- **Procedência:** posição histórica #188, declaração de atualização em 22/11/2026 e [publicação oficial](https://www.curseforge.com/minecraft/mc-mods/create-food/files/9723450); nenhum arquivo local novo foi lido.
- **Observações vigentes:** arquivo publicado `createfood-neoforge-1.21.1-3.1.0.jar` declarado instalado, sem SHA local; snapshot 2.7.1 apenas histórico.
- **Atualização/Status:** 22/11/2026 — `2.7.1` → `3.1.0`; A 3.0.0 migra IDs, removendo itens antigos e alterando recipes/config/fluids; 3.1.0 condiciona packs integrados à presença de addons, reequilibra nutrição, inclui cooking_pot_display, rolling pins, plates, tag de pressing e integração com Farmer's Delight/KubeJS. Deltas intermediários preservados no dossier.
- **Decisão:** Sem decisão
- **Sobreposição:** Stack culinário denso com Farmer's Delight 1.3.4, Central Kitchen 2.6.0, Ratatouille 1.4.0 e outros. Equivalência deve ser comparada por ingredients, fluids, tags e recipe outputs; não há duplicata global presumida.

# Dossiê operacional — padrão Alex's Mobs
> 🍲 **Identidade física confirmada:** `createfood-neoforge-1.21.1-2.7.1.jar`, mod id `createfood`, runtime `2.7.1`. A release exata é NeoForge 1.21.1, Client & Server. O branch público atualmente consultado já está em 2.8.0, portanto serve apenas como arquitetura posterior; o delta instalado 2.7.1 é sustentado pela release/documentação exata.
## 1. Papel e authority
Create: Food é uma expansão culinária massiva baseada em Create e Farmer's Delight, com mais de mil itens relacionados a comida e mais de cem fluidos segundo a documentação oficial. O addon owns seus registros, recipes, effects/config e display blocks; os mods de origem continuam owners de seus ingredientes/efeitos quando integrados.
## 2. Dependências e contexto do pack
Create é base técnica e Farmer's Delight é tratado pelo próprio projeto como essencial para grande parte do conteúdo. O pack contém Create 6.0.10 e Farmer's Delight 1.3.4. Também contém Create Central Kitchen 2.6.0, Ratatouille 1.4.0 e outros addons culinários, tornando recipe/tag overlap um gate concreto.
## 3. Conteúdo culinário amplo
A documentação oficial publica **mais de 1000 food-related items e mais de 100 new fluids**. Essa escala torna impraticável e inseguro hardcodar uma lista manual no catálogo; o registry da build 2.7.1 é authority para a enumeração exata.
## 4. Configuração de conteúdo
Itens podem ser ocultados e nutrition/saturation podem ser modificados. O projeto também permite adicionar conteúdo customizado. Config passa a ser parte da definição operacional do pack e precisa ser versionada junto com recipes/datapacks.
## 5. Arquitetura 2.7.1 — cross-mod config
Na 2.7.1, **todo conteúdo de compatibilidade cross-mod passa a ser inteiramente baseado em listas de configuração**. O comportamento pretendido é permanecer equivalente após regenerar essas listas, mas o registry resultante precisa ser validado em startup.
## 6. `createfood-common.toml`
A release 2.7.1 documenta listas common para **block, display_block, fluid e item**. Como essas listas afetam conteúdo comum/registrado, cliente e servidor devem carregar configuração compatível antes de entrar no mundo; alteração de registry não deve ser tratada como simples tooltip reload.
## 7. Block config
A lista `block` aceita categorias como **cake_base, cheese e gyro_meat**. Cakes podem gerar variantes de candle-cake. Cada registro customizado precisa usar IDs válidos e não colidir com outro provider.
## 8. Display blocks e plates
`display_block` aceita `plate_food`, incluindo height fracionário; particles também podem ser configuradas para bowls. A documentação geral permite exibir alimentos em plates/bowls, comer diretamente deles e usar plates como cutting boards.
Visual geometry e interação precisam convergir para o mesmo state do bloco.
## 9. Fluid config
A 2.7.1 permite entrada `fluid` com nome simples para comportamento padrão e corrige custom fluids ausentes da config. Fluid registry, containers e recipes precisam resolver o mesmo ID em cliente/servidor.
## 10. Item config
A lista `item` aceita `plain_cr` e outros tipos definidos pelo provider. Itens custom registrados precisam herdar apenas as propriedades previstas pela categoria, sem assumir effects/nutrition não configurados.
## 11. Tooltips e effects
`createfood-client.toml` contém `custom_tooltips`, inclusive `compat_key` opcional; `createfood-server.toml` contém `effects`. Essa separação é importante: tooltip é presentation client-side, enquanto effects de comida precisam ser decididos no servidor.
## 12. Fixes de registro 2.7.1
A release corrige custom display blocks/fluids ausentes da config e conteúdo custom que não registrava no primeiro launch. O primeiro boot de uma config nova é regression gate: conteúdo não pode aparecer só após reiniciar uma segunda vez.
## 13. Handcrafting
O projeto inclui um **handcrafting system** para recipes simples. Handcrafting não deve criar uma rota paralela que ignora ingredients/conditions de recipe quando a integração é configurada; Recipe Manager/provider continua authority.
## 14. Plates, bowls e cutting-board behavior
Qualquer alimento pode ser exibido em plates/bowls segundo a documentação, e plates podem funcionar como cutting boards. Item↔display-block conversion deve preservar quantidade, recipe state e efeitos; break/interaction não pode duplicar a comida exibida.
## 15. Cloth filters
Há **cloth filters** utilizáveis manualmente ou em recipes. Eles pertencem ao domínio culinário/processing do mod e não são equivalentes aos Attribute Filters do Create Filters Anywhere.
## 16. Heat-adjacent cooking
Ingredientes podem ser cozidos ao serem mantidos próximos a campfire ou outra heat source suportada. Proximity processing precisa usar uma única state machine e não aplicar o mesmo cook transition várias vezes por múltiplas fontes próximas.
## 17. Small display bowls e dipping
Small display bowls podem armazenar fluido para mergulhar alimentos. Fluid amount e item transformation precisam ser conservativos, especialmente com automation/manual interaction concorrentes.
## 18. Storage blocks
A documentação lista **cloth sack** e **ration box** como storage blocks. Inventory capability, break/reload e automation precisam conservar stacks; não assumir integração com Tom's ou Sophisticated sem suporte explícito.
## 19. Placeable food blocks
Pizzas, cakes, pies e outros alimentos podem existir como blocks colocáveis. Portion/eating/break state precisa sobreviver a chunk reload e não produzir item completo novamente após consumo parcial, salvo semântica explícita do provider.
## 20. Effects compat
O projeto implementa effects de Farmer's Delight, Let's Do, Kaleidoscope Cookery e outros quando configurados/providers existem. No pack atual, Farmer's Delight 1.3.4 é integração concreta; providers ausentes não devem gerar classes/itens fantasma.
## 21. Create Central Kitchen e Ratatouille
Create Central Kitchen 2.6.0 e Ratatouille 1.4.0 estão instalados. Eles podem automatizar/expandir culinária, mas não são substitutos globais de Create: Food. O overlap precisa ser auditado por ingredients, fluids, tags e recipe outputs para evitar duas rotas equivalentes com custos muito diferentes.
## 22. Config/registry lifecycle
Mudanças em common config que adicionam/removem registros podem afetar mundos existentes. Remover conteúdo usado em inventories/blocks pode gerar missing registry entries; aplicar mudança exige backup/smoke-test, não apenas `/reload`.
## 23. Client/server e multiplayer
Nutrition, saturation, effects, recipe consumption, inventory e display-block state são server-authoritative. Tooltips/particles/textures são client-facing. Clientes com config divergente não podem registrar conjunto incompatível de conteúdo sem erro explícito.
## 24. Riscos
1. Common config diverge cliente↔servidor e altera registries.
2. Conteúdo custom não registra no primeiro launch, regressão do fix 2.7.1.
3. Fluid/display block configurado desaparece e corrompe mundo existente.
4. Plate/bowl conversion duplica alimento.
5. Portion block reseta após reload.
6. Heat cooking processa item duas vezes.
7. Dipping consome fluido incorretamente.
8. Farmer's Delight/Central Kitchen/Ratatouille criam recipes duplicadas com custos divergentes.
9. Nutrition/effects client tooltip divergem do efeito server-side.
10. Compat entry referencia provider ausente.
11. Mais de mil registros aumentam custo de startup/model/recipe loading.
12. Config regeneration altera IDs ou ordem semanticamente relevante.
## 25. Matriz de testes
- [ ] Dedicated server inicia com Create Food 2.7.1 + Create 6.0.10 + Farmer's Delight 1.3.4.
- [ ] Primeiro launch com config gerada registra custom content conforme fix 2.7.1.
- [ ] Common/client/server configs permanecem consistentes entre lados.
- [ ] Plates/bowls preservam alimento e portions em restart.
- [ ] Cutting-board interaction consome/gera exatamente uma vez.
- [ ] Heat-adjacent cooking não duplica processamento com múltiplas fontes.
- [ ] Dipping conserva item e fluid amount.
- [ ] Cloth sack/ration box persistem inventory.
- [ ] Custom fluids/display blocks aparecem quando configurados e somem apenas com migration consciente.
- [ ] Farmer's Delight effects são aplicados no servidor conforme config.
- [ ] Central Kitchen 2.6.0/Ratatouille 1.4.0 não criam loops ou recipe duplicates perigosos.
- [ ] Cliente com config incompatível falha de forma explícita, não com silent desync.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 26. Evidências e limites
A modlist física confirma runtime 2.7.1 e o stack culinário instalado. A documentação oficial confirma escala de conteúdo, configurabilidade, handcrafting, plates/bowls, cloth filters, heat cooking, dipping, storage e placeable foods. A release 2.7.1 confirma a arquitetura de compat por config e fixes de registro inicial. O source head consultado está em 2.8.0; internals que podem ter mudado após 2.7.1 não são retroprojetados.
> 🔒 **Boundary canônico:** em Create: Food 2.7.1, configuração common participa do próprio catálogo de conteúdo. Registry/config e recipe state devem ser tratados como dados de mundo, não como mero ajuste visual.

## 27. Atualização upstream 3.0.0 — não instalada; migração de alto impacto

A autoridade física continua em **Create: Food 2.7.1**. O CurseForge oficial publica **3.0.0** para NeoForge 1.21.1 em 28/09/2026; não há release 1.21.1 intermediária entre 2.7.1 e 3.0.0.

### Mudanças de configuração e Create basin
- `expanded_basin_fluids`: aumenta máximo de fluid inputs/outputs no basin de 2 para 4 (default true);
- `basin_fluid_items`: permite encher/esvaziar basins manualmente com containers (default true);
- `enable_default_effects`: permite desligar efeitos embutidos;
- `stack_duration` e `max_stacked_duration`: controlam stacking/cap de duração de effects;
- `addons_enabled`: cross-mod compat content passa a ser addon-based;
- `enable_dipping` vira `enable_display_interactions`; `dipping_exclude` vira `display_interactions_exclude`.

### Registry/save-impacting renames
Estes deltas são críticos porque o upstream diz explicitamente que os itens existentes serão removidos:
- `small_bowl` → `large_bowl`;
- rice bowls recebem IDs novos incluindo kelp;
- breakfast plates são migrados para linhas `toast_plate`.

Antes de promover 3.0.0 em mundo principal, inventories/storage/chunks contendo esses IDs precisam ser auditados/migrados. Não tratar como simples rename cosmético.

### Recipes, food/effects e content
- displayed foods passam a aceitar item interactions baseadas em recipes; 85 recipes redundantes `create:item_application` são removidas;
- nutrition/saturation e effects são rebalanceados; Comfort deixa de ser usado;
- recipe chains e cross-mod compatibility recipes são atualizados;
- fluid amounts são padronizados em 125/250/500/1000 mB (+750 mB para batch outputs);
- novo `bottle_block`; novos small plate variants; tags para Almost Unified;
- built-in resource packs para textures/models/item names de outros mods vêm habilitados por padrão.

### Fixes relevantes
- bowls voltam corretamente como crafting remainder;
- cane syrup bottle retorna glass bottle, não bowl;
- corrige **egg_whites fluid duplication**;
- category overrides deixam de desabilitar effect quando o mod-alvo está ausente;
- item effect overrides passam a funcionar também ao comer food em block form;
- cakes/pies/pizzas/waffles/candle cakes/display bottles passam a aplicar compat effects quando consumidos do bloco;
- remove duplicate generated tags;
- ration box/cloth sack deixam de apagar returned container e passam a aplicar effects;
- always-edible foods podem ser consumidos de storage com hunger cheia; storage respeita eating speed;
- corrige containers/conditions/names/overlap/inputs/translations de múltiplas recipes.

### Gate de promoção 2.7.1 → 3.0.0
- [ ] Inventariar `small_bowl`, rice bowls e breakfast plates em player inventories, Sophisticated storage, containers e chunks.
- [ ] Definir migração explícita para IDs renomeados antes de abrir o save principal.
- [ ] Backup integral do mundo e configs.
- [ ] Revisar novos nomes de config e defaults; não reaproveitar chaves 2.7.1 silenciosamente.
- [ ] Basin 2→4 fluid IO não duplica/engole fluids sob Create automation.
- [ ] Manual basin containers respeitam remainder e volumes.
- [ ] Effect stacking respeita cap e multiplayer authority.
- [ ] `egg_whites` duplication permanece fechada.
- [ ] Storage eating devolve containers e aplica effects/eating speed corretamente.
- [ ] Farmer's Delight/Central Kitchen/Ratatouille compat recipes não ficam duplicadas/ambíguas.
- [ ] Built-in resource packs não conflitam com resource packs próprios do pack.
- [ ] `/reload`, restart e primeiro launch mantêm registry/config consistentes.

Fonte upstream: CurseForge Create: Food 3.0.0, file ID 8995951. Nenhum teste acima foi executado nesta atualização documental.

## Auditoria incremental upstream — Create: Food 3.1.0 (22/11/2026; não instalada)

A versão física segue #188 `createfood-neoforge-1.21.1-2.7.1.jar` / `2.7.1`. O dossier já audita a transição **3.0.0** e suas **quebras de IDs, receitas, config, fluid handling e migração de saves**; esse gate permanece e não se resolve pelo lançamento posterior.

A [**3.1.0**, CurseForge file 9723450](https://www.curseforge.com/minecraft/mc-mods/create-food/files/9723450), **20/11/2026**, é a distribuição Release `createfood-neoforge-1.21.1-3.1.0.jar` para NeoForge 1.21.1, sucessora de 3.0.0 (28/09/2026). Changelog específico:
- **Resource packs integrados** passam a aparecer somente quando o mod compatível está presente; atualiza localização russa.
- Atualiza múltiplas cadeias de receitas ([lista upstream](https://github.com/average_anime/Create-Food)) e **reequilibra food nutrition, saturation e effects**, incluindo carnes cozidas e alimentos compostos (toast, donuts, pastries) para não oferecerem menos que seus insumos.
- Nova config `cooking_pot_display` (default **true**) exibe conteúdo das panelas de **Farmer's Delight** de forma semelhante à basin Create; bolhas somente quando aquecido com fluido dentro.
- **Display plates** não exigem mais Create ou Farmer's Delight, convertem múltiplas porções e suportam placeable blocks de outros mods; garrafa vazia (`bottle_block`) preserva shape anterior, alternado por `Shift + RMB` com mão vazia.
- **Rolling pins** na tag `c:tools/rolling_pin` passam a usar pressing, unheated single-ingredient compacting e receitas de baking mat de Ube's Delight; nova configuração `enable_rolling_pin` (default true) sem remover corte de faca; `display_interactions_exclude` também impede tools em plates, útil para bloquear prensagem acidental de ingots.
- Novos displays de `salt_dough`, `pizza_dough` e `raw_pizzas`; compat com cheesecake de Farmer's Delight. Bowls de Delightful/Cultural Creators podem converter 4 porções, e sopas vanilla devolvem bowl em crafting.
- Corrige `Farmer's Respite coffee_bean` sem tag e `espresso_powder` inacessível; `ground_mushroom` usa `c:any_sliced_mushrooms`; `sequenced_assembly` aceita recipes de KubeJS-Create; `create:milling` ganha `processing_time` e receitas `create:deploying/filling` ausentes retornam; corrige perda de porções de plates, medidas de sorvete, condições de massa, tags e hide_items.

**Migração/QA:** backup de inventários e blocos da era 2.7.1, IDs 3.0.0, dados de pot/plate/food storage, receitas datadriven e KubeJS, effects/nutrition econômicos, consumidores Create/Farmer's Delight e addons, outputs/containers, `/reload`, restart, dedicados e clientes. Providers opcionais só operam se estiverem instalados. **Não houve instalação, save conversion ou testes**; basename v2.7.1 e categoria `Automation + Create + Food` preservados.

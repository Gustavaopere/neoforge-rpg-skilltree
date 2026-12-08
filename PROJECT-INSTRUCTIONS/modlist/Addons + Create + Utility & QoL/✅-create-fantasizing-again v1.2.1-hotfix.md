# Create: Fantasizing Again — 1.2.1-hotfix

## Propriedades vigentes — 07/12/2026

- **Mod:** Create: Fantasizing Again
- **Arquivo JAR instalado (declarado):** `create_fantasizing-1.21.1-1.2.1-hotfix.jar`
- **Versão instalada declarada:** `1.2.1-hotfix` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #143.
- **Categoria CurseForge / pasta:** Addons + Create + Utility & QoL (estrutura existente preservada).
- **Atualização/Status:** 1.2.0-b3 → 1.2.1-hotfix.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção local.
- **Estado da pesquisa:** evidências e lacunas abaixo; sem homologação runtime.
- **Dependências / Compatibilidade/Riscos:** contrato incremental abaixo; divergências interlotes não bloqueiam sincronização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-fantasizing-again/files/9959939).
- **Procedência:** declaração do usuário e evidência publicada; metadata/hash local não relidos.

## Auditoria incremental e contrato vigente

[1.2.1, 01/11/2026](https://www.curseforge.com/minecraft/mc-mods/create-fantasizing-again/files/9394143): revisão anterior já cobre animações JEI dos túneis de Refined Radiance/Shadow Steel, Ponder de Alternative Chromatic Compound e Fluid Barrel, advancements, receitas alteradas sem lista exata, consumo correto de blocos com estados especiais (double slab, candles) pelo Block Placer, Sturdy Girder como base de trilho e remoção da integração Encased. 1.2.1-hotfix, 02/12: corrige disparo indevido de advancement de Sturdy Track e conflito com Create: More Girder. Ambos Release NeoForge 1.21.1. Create #116 6.0.10 histórico; testar consumo, proteção de claims, inventário/fluidos, recipes e trilhos, sem supor compatibilidade de toda a stack.

## Histórico documental preservado

> Os registros abaixo antecedem a presente atualização; versões e estados anteriores são históricos.

## Registro anterior — Create: Fantasizing Again

> **Autoridade física atual — 23/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#143**: JAR `create_fantasizing-1.21.1-1.2.0-b3.jar`, mod id `create_fantasizing`, runtime `1.2.0-b3`, SHA-1 `aac8f1460d2b5d21019c8b944b26dc0c184952c0`.

## Propriedades do registro

- **Mod:** Create: Fantasizing Again
- **Arquivo JAR:** create_fantasizing-1.21.1-1.2.0-b3.jar
- **Versão 1.21.1:** 1.2.0-b3
- **Categoria:** Tecnologia, Automação
- **Função:** Addon Create de alto impacto com engines de stress, ferramentas de construção/destruição em lote, crates/Fluid Barrel, item transfer, Chromatic content, Powder Snow fluid e recipes de recursos raros.
- **Dependências:** Create 6.0.10 físico; NeoForge 1.21.1. O addon usa a infraestrutura cinética/stress do Create e registra seus próprios engines/storage/tools/recipes.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Beta mantida por fixes concretos. Riscos: regressão de dupe no Fluid Barrel, NPE/estado de Crate, stress excessivo, Block Placer pesado/bypass de proteção, Transporter dupe/loss, Warden/Echo overlap com Create: Deep Dark, Powder Snow capability duplicada e novas regressões da linha Beta.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/create-fantasizing-again
- **Procedência:** modlist.txt física atual de 16/09/2026 + runtime `create_fantasizing` 1.2.0-b3 + CurseForge oficial revalidado em 20/09/2026; beta3 de 06/08/2026 continua o artefato Beta 1.21.1 mais recente, enquanto 1.1.3 permanece a latest Release estável.
- **Observações:** JAR físico `create_fantasizing-1.21.1-1.2.0-b3.jar`, mod id `create_fantasizing`, runtime 1.2.0-b3. CurseForge: CreateFantasizing 1.2.0-beta3, NeoForge 1.21.1, Client & Server, 06/08/2026. Beta3 corrige fluid duplication no Fluid Barrel e NPE do Crate.
- **Atualização/Status:** REVALIDADO EM 20/09/2026 — lote físico #142: create_fantasizing-1.21.1-1.2.0-b3.jar / 1.2.0-b3 confirmados como latest Beta NeoForge 1.21.1; Fluid Barrel dupe fix, Crate NPE fix, engines, Block Placer, Warden capture e rare-resource recipes permanecem atuais.
- **Decisão:** Manter
- **Histórico da decisão:** 2026-09-06 — decisão Manter confirmada e pesquisa fechada. A beta3 foi preferida conscientemente por fixes de duplicação/NPE; não é beta mantida apenas por ser mais nova.
- **Sobreposição:** Sobreposição funcional parcial com outros addons Create. Interação concreta com Create: Deep Dark 3.0.2 pela copy recipe de Echo Shard e pela captura de Warden via Sculk Engine; avaliar progressão/custo real, não inferir incompatibilidade.
- **Data da última decisão:** 2026-09-06

# Dossiê operacional — padrão Alex's Mobs
> ⚙️ **Identidade física confirmada:** `create_fantasizing-1.21.1-1.2.0-b3.jar`, mod id `create_fantasizing`, runtime `1.2.0-b3`. CurseForge identifica a mesma build como **CreateFantasizing 1.2.0-beta3**, Beta NeoForge 1.21.1, Client & Server, publicada em 06/08/2026.

## 1. Papel e authority
Create: Fantasizing Again é um addon de alto impacto para Create: adiciona fontes de stress, ferramentas de construção/destruição, storage, transferência de itens, fluid behavior e recipes próprias. **Create 6.0.10** permanece owner da rede cinética/stress e contraptions; Fantasizing owns seus engines, blocks, tools, containers, configs e receitas.
## 2. Estado da build — Beta deliberada
A versão física é **1.2.0-b3**, não a Release 1.1.3. A beta3 corrige dois defeitos de integridade importantes: **fluid duplication no Fluid Barrel** e um **NPE causado pelo Crate**. A decisão formal `Manter` permanece preservada; o canal Beta deve ser tratado como regression risk, não como motivo automático para remoção.
## 3. Engines e stress
O source atual da linha 1.2 registra/configura **Hydraulic Engine, Wind Engine, Sculk Engine e Yin Yang Engine**. A config server-side define stress fornecido por cada engine; defaults atuais no source são 8192 para Hydraulic/Wind/Sculk e 32768 para Yin Yang.
Esses valores são balance settings do addon. Integrações não devem criar uma segunda contabilização de stress nem considerar esses defaults imutáveis sem ler a config runtime.
## 4. Sculk Engine e Warden
A config possui opção `sculk_engine_frame_catch_warden`, permitindo que o Sculk Engine Frame capture Warden e se transforme em Sculk Engine. Isso toca diretamente a progressão Deep Dark do pack e precisa ser avaliado junto a Create: Deep Dark, mas ownership permanece separado.
Capturar/remover Warden deve ser server-authoritative e não pode duplicar entity, loot ou engine state após unload/restart.
## 5. Block Placer
O **Block Placer** é uma ferramenta de alcance elevado capaz de colocar e destruir blocos. O source expõe configurações de hardness máxima, range, brushes, cooldown, batch size e suporte a Infinity/Fortune/Silk Touch.
O default de range no source é 48 blocos e o batch size default é 256 blocos por server tick. Esses números tornam a ferramenta superfície relevante de performance, claims e balanceamento; a config runtime do pack ainda precisa ser lida antes de tratá-los como política ativa.
## 6. Tree Cutter
O **Tree Cutter** derruba a árvore inteira; a descrição pública registra que os blocos caem verticalmente. Isso amplia muito a atomicidade de uma ação de ferramenta: proteção/claims, drops e durability devem ser processados consistentemente para todos os blocos afetados, sem bypass por operação em lote.
## 7. Transporter
O **Transporter** transfere itens entre containers. O addon não deve tornar-se owner dos inventories externos: origem e destino continuam authorities de seus próprios contents. Transferência precisa ser exactly-once, inclusive em container cheio, unload e multiplayer concorrente.
## 8. Crates
O **Crate** pode combinar-se ao longo de três eixos e possui capacidade ajustável e outras funções. A linha 1.2 também adiciona/ajusta Brass Crate e Sturdy Crate, suporte a menus em crates montados em contraptions e controle da relação primary/secondary via Wrench.
A beta3 corrige um NPE de Crate; montagem, split/merge, contraption e reload são regression gates obrigatórios.
## 9. Fluid Barrel
O **Fluid Barrel** é storage de fluido e a beta3 corrige explicitamente duplicação. Portanto qualquer transferência fill/drain, break/place, contraption, pipe connection ou save/load precisa manter conservação estrita de volume e tipo.
Não marcar o bug como resolvido no pack sem smoke-test da combinação física completa.
## 10. Powder Snow como fluido
O projeto registra Powder Snow como fluido e a config permite desativar capabilities de Powder Snow Bucket/Cauldron quando outro mod também implementa essa superfície. O comentário do próprio source alerta que essa opção deve ser desligada em caso de provider concorrente e requer restart.
Isso é uma boundary explícita: não permitir duas capabilities para o mesmo container sem validar prioridade/semântica.
## 11. Chromatic content
O projeto inclui **Chromatic Compound**, Refined Radiance/Shadow Steel-related tunnel behavior e `Chromatic Tunnel`. A config permite silenciar partículas/som durante processing. Essas superfícies são conteúdo próprio; Create continua owner do transporte/process pipeline base.
## 12. Recipes de recursos raros
A linha 1.2 adicionou copy recipes para **Heart of the Sea, Heavy Core e Echo Shard**, além de chance de Stray dropar Zinc Ingot e chocolate obtível infinitamente segundo a documentação pública.
Essas rotas são de alto risco para progressão. No pack, Echo Shard também alimenta Create: Deep Dark; qualquer copy recipe precisa ser avaliada por custo líquido para não trivializar Warden/Deep Dark.
## 13. Config e reload
O source confirma três specs de config e reload handlers. Entre os parâmetros estão engine stress, Warden capture, Block Placer power/range/brush limits/cooldown/batch, enchantment behavior, Powder Snow capability e Chromatic Tunnel silent processing.
Algumas opções exigem restart; outras são recarregadas. Não assumir hot-reload universal.
## 14. Client/server e multiplayer
Menus, particles e previews são client-facing; block placement/destruction, inventory transfer, fluid storage, stress generation, crate topology e Warden capture são server-authoritative. Operações em lote precisam respeitar claims/permissões e evitar dupe sob latência.
## 15. Riscos
1. Regressão de Fluid Barrel volta a duplicar fluido.
2. Crate NPE reaparece em merge/contraption/menu.
3. Engines fornecem stress excessivo ou double-countado.
4. Block Placer causa pico de tick por batch/range ou bypassa proteção.
5. Infinity/Fortune/Silk Touch geram output incompatível com rules do pack.
6. Transporter duplica/perde itens em retries.
7. Warden capture conflita com loot/progressão de Create: Deep Dark.
8. Copy recipes trivializam Heart of the Sea, Heavy Core ou Echo Shard.
9. Dois providers registram Powder Snow capability simultaneamente.
10. Crates/Fluid Barrel perdem state em contraption/unload/restart.
11. Canal Beta introduz regressão não coberta pela Release 1.1.3.
## 16. Matriz de testes
- [ ] Dedicated server inicia com 1.2.0-b3 + Create 6.0.10.
- [ ] Fluid Barrel fill/drain/break/place não duplica fluido.
- [ ] Crate simples, double/multi-axis e contraption não geram NPE.
- [ ] Stress de cada engine corresponde à config sem double-count.
- [ ] Sculk Engine Frame captura Warden exatamente uma vez quando habilitado.
- [ ] Block Placer respeita hardness/range/batch e proteções do servidor.
- [ ] Tree Cutter processa árvore sem dupe/drop loss.
- [ ] Transporter faz transferência exactly-once com destino cheio e sob unload.
- [ ] Powder Snow capability não é registrada em duplicidade com outro provider.
- [ ] Copy recipes de Echo/Heart/Heavy Core não formam loops de progressão.
- [ ] Restart e `/reload` mantêm crate/fluid/config state coerente.
- [ ] Multiplayer concorrente não duplica inventory/fluid/block operations.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 17. Evidências e limites
A modlist física confirma o JAR e runtime `1.2.0-b3`. CurseForge oficial confirma Beta, Client & Server e os fixes beta3. O repositório oficial `Ironnoob73/Create-FantasizingAgain`, branch `main` contemporâneo à publicação, confirma engines, Crate/Fluid Barrel, Block Placer, configs e Powder Snow capability. O branch não é tag imutável do binário; classes/valores são evidência da linha atual, enquanto comportamento final deve ser validado no runtime físico.
> 🔒 Boundary canônico: **Fantasizing owns seus engines/tools/storage/recipes; Create owns stress e infraestrutura cinética; inventories/entities externos permanecem sob seus providers**. Integridade de fluidos, crates e operações em lote é o gate principal da beta3.

## Auditoria incremental — 18/11/2026 — 1.2.1

O [inventário Modrinth do autor, filtrado para NeoForge 1.21.1](https://api.modrinth.com/v2/project/UvrmqS41/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) contém 14 registros. O arquivo da [beta3](https://modrinth.com/mod/create-fantasizing-again/version/xaayBxRe) corresponde ao SHA-1 físico histórico `aac8f1460d2b5d21019c8b944b26dc0c184952c0`, e há uma única publicação posterior nesse catálogo: **[1.2.1](https://modrinth.com/mod/create-fantasizing-again/version/K7O1CgV2)**, 01/11/2026. O [CurseForge 1279337, file 9394143](https://www.curseforge.com/minecraft/mc-mods/create-fantasizing-again/files/9394143) confirma a release NeoForge 1.21.1, filename `create_fantasizing-1.21.1-1.2.1.jar` e o mesmo changelog. A pasta Addons + Create + Utility & QoL corresponde às categorias atuais do projeto.

**Mudanças relevantes para o pack:**
- **Block Placer:** passa a consumir a quantidade correta de blocos quando coloca estados que exigem múltiplos itens, como lajes duplas e conjuntos de velas. Revalidar conservação de itens, operações em lote e permissões; não presumir que outros bugs de duplicação foram corrigidos.
- **Sturdy Girder:** pode funcionar como base de trilho; testar integração com Create e construção/proteção de ferrovias.
- **Progressão:** adiciona sistema de advancements e modifica algumas receitas. O changelog não identifica quais receitas; comparar os datapacks/JARs antes de revisar custos ou perks concretos.
- **Compatibilidade:** remove integração Encased; conferir se há consumidores efetivos no pack antes de alterar conteúdo dependente.
- Melhora animações JEI dos Refined Radiance/Shadow Steel Tunnels, tutorial Ponder do Alternative Chromatic Compound e inclui tutorial do Fluid Barrel. Mudanças de apresentação/ensino, não evidência de alteração dos custos ou do processamento.

**Conclusão documental:** versão física histórica #143 `1.2.0-b3` e decisão Manter preservadas. A antiga indicação de 1.1.3 como release estável mais recente foi supersedida por 1.2.1. Homologar em cópia do mundo, testar receitas, advancements, inventários/fluidos, claims, Block Placer e lifecycle das contraptions. Nenhuma instalação ou teste foi realizado. 

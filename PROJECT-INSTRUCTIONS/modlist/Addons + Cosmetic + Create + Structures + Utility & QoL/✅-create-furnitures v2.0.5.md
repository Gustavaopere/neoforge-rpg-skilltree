# Create : New Furnitures — 2.0.5

## Propriedades vigentes — 08/12/2026

- **Mod:** Create : New Furnitures (arginou57, CurseForge Project ID 1162995).
- **Arquivo JAR instalado (declarado):** `create_new_furnitures-2.0.5.jar`.
- **Versão instalada declarada:** `2.0.5` — Release, Minecraft 1.21.1 / NeoForge, 04/12/2026.
- **Ordem física histórica:** #144 (preservada).
- **Categoria CurseForge / pasta:** Addons + Cosmetic + Create + Structures + Utility & QoL; todas as cinco categorias revalidadas na ficha oficial, diretório mantido.
- **Função:** Addon Create com kits de pontes para trilhos, postes, assentos e mesas modulares, lojas e registradoras, suportes estruturais de madeira e moinhos funcionais de geração cinética. A linha 1.x permanece histórica.
- **Atualização/Status:** 2.0.2 → 2.0.4 → 2.0.5; instalação declarada pelo usuário.
- **Estado no pack:** versão sincronizada documentalmente; sem inspeção do JAR local.
- **Estado da pesquisa:** alvo, artefato, categorias e changelogs das duas publicações posteriores à 2.0.2 confirmados nas fichas oficiais. Nenhuma publicação 2.0.3 identificada na listagem incluindo alphas. Prefixo preexistente preservado; sem alegação de auditoria binária ou homologação de runtime.
- **Dependências:** Create >=6.0.10 era o requisito documentado para a linha 2.0; Create 6.0.10 consta no índice #116. Mínimo específico da 2.0.5 não extraído de metadata. Steam 'n' Rails, Sodium, Iris e Flywheel aparecem no changelog como integrações ou superfícies de compatibilidade, não como novas dependências obrigatórias comprovadas. Ausência de sincronização de dependências não bloqueia o registro.
- **Compatibilidade/Riscos:** migração da linha 1.x não converte blocos colocados, conforme alerta histórico do autor; backup e reconstrução quando aplicável. Pontes curvas colocadas com Steam 'n' Rails antes da correção 2.0.5 precisam ser recolocadas, pois seus dados não foram salvos. Validar persistência, sincronização multiplayer, stress capacity e possíveis impactos na economia cinética, renderização e colisões; nenhum QA local.
- **Fonte:** [CurseForge 10044462](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/10044462).
- **Procedência:** declaração do usuário e fichas oficiais consultadas em 08/12/2026; hash e metadata do novo JAR não inspecionados.

## Auditoria incremental das publicações

**2.0.4 — 03/12/2026, Release, NeoForge 1.21.1.** [CF 10022011](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/10022011), `create_new_furnitures-2.0.4.jar`.

- Moinhos de vento de fazenda de instalação multibloco em 11 variantes de madeira descascada: torre reticulada, fundações de pedra, eixo rotacional vertical e cabeça móvel. Geram rotação Create pela saída única na face traseira da base/cauda; capacidade de stress aumenta com altura e não depende do clima. Nove rotores com caudas correspondentes. Wrench aumenta/diminui a torre até 24 blocos, alterna rotor e orienta saída; sneak+wrench na base recolhe o conjunto. Torre incorporada à malha de chunks; eixo e rotor usam Flywheel, com fallback. Não inventar SU/RPM exatos, IDs ou receitas.
- Escoras de madeira conectam duas faces em qualquer ângulo, alcance de até 16 blocos; seleção em dois cliques e prévia de contorno Create. Wrench alterna três geometrias (quadrada, quadrada grossa, duas tábuas); 11 madeiras, múltiplas escoras por âncora.
- Itens recebem descrições Create via Shift e cenas Ponder via W: moinhos, escoras, postes, assentos, mesas, lojas e kits de pontes.
- Pontes passam da reconstrução por vértice a cada frame para malhas de chunks, reconstruídas em alterações; distância de render limitada pela visão do servidor, culling por seção. Correção específica de curvas/rampas em seções de ar no Sodium e tratamento como terreno com sombras no Iris. Melhorias anunciadas pelo autor, sem benchmark local.

**2.0.5 — 04/12/2026, Release, NeoForge 1.21.1.** [CF 10044462](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/10044462).

- Corrige conflito de serialização de dados em curvas Create com Steam 'n' Rails: os dados de ponte eram omitidos no salvamento e na transmissão ao cliente. Pontes retas não afetadas. Pontes curvas anteriormente colocadas nessa condição não foram salvas e devem ser recolocadas após atualização. Não presumir recuperação automática.
- Nenhuma mudança adicional de conteúdo ou receita anunciada nessa nota. Não inferir detalhes internos ou versão mínima de Steam 'n' Rails.

O [catálogo oficial com alphas](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/all?page=1&pageSize=20&showAlphaFiles=show&sortBy=dateCreated&sortOrder=desc) confirma a sequência publicada 2.0.2, 2.0.4, 2.0.5; não foi identificada distribuição independente 2.0.3. A lacuna histórica do changelog 2.0.2 foi resolvida na revisão de 07/12 preservada abaixo: lojas configuráveis com Stock Keeper/price tag, Cash Register ao lado de Stock Ticker, postes, receitas e aba criativa. O registro anterior de indisponibilidade da ficha 2.0.5 está superado por esta consulta.

## Matriz de verificação proposta (não executada)

- Moinhos: montagem/desmontagem, rotação, altura, saída, contabilização de stress e recolhimento único; avaliar equilíbrio com geração cinética já disponível no pack.
- Escoras: faces/alcance, múltiplas âncoras, desmontagem e persistência.
- Pontes: retas, curvas, S e rampas; Steam 'n' Rails presente/ausente; recolocação de curvas perdidas, save/reload, servidor dedicado, sincronização e chunk unload.
- Render: Sodium, Iris, Flywheel ligado/desligado; sombras e seções vazias, distância de render e rebuild.
- Regressão de lojas, assentos, mesas, postes, receitas e Ponder; backup de mundo e compatibilidade de IDs históricos.

## Histórico documental preservado

> Os registros abaixo são históricos. Os estados e versões anteriores, inclusive a indisponibilidade de fichas e as conclusões antigas, não substituem os campos vigentes acima.

## Registro anterior — Create : New Furnitures — 2.0.2

## Reavaliação incremental — 07/12/2026 (alvo pendente de confirmação oficial)

O [arquivo oficial 2.0.2, CF 9819514](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/9819514) recuperado confirma adição de lojas (Wooden Crate, Cardboard Crate, Stepped Stall) configuráveis com Stock Keeper/price tag, Cash Register junto a Stock Ticker, postes em todas as madeiras, recipes e reposicionamento da aba criativa. Evidência nova fecha lacuna do patch anterior. A atualização solicitada pelo usuário implica publicação posterior: [manifestos secundários NeoForge 1.21.1](https://modpacks.ch/modpacks/895864/delta-s-just-give-me-features) registram `create_new_furnitures-2.0.5.jar`, CF 10044462; [guia de terceiros](https://create-france.com/en/wiki/create-new-furnitures-guide) documenta 2.0.4. A ficha [CF 10044462](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/10044462) e a lista atualizada não foram acessíveis; sequência 2.0.3–2.0.5, canal e versão-alvo mais recente não confirmados em fonte oficial. Não declarar 2.0.2 como instalação atual verificada nem promover 2.0.5 sem confirmar o projeto/arquivo oficial. Baseline documental 2.0.2 preservada, alvo candidato 2.0.5; item permanece na fila. Risco de migração de saves 1.x→2.x permanece conforme alerta do autor. Não realizar testes ou alterar configs.


## Propriedades vigentes — 27/11/2026

- **Mod:** Create : New Furnitures
- **Arquivo JAR instalado (declarado):** `create_new_furnitures-2.0.2.jar`
- **Versão instalada declarada:** `2.0.2` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #144 (preservada).
- **Categoria CurseForge / pasta:** Addons + Cosmetic + Create + Structures + Utility & QoL.
- **Função:** Linha 2.0 reescrita: kits de pontes para trilhos Create, postes de iluminação, assentos e mesas modulares. A linha 1.x é histórica e não deve ser usada como autoridade de IDs/receitas da 2.x.
- **Atualização/Status:** `1.1.2` → `2.0.2`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local/metadata não relidos.
- **Estado da pesquisa:** Auditoria incremental parcial; versão-alvo e basename oficiais confirmados, reescrita 2.0 documentada, delta específico dos patches não recuperado. Prefixo pré-existente preservado como certificação da baseline histórica, não como certificação integral da nova implementação. Sem homologação de runtime.
- **Dependências / compatibilidade / riscos:** **RISCO CRÍTICO DE MIGRAÇÃO:** o autor informa expressamente que a 2.0 não converte blocos colocados pela 1.x e desaconselha atualizar mundos que os utilizam. Não abrir mundo de produção sem backup/restauração testada e estratégia de remoção/reconstrução; atualização documental não autoriza conversão de save. Create >=6.0.10, ambos os lados; Create 6.0.10 consta no índice #116. Validar registros antigos/novos (mod_id runtime não medido), seat lifecycle, pontes em curvas/slope, suportes, ferramentas, receitas, persistência e renderização. Não presumir que blocos, receitas ou IDs antigos permanecem. Sem QA.
- **Fonte:** [publicação ou página oficial CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures).
- **Procedência:** declaração expressa do usuário e publicação oficial; sem atribuir hash/metadata do novo binário sem inspeção.

## Auditoria incremental das publicações

- 2.0.0 — 25/11/2026, [file 9812449](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/9812449): reescrita ampla declarada; a descrição oficial atual da linha 2.0 detalha pontes aplicadas a trilhos existentes, seguindo retas, curvas, inclinações e curvas em S; seis materiais (andesite, brass, copper, railway, industrial iron, oxidized copper), quatro estilos selecionáveis por wrench e suportes adaptados ao terreno. Kit na offhand durante colocação de curva ou clique em curva existente; para reta, selecionar extremidades; sneak+clique com kit remove a ponte. Postes multibloco em onze madeiras, cinco formatos mais poste pequeno, altura/rotação/formato ajustáveis por wrench e encaixe de lanternas; quebra devolve o item do poste segundo descrição. Nove tipos de assentos tingíveis; cinco mesas em onze madeiras, união de mesas de mesma altura, pernas de madeira/andesite/industrial iron. Receitas novas e Ponder de ponte; a receita de kit rende oito. Não atribuir todos os recursos a um patch específico da série sem changelog próprio.
- 2.0.1: publicação intermediária não confirmada (busca por versão e arquivo sem resultado); não presumir que tenha existido ou atribuir correções.
- 2.0.2 — 25/11/2026: versão Release NeoForge 1.21.1 e basename confirmados no Main File do projeto CurseForge ID 1162995; o link oficial aponta ao [file 9819514](https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures/files/9819514), cuja ficha individual não foi recuperada. Changelog específico .0→.2 não disponível. **Auditoria incremental parcial; versão e JAR sincronizados, sem alegação de certificação integral da reescrita.** A existência de 1.1.3 Forge 1.20.1 não a torna intermediária para NeoForge 1.21.1.

## Histórico documental preservado

> Os dados abaixo correspondem aos snapshots e auditorias anteriores. Versões físicas, candidatas, não instaladas, hashes, dependências e estados históricos não se sobrepõem às propriedades vigentes. A linha 1.x foi substituída por uma reescrita: não usar seus IDs, receitas, internals ou comportamento como autoridade da 2.x sem confirmação.

> **Autoridade física atual — 23/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#144**: JAR `create_furnitures-1.1.2-neoforge-1.21.1.jar`, mod id `create_furnitures`, runtime `1.1.2`, SHA-1 `0c10c3a0aac7b095b295d89aca6f76399d9e035f`.

## Propriedades do registro

- **Mod:** Create: Furnitures
- **Arquivo JAR:** create_furnitures-1.1.2-neoforge-1.21.1.jar
- **Versão 1.21.1:** 1.1.2
- **Categoria:** Visual, Tecnologia
- **Função:** Addon decorativo/funcional de Create com tables, chairs, stools, pillars, variantes em casings/cores e assentos funcionais.
- **Dependências:** Create 6.0.10 físico. Upstream declara compatibilidade com Create 5/6 em Minecraft 1.20.1/1.21.1.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Riscos centrais: seat/mount state órfão, multiplayer occupant desync, dismount inseguro, regressão de FPS em Bridge Structures, custo de render/modelos e overlap de recipes com outros furniture mods.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/create-new-furnitures
- **Procedência:** modlist.txt física atual de 16/09/2026 + runtime `create_furnitures` 1.1.2 + CurseForge oficial revalidado em 20/09/2026; 1.1.2 permanece a release específica para NeoForge 1.21.1.
- **Observações:** JAR físico `create_furnitures-1.1.2-neoforge-1.21.1.jar`, mod id `create_furnitures`, runtime 1.1.2; a modlist marca o artefato como MCreator mod. Projeto upstream: Create : New Furnitures. Release 1.1.2 corrige FPS em Bridge Structures.
- **Atualização/Status:** REVALIDADO EM 20/09/2026 — lote físico #143: create_furnitures-1.1.2-neoforge-1.21.1.jar / 1.1.2 confirmados; furniture families, seat lifecycle, Stone Cutter recipes e Bridge Structures/FPS regression permanecem atuais.
- **Decisão:** Sem decisão
- **Sobreposição:** Compartilha espaço decorativo/assentos com Immersive Furniture 0.3.3+1.21.1 fisicamente presente. Sobreposição é por conteúdo/estética/recipes; `[Let's Do] Furniture` não está mais presente na modlist física atual.

# Dossiê operacional — padrão Alex's Mobs
> 🪑 **Identidade física confirmada:** `create_furnitures-1.1.2-neoforge-1.21.1.jar`, mod id `create_furnitures`, runtime `1.1.2`, NeoForge 1.21.1. A modlist identifica o artefato como **MCreator mod**; a publicação oficial chama o projeto de **Create : New Furnitures**.

## 1. Papel e authority
Create: Furnitures é um addon decorativo/funcional inspirado na estética do Create. Ele owns seus móveis, modelos, recipes e comportamento de assento. **Create 6.0.10** permanece owner dos casings/materiais Create usados nas receitas e de qualquer infraestrutura Create referenciada; o addon não substitui máquinas ou kinetics do Create.
## 2. Famílias de furniture publicadas
O upstream confirma **tables, chairs e stools**. As mesas/cadeiras usam quatro famílias visuais derivadas de materiais Create, incluindo Andesite Casing, Copper Casing, Railway Casing e Brass Casing. O projeto também informa quatro cores para os tipos de furniture.
A ficha não converte essa descrição em contagem de registry sem source/JAR dump específico.
## 3. Chairs e seat behavior
As chairs são funcionais: jogadores podem sentar nelas. Isso cria state de montagem/seat além do visual. A seat entity/implementation interna não foi publicada com source pin na evidência disponível; portanto não inventar entity ID, packet ou classe.
O servidor deve permanecer authority de mount/dismount e posição do jogador.
## 4. Stools
Stools são outra família de assento/decor. Devem ser tratados como conteúdo próprio do addon. Se também permitirem seat em todos os variants, o comportamento precisa ser validado no runtime; a descrição pública confirma a família, mas não detalha cada variante funcional individualmente.
## 5. Pillars
O projeto publica **Small Andesite Pillar, Small Brass Pillar e Tall Andesite Pillar**. São conteúdo arquitetônico/decorativo, não componentes cinéticos por default. Não inferir stress transmission ou função estrutural apenas pela estética Create.
## 6. Recipes e Stone Cutter
O upstream informa que os móveis usam **Create Casings no Stone Cutter**. Isso integra a progressão material ao Create sem transferir ownership dos casings. Datapacks/KubeJS podem alterar recipes; o recipe efetivamente carregado é authority.
## 7. “Assembly Line” — limite da evidência
A descrição de projeto afirma compatibilidade com maquinaria avançada do Create, citando **Assembly Line**. Esse texto é amplo e não especifica process type, recipe ID ou máquina exata para a build 1.1.2. Portanto esta ficha não inventa uma cadeia automatizada concreta a partir dessa frase de marketing.
## 8. Bridge Structures na 1.1.2
O changelog exato da build 1.1.2 registra duas mudanças: **“Fix FPS on Bridge Structures”** e adição de uma descrição para explicar como bridge structures funcionam.
O upstream consultado não detalha suficientemente a implementação de “Bridge Structures”. O fato confirmado é que essa superfície existia e tinha regressão de FPS. Rendering/performance nela é regression gate obrigatório, sem inferir worldgen, entidade ou algoritmo específico.
## 9. Create 5 / Create 6
A página do projeto declara compatibilidade com **Create 5 e Create 6** em Minecraft 1.20.1/1.21.1. O pack usa Create 6.0.10. Isso é compatibilidade declarada, não prova de ausência de regressões com a combinação exata do modpack.
## 10. Sobreposição decorativa no pack
O pack também contém **Immersive Furniture 0.3.3+1.21.1**. A sobreposição é majoritariamente de função decorativa/assentos e deve ser avaliada por blocos, estética, recipes e custo real; não há base para declarar duplicidade técnica integral. **\[Let's Do\] Furniture não está mais presente na modlist física atual.**
## 11. Client/server e multiplayer
Models/textures são client-facing. Placement, recipe consumption e seat/mount state são server-authoritative. Dois jogadores não podem ocupar de forma incoerente o mesmo assento quando o provider só permite um occupant.
## 12. Lifecycle de assentos
Testar sit→dismount, block break enquanto ocupado, chunk unload, teleport, death, dimension change e restart. O sistema não pode deixar player preso em mount invisível, seat órfão ou duplicar occupant state.
## 13. Performance e rendering
A própria 1.1.2 é um fix de FPS para Bridge Structures. O pack grande e visualmente pesado aumenta a relevância desse gate. Medir client FPS/frame time perto de múltiplas structures/móveis; não transformar o changelog em garantia de performance para o pack atual.
## 14. Riscos
1. Seat entity/state fica órfão após quebra/unload.
2. Dois players ocupam o mesmo assento por desync.
3. Dismount posiciona o jogador dentro de bloco.
4. Bridge Structures reproduzem queda de FPS corrigida na 1.1.2.
5. Grande quantidade de models/furniture aumenta custo de render/chunk rebuild.
6. Stonecutter recipes colidem com outro addon decorativo.
7. Marketing de “Assembly Line” é interpretado indevidamente como integração técnica não comprovada.
8. Create version drift altera casing/recipe assumptions.
## 15. Matriz de testes
- [ ] Dedicated server inicia com Furnitures 1.1.2 + Create 6.0.10.
- [ ] Tables/chairs/stools e pillars aparecem uma única vez e usam recipes válidas.
- [ ] Chairs permitem sit/dismount sem ghost mount.
- [ ] Quebrar assento ocupado libera o jogador com segurança.
- [ ] Chunk unload/reload e restart não deixam seat órfão.
- [ ] Multiplayer mantém occupant state coerente.
- [ ] Stone Cutter consome casing/material exatamente uma vez.
- [ ] Bridge Structures não reproduzem regressão severa de FPS da versão anterior.
- [ ] Grande conjunto de furniture não causa regressão de render anormal no cenário de teste.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 16. Evidências e limites
A modlist física confirma JAR, mod id `create_furnitures`, runtime 1.1.2 e origem MCreator. CurseForge oficial confirma NeoForge 1.21.1, conteúdo tables/chairs/stools/pillars, quatro materiais/cores, recipes via Stone Cutter e o changelog 1.1.2 de Bridge Structures. Não foi localizado source público matching da build; internals de seat, bridge e registries permanecem fail-closed.
> 🔒 Boundary canônico: **o addon owns furniture/seat behavior; Create fornece estética/materiais base**. A principal superfície técnica além de decoração é lifecycle de assentos, seguida pela regressão de FPS em Bridge Structures corrigida na 1.1.2.

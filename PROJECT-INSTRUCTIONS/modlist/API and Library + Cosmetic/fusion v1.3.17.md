# Fusion (Connected Textures) — 1.3.17

> **Estado vigente — 08/12/2026:** atualização declarada pelo usuário de `1.3.15+a` (metadata histórica da distribuição 1.3.15a) para **1.3.17**, Minecraft 1.21.1 / NeoForge. O inventário documental é sincronizado pela declaração, sem inspeção do JAR local. Certificação histórica Notion → GitHub continua pendente; sem prefixo ✅-. Pasta preexistente preservada, sem reorganização estrutural.

## Propriedades do registro

- **Mod:** Fusion (Connected Textures), SuperMartijn642, CurseForge project ID 854949.
- **Arquivo JAR instalado (declarado):** `fusion-1.3.17-neoforge-mc1.21.1.jar` — basename de distribuição CurseForge corroborado por [catálogo secundário](https://modpacks.ch/mods/minecraft/854949/fusion-connected-textures?version=1.21.1); ficha individual [10041117](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/10041117) não abriu. A [publicação oficial Modrinth](https://modrinth.com/mod/fusion-connected-textures/version/bMsje0Q7) confirma versão e alvo.
- **Versão 1.21.1 instalada declarada:** `1.3.17` (versão de distribuição; metadata interna do novo JAR não inspecionada).
- **Categoria:** API and Library + Cosmetic, confirmadas no [projeto CurseForge](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures).
- **Decisão:** Sem decisão.
- **Estado da pesquisa:** publicações 1.3.15b, 1.3.16 e 1.3.17 e seus changelogs revalidados; certificação de paridade histórica Notion pendente; sem QA ou leitura binária local.
- **Estado no pack:** versão 1.3.17 declarada instalada em 08/12/2026; integração documental ao GitHub.
- **Fonte:** https://github.com/SuperMartijn642/Fusion/tree/neoforge-1.21 ; https://modrinth.com/mod/fusion-connected-textures/version/bMsje0Q7
- **Função:** biblioteca de renderização e recursos de modelos/texturas, incluindo connected, scrolling e continuous textures, overlays, modelos de entidades/jogadores e modifiers condicionais.
- **Dependências:** Minecraft 1.21–1.21.1, NeoForge, Java 21 no perfil; publicação Modrinth indica client-side. Sem novo piso de dependência identificado nos changelogs; manifesto binário não lido. CurseForge rotula Client & Server genericamente, mas a FAQ informa que o mod só é necessário no cliente. Não atribuir lógica de gameplay ao servidor.
- **Compatibilidade/Riscos:** prioridade dos packs, cache/reload, seleção de tiles multithread, emissividade, translucidez, UV, tinting, continuous/scrolling textures, PBR/Iris e coexistência com outros renderers. Fixes 1.3.17 reduzem superfícies de regressão conhecidas, mas não homologam o stack real.
- **Sobreposição:** EMF/ETF/Fresh Animations e outros loaders apenas na apresentação; sem authority sobre gameplay.
- **Observações:** a divergência antiga `1.3.15+a` (metadata) versus `1.3.15a` (distribuição) é histórica e não é extrapolada para 1.3.17. Não há hash ou metadata local novos.
- **Procedência:** declaração do usuário de 08/12/2026; publicações oficiais [1.3.15b](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/8942891), [1.3.16](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/9070353) e [1.3.17](https://modrinth.com/mod/fusion-connected-textures/version/bMsje0Q7); snapshot anterior de 22/09/2026 preservado abaixo.
- **Atualização/Status:** 08/12/2026 — sincronização documental 1.3.15+a → 1.3.17; sem selo e sem mudança de pasta. A divergência de origem Notion não foi sanada.
- **Data da última decisão:** 2026-09-07.

## 1. Identidade e versão

- **Mod ID:** `fusion` (snapshot histórico); novo manifesto não lido.
- **Versão de distribuição vigente:** 1.3.17, Release para NeoForge 1.21/1.21.1, data 04/12/2026 corroborada pelo catálogo de distribuição; sem versão posterior encontrada para este alvo.
- **JAR declarado:** `fusion-1.3.17-neoforge-mc1.21.1.jar`.
- **Snapshot físico histórico (22/09/2026; ordem #294, 587 entradas top-level incluindo modloader):** `fusion-1.3.15a-neoforge-mc1.21.1.jar`, metadata `1.3.15+a`, SHA-1 `d29d0d1e0e7a9014fc8e0da69db8f019f458d002`. Não utilizar o SHA-1 antigo para 1.3.17.

> As seções de versões anteriores abaixo são históricas e não revogam a versão declarada no cabeçalho.

## 2. Papel no modpack

Fusion fornece loaders e extensões de resource/model para resource packs e mods. Sua função é permitir materiais e modelos visuais mais expressivos sem alterar state lógico de blocos, entidades ou itens. O projeto é útil como infraestrutura para packs que dependem de connected textures, overlays, animações de textura, modelos customizados e condições visuais.

## 3. Connected textures

A documentação oficial confirma **sete layouts de connected textures**. Fusion decide qual variante visual renderizar conforme vizinhança/condições, mas não altera o bloco real nem cria conexão lógica de gameplay. Qualquer integração própria deve tratar adjacency visual separadamente de capability, redstone, pipes ou connectivity funcional.

## 4. Scrolling e continuous textures

Fusion suporta scrolling textures e continuous textures que podem atravessar múltiplos blocos visualmente. Isso introduz state de render derivado de posição/tempo, não state persistente do mundo. Resource reload precisa reconstruir esses materiais sem deixar cache antigo.

## 5. Block overlays

Overlays permitem compor textura/modelo adicional sobre blocos. A prioridade de resource pack e o modelo base continuam relevantes: dois packs podem tentar alterar a mesma superfície. O resultado visual não deve ser usado para inferir ownership, bloco real ou propriedade server-side.

## 6. Custom entity models e modifiers

Fusion suporta modelos customizados de entidades e modificadores condicionais. Condições documentadas incluem altitude, biome, dimension e age. A linha 1.3.15 acrescenta suporte a custom player models com skin textures. Essas condições são client render logic; o servidor continua authority da entidade, idade real, dimensão e demais dados sincronizados.

## 7. Evolução histórica 1.3.13–1.3.15a — correção factual pós-migração

> **Correção factual de 01/10/2026.** A versão migrada do dossiê atribuía à **1.3.15a** um fix de IDs de modelo NeoForge em data generation e descrevia 1.3.15/1.3.14 de forma incompatível com o changelog oficial atual. O arquivo changelog.md da branch oficial neoforge-1.21 e o CurseForge da release 1.3.15b confirmam a sequência abaixo. O registro antigo não é mantido como fato técnico.

Mudanças oficiais relevantes da linha instalada:

- **1.3.15a:** corrige **animated textures** usando frame index incorreto quando os frames não estão em ordem sequencial;
- **1.3.15:** corrige ambientocclusion, shade e emissive que nem sempre eram aplicados a texture types com subtextures como connecting e random; corrige o predicate is_biome sempre avaliando false em chunk geometry;
- **1.3.14a:** corrige render_type de modelos NeoForge tornando modelos invisíveis sem outro custom render type e corrige custom geometry NeoForge sendo bakeada como modelo regular;
- **1.3.14:** adiciona DefaultModelTypes#BLOCK_ENTITY_MARKER, corrige parent minecraft:builtin/entity não marcado como custom item renderer, registra DefaultModelTypes#ITEM_MODEL_GENERATOR e corrige crash com Iris PBR quando empty tiles produzem número diferente de sprites;
- **1.3.13:** adiciona consulta de render types por texture type, integração com Iris para normal/specular maps e vários fixes de missing model, subtextures, is_face_visible em item model, minimaps e world context.

Esses fixes tornam model cache, lighting, render layer, PBR/Iris, predicates e resource reload regression gates diretos.

## 8. Client / server

A FAQ oficial é explícita: Fusion só é necessário no cliente e **não faz nada no servidor**. Portanto:
- não deve ser hard dependency server-side de lógica de gameplay própria;
- dedicated server sem Fusion não deve depender de suas classes;
- dois clientes podem apresentar recursos Fusion diferentes sem mudar world state, desde que o conteúdo base seja compatível.

## 9. Lifecycle

Validar cold client boot, resource-pack enable/disable, mudança de prioridade de packs, F3+T/resource reload, login/reconnect, dimension change, model bake/rebake e alteração de skin/player model. Cache derivado precisa ser descartado quando resources mudam.

## 10. Integrações e sobreposição

Fusion pode coexistir com EMF/ETF, resource packs de connected textures, Fresh Animations e outros frameworks visuais. Coexistência não implica integração automática. O risco real surge quando duas camadas alteram o mesmo model/material/entity renderer ou assumem ownership da mesma textura.

## 11. Riscos técnicos

- conflito de model loader/resource priority;
- stale cache após resource reload;
- connected texture escolhida com vizinhança visual incorreta;
- lighting/render layer regressions;
- custom player/entity model colidindo com outro renderer;
- outline/transparency incorretos;
- client classloading indevido por consumidor server/common;
- data generation usando IDs incompatíveis com NeoForge;
- diferenças entre resource packs de clientes serem confundidas com state server-side.

## 12. Matriz de testes obrigatória

- [ ] Client boot com Fusion 1.3.17 e resource stack real do pack.
- [ ] Dedicated server inicia sem exigir Fusion para gameplay.
- [ ] Connected textures nos sete layouts usados por packs consumidores.
- [ ] Continuous e scrolling textures após chunk reload/dimension change.
- [ ] Overlays com packs em diferentes prioridades.
- [ ] F3+T/resource reload repetido sem textura/modelo stale.
- [ ] Custom entity models com altitude/biome/dimension/age conditions.
- [ ] Custom player model + skin texture e troca de skin/model.
- [ ] Lighting/outline/transparency em model parts emitidas.
- [ ] Coexistência com EMF/ETF/Fresh Animations e outros loaders reais do pack.

## 13. Evidências e limites

**Source histórico consultado:** `SuperMartijn642/Fusion`, branch `neoforge-1.21`; 1.3.15a foi a distribuição do snapshot anterior. Branch móvel não comprova pin de binário.
**Documentação oficial:** descrição/FAQ do projeto e changelog 1.3.13–1.3.15a.
**Limite:** Fusion é framework visual; a presença de uma feature não prova que o resource pack atual do usuário a utiliza. Consumers devem ser confirmados individualmente.
**Nenhum teste de runtime foi executado nesta catalogação.**


## 14. Atualização upstream 1.3.15b — histórico anterior à declaração de 08/12/2026
O snapshot físico histórico registrava fusion-1.3.15a-neoforge-mc1.21.1.jar / metadata 1.3.15+a. O CurseForge publicou **Fusion 1.3.15b para NeoForge 1.21.1** em 21/09/2026 (file ID 8942891).

A 1.3.15b contém dois fixes:
- corrige erro quando uma **connecting texture é renderizada sem world context** e uma empty tile é escolhida;
- corrige **item models translúcidos invisíveis** quando os gráficos estão em **Fabulous**.

Para promoção, testar connected textures em UI/item contexts sem world, modelos translúcidos em Fabulous, Iris/PBR, resource reload e os loaders visuais concorrentes já listados nesta ficha.

**Fontes upstream:** SuperMartijn642/Fusion branch neoforge-1.21, changelog.md; CurseForge file ID 8942891.

## 15. Upstream Fusion 1.3.16 — histórico de 10/10/2026

**Autoridade física histórica:** `fusion-1.3.15a-neoforge-mc1.21.1.jar`, distribuição 1.3.15a, **metadata interna `1.3.15+a`**. Esta divergência de versão continua explicitamente preservada. **O filename continua sem `✅-`** porque a inconsistência de origem Notion/documentação não foi declarada sanada. A seção anterior já registra **1.3.15b** (21/09, fixes de connecting texture sem world context/empty tile e translucency de item em Fabulous).

### 1.3.16 — 05/10/2026
A release pública **Fusion 1.3.16 para NeoForge Minecraft 1.21.1**, arquivo `fusion-1.3.16-neoforge-mc1.21.1.jar`, aparece no CurseForge. O changelog oficial de `SuperMartijn642/Fusion`, branch `neoforge-1.21`, registra:
- **Correção de arredondamento do tamanho das `continuous textures` de itens para potência de dois**: cálculo anterior estava deslocado em **uma unidade (off by 1)**.

### Cadeia completa
A promoção física deve contemplar **1.3.15a → 1.3.15b → 1.3.16** e suas três superfícies: empty connecting tiles fora de world context, item translucency em Fabulous e dimensionamento de continuous textures em item models. Não atribuir as fixes a `1.3.15a`.

### QA
Resource packs com Fusion, conectadas de blocos e continuous item textures de dimensões limítrofes (potências de 2), item model GUI/held/inventory, Fabulous, Iris/shader PBR, overlay/alpha, EMF/ETF/Fresh Animations e F3+T. Testar load/reload repetidos para prevenir cache stale, não confundir apresentação visual com datapack/gameplay authority. Sem revalidação de paridade histórica Notion, não adicionar `✅-` automaticamente.

**Fontes:** https://github.com/SuperMartijn642/Fusion/blob/neoforge-1.21/changelog.md ; https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/all?version=1.21.1

**Estado em 10/10/2026 (histórico):** upstream 1.3.16; snapshot físico 1.3.15a, metadata 1.3.15+a.


## 16. Sincronização incremental 1.3.15a → 1.3.17 — 08/12/2026

### Cadeia de publicações

- **1.3.15b, 21/09/2026, Release NeoForge 1.21/1.21.1, [CF 8942891](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/8942891):** corrige falha de textura conectada vazia fora do contexto de mundo e visibilidade de modelos translúcidos de itens em Fabulous.
- **1.3.16, 05/10/2026, Release NeoForge 1.21/1.21.1, [CF 9070353](https://www.curseforge.com/minecraft/mc-mods/fusion-connected-textures/files/9070353):** corrige cálculo de arredondamento do tamanho de continuous textures de itens para potência de dois.
- **1.3.16a:** publicação encontrada para a linha 26.3; não foi localizada para NeoForge 1.21.1 no catálogo filtrado nem no histórico da distribuição-alvo. Não faz parte da cadeia do perfil.
- **1.3.17, 04/12/2026, Release NeoForge 1.21/1.21.1, [Modrinth oficial bMsje0Q7](https://modrinth.com/mod/fusion-connected-textures/version/bMsje0Q7):** delta detalhado abaixo. File ID CurseForge 10041117 e nome de distribuição corroborados por [registro secundário](https://modpacks.ch/modpacks/1853644/widelczyki-forks); acesso direto à ficha CF falhou. A lista CF filtrada recuperada está em cache anterior à 1.3.17. A publicação oficial Modrinth confirma o alvo e seu changelog; não alegar leitura do JAR ou igualdade binária entre plataformas.

### Mudanças 1.3.17, efeito e QA pertinente

- Melhora de desempenho das connected textures e de seus predicados, sem benchmark quantitativo publicado nesta fonte.
- Corrige seleção intermitente de tiles incorretos quando chunks são construídos em múltiplas threads. Testar reconstrução de chunks e F3+T.
- Corrige propriedades de emissão de luz em elementos/faces de modelos e aplicação de emissividade, tipo de render e tingimento em texturas scrolling. Testar materiais com essas propriedades e Iris/PBR.
- Corrige frames na fase de retorno de animações scrolling do tipo `reverse`.
- Corrige crash em `PropertyStore#getProperty` quando a propriedade foi definida apenas sem contexto.
- Adiciona `min_version` como alias de `minimum_version` nos metadados `fusion` do resource pack; não substitui nem remove a chave anterior.
- Corrige geração dos dados de modelos para UV de faces e texturas `force_translucent`.
- Corrige mensagem do predicado `potion`, que citava incorretamente `enchantment`, e melhora diagnóstico de `type`/`origin` inválidos em transforms de modelos compostos.

Não há novos blocos, itens ou mecânicas de gameplay anunciados nessa cadeia, nem mudança de dependência mínima publicada nas notas consultadas. A biblioteca permanece uma camada de apresentação. A ausência de alteração anunciada não comprova identidade de manifesto ou código. Sem comparação de JARs, smoke test, benchmark ou teste multiplayer. A sincronização da declaração é distinta da certificação histórica; o dossier permanece sem selo. A busca de referência global pelo basename antigo retornou zero resultados, mas não constitui verificação exaustiva de todos os arquivos do repo.

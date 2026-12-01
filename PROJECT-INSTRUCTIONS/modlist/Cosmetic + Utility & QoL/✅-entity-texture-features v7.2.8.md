# [ETF] Entity Texture Features - [Fabric & Forge] — 7.2.8

## Propriedades vigentes — 01/12/2026

- **Mod:** [ETF] Entity Texture Features - [Fabric & Forge]
- **Arquivo JAR instalado (declarado):** `entity_texture_features-7.2.8-1.21-neoforge.jar` (identidade da release oficial Modrinth; basename/CF ID corroborados por manifestos, página individual CF inacessível)
- **Versão instalada declarada:** `7.2.8` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #256 (preservada).
- **Categoria CurseForge / pasta:** Cosmetic + Utility & QoL.
- **Atualização/Status:** `7.2.1` → `7.2.8`.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção do JAR local.
- **Estado da pesquisa:** cadeia anterior reaproveitada; .8 confirmada pelo Modrinth oficial, página CF individual inacessível; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** consultar seção vigente abaixo; divergências não bloqueiam sincronização documental. Mínimos exatos não inferidos.
- **Fonte:** https://modrinth.com/mod/entitytexturefeatures/version/POS2TzMU
- **Procedência:** declaração do usuário, publicação oficial e evidências qualificadas abaixo; sem novo SHA ou metadata binária.

## Auditoria incremental e contrato vigente

Reutilizada auditoria existente de 7.2.2–7.2.6: campo id em NBT (.2); isolamento de render state e francês (.3); shoulder parrots e propriedades usingShaders/resourcepack (.4); menos alocações (.5); testes de NBT por entidade mais rápidos (.6). 7.2.7 (03/11): revisão anterior registra correções de versões posteriores e traduções, sem delta funcional específico 1.21.1 confirmado. **7.2.8 (29/11)**: [release oficial Modrinth NeoForge 1.21–1.21.1](https://modrinth.com/mod/entitytexturefeatures/version/POS2TzMU) e [catálogo CF](https://www.curseforge.com/minecraft/mc-mods/entity-texture-features-fabric/files/all?page=1&pageSize=20&version=1.21.1); arquivo CF 9883831 corroborado por manifestos de modpacks (https://modpacks.ch/modpacks/1840917/patikerealismlus), página individual CF inacessível durante consulta, não alegar leitura direta. Correções em skin tool e crash com Skin Shuffle antigo (funcionalidade pode continuar incompleta), vazamento com skull piles de Amendments, transparência de skins antigas 64x32, carregamento de player skin features; leitura NBT de listas indexadas e falhas de propriedades que repetiam logs por frame, texto não inglês em .properties, name formatado e biomas datapack com IDs aninhados; restabelece EMF texture overrides após erro de render emissive/enchanted, corrige níveis de profissão villager. Fixes explicitamente 1.21.5+/1.21.9+/26.x não devem ser projetados para 1.21.1. Client-only, QA com EMF (item 45), Sodium beta.3, Iris, Amendments 2.3.2 e packs. Sem medição de desempenho nem metadata nova.

## Histórico documental preservado

> O material abaixo corresponde a snapshots/auditorias anteriores. Afirmações de instalação, status, mecânicas, dependências e gates antigos são históricas; prevalecem as propriedades e alterações vigentes acima. Não equivale a QA da nova versão.

# Entity Texture Features

> **Autoridade física atual — 24/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#256**: JAR `entity_texture_features-7.2.1-1.21-neoforge.jar`, mod id `entity_texture_features`, runtime `7.2.1`, SHA-1 `908d09263709193b918fdc9ca0d79c9d90c4a531`.

## Propriedades do registro

- **Mod:** Entity Texture Features
- **Arquivo JAR:** `entity_texture_features-7.2.1-1.21-neoforge.jar`
- **Versão 1.21.1:** `7.2.1`
- **Categoria:** Visual
- **Função:** Client-side texture framework para random/custom/emissive/blinking entity textures e player skin features usando formatos OptiFine/ETF e regras `.properties`.
- **Dependências:** Cliente NeoForge 1.21.1. Runtime local integra com Entity Model Features 3.3.5 e Entity Sound Features 0.8.2; Iris 1.8.14-beta.1 e Sodium 0.8.13 estão presentes e são superfícies de render/shader relevantes.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Riscos em resource-pack precedence, shader emissives/PBR, random property state, player-skin transparency/cosmetics, render-layer overrides e modded entities com renderers não vanilla. EMF é compatível e usa ETF; OptiFine/OptiFabric não devem compor o mesmo stack. Shader support varia por shader. Upstream 7.2.3 corrige state leakage quando mixins de terceiros cancelam renders; 7.2.4 adiciona properties dependentes de shader/resource pack, ampliando o risco de cache stale após reload/toggle.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/entity-texture-features-fabric
- **Procedência:** modlist física atual confirma `entity_texture_features-7.2.1-1.21-neoforge.jar`, mod id `entity_texture_features`, runtime 7.2.1 e SHA-1 `908d09263709193b918fdc9ca0d79c9d90c4a531`. CurseForge + `Traben-0/Entity_Texture_Features` `CHANGELOG.MD` foram revisados para **7.2.2 → 7.2.3 → 7.2.4**; a autoridade física permanece 7.2.1.
- **Observações:** Runtime físico 7.2.1. Upstream NeoForge/Forge 1.21.1 avançou por 7.2.2, 7.2.3 e **7.2.4**. Mudanças exclusivas de outras versões de Minecraft, como o port/update para 26.3, não são projetadas como comportamento do artefato 1.21.1.
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — runtime físico permanece ETF 7.2.1. O histórico **7.2.2 → 7.2.3 → 7.2.4** foi revisado integralmente; 7.2.4 é a latest publicada para a linha 1.21.1.
- **Decisão:** Sem decisão
- **Sobreposição:** ETF é authority da variação/textura client-side. EMF controla CEM/modelos e ESF sons. Resource packs e shaders podem sobrepor apresentação; o entity provider continua authority do state gameplay.
- **Data da última decisão:** 2026-08-26

# Dossiê operacional — padrão Alex's Mobs
> **Runtime físico confirmado:** `entity_texture_features-7.2.1-1.21-neoforge.jar` · mod id `entity_texture_features` · versão `7.2.1` · NeoForge 1.21.1 · **client-side**.
## 1. Papel no modpack
Entity Texture Features (ETF) implementa variação e efeitos de textura para entities/player skins, com forte compatibilidade com formatos OptiFine e extensões próprias. É a base de textura do stack ETF/EMF/ESF.
## 2. Random/custom textures
ETF suporta random/custom entity textures via `.properties`, incluindo regras OptiFine e properties adicionais próprias. Resource packs podem armazenar variants em diretórios ETF, OptiFine ou, conforme configuração, junto das texturas vanilla/modded.
A ausência de regra correspondente deve cair no fallback documentado; não transformar missing variant em erro de gameplay.
## 3. Properties
A documentação inclui condições como biome/name/height e extensões ETF como `blocks`, `teams`, `speed`, `jumpStrength`, `maxHealth`, `hiddenGene`, `playerCreated`, `distanceFromPlayer`, `creeperCharged`, `statusEffect` e outras.
Algumas properties são avaliadas apenas no spawn/load por padrão; outras podem ser atualizadas em runtime. A config de update restrictions altera essa semântica e precisa ser considerada ao criar packs.
## 4. Emissive textures
ETF suporta emissive/glowing textures em formato OptiFine. Shaders podem possuir sua própria emissive/PBR pipeline; a documentação alerta que compatibilidade depende do shader e que duas emissive implementations podem competir.
No pack atual, **Iris 1.8.14-beta.1** está presente, então emissives precisam de QA com o shader profile real.
## 5. Blinking
Resource packs podem adicionar blink textures e ajustar frequência/duração. Sleeping/blind states também podem influenciar a apresentação quando assets adequados existem.
Blinking é exclusivamente visual e não representa sleep/vision state autoritativo.
## 6. Player skin features
ETF oferece features opcionais em skins de jogador, incluindo emissive, blinking, enchanted/transparency e outros cosmetics conforme o formato de skin. O projeto inclui opções para limitar abuso/visibilidade em contextos competitivos.
Skin cosmetics não devem criar armor, hitbox ou gameplay attributes.
## 7. Render properties
Properties não numeradas podem alterar apresentação, incluindo brightness override, suppression de certas ambient particles, hidden model parts e render-layer override como translucent/outline.
Esses overrides podem interagir fortemente com shaders e devem ser tratados como render configuration, não entity state.
## 8. Modded entities
ETF suporta entidades modded quando elas usam o caminho normal/compatível de rendering de LivingEntity. Renderers customizados podem não participar da pipeline.
Antes de criar regra para um mod, validar texture ResourceLocation e renderer real em vez de assumir path vanilla.
## 9. Configuração
O caminho oficial é:
`config/entity_texture_features.json`
A configuração também é acessível por GUI do stack Entity Features quando disponível. Alterações de config podem mudar selection/update/render behavior sem modificar resource pack.
## 10. EMF
EMF 3.3.5 está instalado e **depende do ETF** para parte de suas capacidades, incluindo random model/texture integration e config. ETF não fornece Custom Entity Models; esse ownership é do EMF.
## 11. ESF
ESF 0.8.2 usa o mesmo ecossistema de `.properties` e pode correlacionar sound/model/texture suffixes/rules. ETF continua responsável pela textura; ESF não deve escolher gameplay variant.
## 12. Iris / Sodium
Iris 1.8.14-beta.1 e Sodium 0.8.13 estão no pack. O projeto ETF declara compatibilidade com Sodium e compatibilidade de shaders variável conforme shader. Regressões devem ser reproduzidas com o shader/resource-pack real, não apenas em vanilla rendering.
## 13. Client / Server
Toda seleção de texture, skin feature, emissive, blink e render override é client-side. O servidor envia entity state normal; clientes podem renderizar variants diferentes sem alterar gameplay.
## 14. Lifecycle
Validar:
- resource-pack load/reload;
- config reload/restart;
- entity spawn/load;
- name/team/status change para properties atualizáveis;
- player skin refresh;
- dimension change;
- reconnect;
- shader toggle/reload;
- EMF/ESF update;
- texture resource missing/corrupt.
## 15. Multiplayer
Random texture selection pode depender de dados disponíveis no cliente, mas não pode alterar entity identity/state no servidor. Player skin features devem permanecer apresentação local.
## 16. Riscos
1. `.properties` inválido ou path incorreto;
2. variant gap/arquivo ausente;
3. update restrictions produzirem texture stale;
4. emissive duplo com shader;
5. PBR/render-layer conflict;
6. player skin transparency/cosmetic abuse;
7. modded renderer não passar pela pipeline ETF;
8. resource-pack precedence substituir variant;
9. EMF/ETF version mismatch;
10. ESF property cross-reference stale;
11. resource reload manter cache antigo;
12. confundir texture variant com entity gameplay variant.
## 17. Matriz de testes
1. ETF 7.2.1 sem EMF/ESF em resource pack simples.
2. Random texture por biome/name/team.
3. Property atualizável mudando em runtime.
4. Emissive com shader Iris atual.
5. Blink texture.
6. Player skin feature em first/third person.
7. Modded entity com renderer compatível.
8. EMF random model + ETF texture variant.
9. ESF sound variant correlacionado ao textureSuffix.
10. Resource reload e reconnect.
11. Shader on/off e mudança de resource pack.
**Esta catalogação não afirma que esses testes foram executados.**
## 18. Evidências
- modlist física atual: JAR/mod id/version + EMF/ESF/Iris/Sodium atuais;
- CurseForge/GitHub oficiais ETF: random/custom/emissive textures, player skin features, blinking, config e compatibilities;
- RANDOM_GUIDE/changelog oficial: properties, directories, render overrides e update semantics.
> **Boundary canônico:** ETF controla **textura/apresentação client-side**. Modelos pertencem ao EMF; sons ao ESF; gameplay permanece no entity provider.


## 19. Histórico upstream 7.2.2 → 7.2.4 — não instalado
A autoridade física continua em **ETF 7.2.1**. A linha 1.21.1 recebeu três releases posteriores.

### 7.2.2
- reintroduz o campo `id` em todas as leituras de property baseadas em **NBT**; o changelog observa que esse campo normalmente não existe no NBT de entidade já carregada;
- corrige captures que quebravam **EMF texture overrides** em versões Minecraft 1.21.9–26.1; esse recorte não é retroprojetado como bug confirmado do runtime 1.21.1;
- inclui manutenção de port para 26.3, sem efeito funcional atribuído ao artefato 1.21.1.

### 7.2.3
- corrige vários casos em que **mixins de terceiros cancelando um render** deixavam estado que corrompia renders subsequentes;
- corrige localization francesa.

O primeiro ponto é material neste pack: ETF/EMF compartilham uma pipeline de render com muitos mods. Cancelamento por outro mod não deve contaminar a próxima entidade, textura, emissive layer ou model render.

### 7.2.4
- corrige problema de **shoulder parrots** que também afetava EMF;
- adiciona a property **`usingShaders`**, permitindo variar texturas ETF e modelos EMF conforme shaders do Iris estejam ativos;
- adiciona a property **`resourcepack`**, permitindo variar texturas ETF e modelos EMF conforme resource packs carregados.

Impacto: `usingShaders` e `resourcepack` tornam seleção de asset dependente do estado visual carregado. Toggle/reload de shader ou resource pack precisa invalidar/reavaliar caches sem alterar entity state no servidor.

Gate de promoção 7.2.1→7.2.4: NBT property `id`; render cancelado por terceiro seguido por outra entidade; shoulder parrot; EMF overrides; `usingShaders` com Iris on/off; `resourcepack` com troca de packs; resource reload; reconnect; emissives/blinking/random variants sem state leakage.

Fonte upstream: `Traben-0/Entity_Texture_Features`, `CHANGELOG.MD` oficial; CurseForge confirma 7.2.2, 7.2.3 e 7.2.4 para 1.21.1.

## 20. Atualização ETF 7.2.5 — 10/10/2026

**Instalado segundo snapshot físico:** `entity_texture_features-7.2.1-1.21-neoforge.jar` / 7.2.1; EMF 3.3.5 e Iris/Sodium físicos. O dossiê já documenta a cadeia **ETF 7.2.2 → 7.2.3 → 7.2.4**, incluindo NBT property `id`, render state contamination após cancelamento de terceiros, shoulder parrots, `usingShaders` e `resourcepack`. A nova release **7.2.5-neoforge-1.21** foi publicada em **04/10/2026** para Minecraft 1.21/1.21.1, e é o teto publicado da plataforma em 10/10.

**Delta exato 7.2.5** no changelog oficial `Traben-0/Entity_Texture_Features`, `CHANGELOG.MD`: **“reduced per frame allocations to improve performance”**. É otimização de alocação por frame no subsistema de texturas e camadas, sem feature nova de gameplay anunciada. Não afirmar redução percentual de GC ou FPS sem benchmark do pack.

**Cadeia integral:** 7.2.1 → 7.2.2 → 7.2.3 → 7.2.4 → **7.2.5**. A compatibilidade deve ser coordenada com a evolução de **EMF até 3.3.11**, documentada no lote #47, além de renderers de outros mods, entity sounds, shader Iris, resource packs CEM/OptiFine format e sincronização de asset change. Atualizar ETF sem verificar EMF e regressões de third-party cancellation pode invalidar o objetivo dos fixes 7.2.3–7.2.4.

**QA obrigatório:** pack de recursos real com conditional properties `usingShaders`/`resourcepack`, troca de shader/resource pack, F3+T, skin player/shoulder parrots, random/blinking/emissive, render cancel seguido de entidades distintas, animação EMF e shader PBR, profiling de heap allocations por frame e FPS em cena densa antes/depois; dedicado sem classloading client render. Não alterar ownership de entidades/data server-side.

**Fontes:** https://github.com/Traben-0/Entity_Texture_Features/blob/ETF-Main/CHANGELOG.MD ; https://www.curseforge.com/minecraft/mc-mods/entity-texture-features-fabric/files/all?version=1.21.1

**Estado:** upstream 7.2.5 documentada, versão física 7.2.1 preservada; testes não executados.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** [ETF] Entity Texture Features - [Fabric & Forge]
- **Último candidato 1.21.1 / NeoForge localizado:** **7.2.6 (Release, 15/10)**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Testar com EMF, resource packs, emissive/random textures, ImmediatelyFast/shaders e reload; manter boundary client-only.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/entity-texture-features-fabric

## Auditoria release-by-release ETF 7.2.1 → 7.2.6 — lote 31–40 (22/10/2026)

**Instalado:** Entity Texture Features 7.2.1 NeoForge Minecraft 1.21.1; **publicação mais nova** 7.2.6 Release NeoForge 1.21.1 (15/10). Changelog oficial do repositório `ETF-Main/CHANGELOG.MD` discrimina todas as cinco revisões 7.2.2–7.2.6. Versões para 26.x não são JARs válidos para este perfil.

| Versão | Delta oficial e limitação |
|---|---|
| **7.2.2** | Reintroduz campo `id` nas leituras de propriedade NBT. Correção de captura para EMF texture overrides **explicitamente 1.21.9–26.1**, não supor que esse bug ocorre em 1.21.1. |
| **7.2.3** | Corrige estado de render contaminado após mixins de terceiros cancelarem render; corrige tradução francesa. |
| **7.2.4** | Corrige papagaios no ombro em interação com EMF; acrescenta propriedades `usingShaders` (condicionadas a Iris) e `resourcepack`, que também controlam variantes de modelos EMF por shader/pack ativo. |
| **7.2.5** | Reduz alocações de objetos por frame para melhorar desempenho/render, sem prometer FPS específico do pack. |
| **7.2.6** | **Acelera testes de propriedade NBT por entidade**, incluindo a função NBT de animação EMF; não representa mudança de registries ou dados persistentes do servidor. |

**Gate:** EMF versão instalada versus candidata, Fresh Animations/ETF skin features, skin layers, player shoulder parrots, configs random/emissive, resource packs OptiFine properties e selectors `usingShaders`/`resourcepack`, shaders Iris e load/reload F3+T, cancelar render seguido de render de outra entidade, heap allocation e FPS controlados. **Client-only**, não requer instalação no servidor dedicado para alterar loot/gameplay. Sem medição de desempenho executada.

Fonte: https://github.com/Traben-0/Entity_Texture_Features/blob/ETF-Main/CHANGELOG.MD ; https://www.curseforge.com/minecraft/mc-mods/entity-texture-features-fabric/files/all?version=1.21.1 .

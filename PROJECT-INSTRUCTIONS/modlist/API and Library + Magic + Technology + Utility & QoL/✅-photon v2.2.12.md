# Photon — 2.2.12

## Estado documental vigente — 07/12/2026

- **Posição física histórica:** 442
- **JAR instalado (declaração do usuário):** `photon-neoforge-1.21.1-2.2.12-all.jar`
- **Versão publicada e declarada instalada:** `2.2.12` (Release); Minecraft 1.21.1 / NeoForge.
- **Projeto e arquivo oficial:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/photon/files/10077595).
- **Categorias oficiais:** API and Library + Magic + Technology + Utility & QoL.
- **Proveniência:** atualização declarada pelo usuário em 07/12/2026; arquivo oficial conciliado, sem leitura de metadata/hash local nem teste de execução. Dependências documentais antigas não impedem o registro.

## Auditoria incremental: 2.2.6.a → 2.2.12

Histórico anterior preservado abaixo: 2.2.7, 2.2.8, 2.2.9, 2.2.10, 2.2.11 e [2.2.11.a](https://www.curseforge.com/minecraft/mc-mods/photon/files/9684468) (18/11: crash ao redimensionar janela na inicialização). 2.2.12 (06/12): configurações de emitter (prewarm, delay, speed, playOnAwake, stop actions, seed, emissão por distância, gravidade/escala e fonte de velocidade); forças estilo Unity, rotação, curl noise, triggers/cápsula, máscaras/mesh, limite e herança de subemitters, trails locais/ribbon, orientação/pivôs/stretch/sorting/camera anchor, animação UV, gradientes/curvas, RNG por canal; unpack de prefabs, stencil portals, KilaMaterial parallax/distortion, cores e 24 parâmetros dirigidos, projeção sRGB/DOF/foco/lente; UI de popups, undo/tema/traduções, desempenho/memória e correções de física/trails. Autor informa preservação do comportamento de efeitos existentes. Selecionado JAR principal all, não sources ou artefato adicional. Changelog atualiza LDLib2 para 2.2.49 (índice #370 2.2.48, aguarda sincronização própria) e KilaGraph 21.1.0.18; novo conteúdo embarcado e relação top-level não verificados. QA pendente de efeitos e integração.

## Histórico documental preservado

> O conteúdo a seguir é o registro anterior à atualização de 07/12/2026, incluindo suas auditorias intermediárias. Valores antigos de versão/JAR, status e dependências não substituem o estado vigente acima. Nenhuma verificação de runtime é inferida.

## Registro anterior — Photon

## Propriedades do registro

- **Mod:** Photon
- **Arquivo JAR:** photon-neoforge-1.21.1-2.2.6.a-all.jar
- **Versão 1.21.1:** 2.2.6.a
- **Categoria:** Biblioteca, Visual
- **Decisão:** Manter
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/photon
- **Função:** Framework/editor avançado de VFX e partículas, com sistemas de partículas/trails e criação visual de efeitos para mods consumidores.
- **Dependências:** NeoForge 1.21.1 e ecossistema LDLib. KilaGraph 21.1.0.14 está embutido no JAR como JarJar e permanece sob o host Photon.
- **Compatibilidade/Riscos:** Framework VFX Client & Server. Riscos: consumer/API drift, glTF asset loading, dedicated-server classloading, transform space em Sable/SubLevels, overdraw e interação com PartiCull/shaders. KilaGraph embedded não é top-level.
- **Sobreposição:** Não é particle pack decorativo comum; fornece infraestrutura/editor para VFX consumidos por outros mods. Sobreposição principal é custo/rendering com outros VFX, não gameplay.
- **Observações:** Runtime 2.2.6.a, file ID 8824095, Release 06/09/2026. Delta exato: bump da versão de LDLib e fix do glTF loader. Referências antigas a 2.2.4/2.2.5 são históricas.
- **Procedência:** modlist(1).txt física reconferida em 25/09/2026 + CurseForge oficial Photon 2.2.6.a + documentação oficial do framework/editor VFX + hierarquia JarJar física.
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — Photon físico permanece 2.2.6.a; CurseForge publicou 2.2.7 para NeoForge 1.21.1 em 21/09/2026. O changelog completo foi revisado: animated glTF, dynamic mesh injection, soft particles, mesh facing, playback rate/editor transport e três correções de GPU instancing/model transform.
- **Histórico da decisão:** 2026-09-06 — decisão Manter confirmada; pesquisa fechada. Detectada atualização direta para Photon 2.2.6.a Release. Não alterar `Arquivo JAR`/versão no Notion até a pasta de mods e uma nova modlist confirmarem a atualização.
- **Data da última decisão:** 2026-09-06

> **Autoridade física atual — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #442: JAR `photon-neoforge-1.21.1-2.2.6.a-all.jar`, mod id `photon`, runtime `2.2.6.a`, SHA-1 `5b725c08494375b4ae8917fca3f357a85a0fa6d2`.

<callout icon="🔎" color="purple_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `photon-neoforge-1.21.1-2.2.6.a-all.jar`, mod id `photon`, versão `2.2.6.a`, NeoForge 1.21.1. Photon é um framework/editor de VFX para partículas e trails consumidos por mods e datapacks; a decisão anterior **Manter** é preservada. O JAR embute KilaGraph 21.1.0.14 como JarJar interno, não como entrada top-level.
</callout>
## 1. Identidade e papel
- **Mod:** Photon.
- **JAR físico:** `photon-neoforge-1.21.1-2.2.6.a-all.jar`.
- **Mod id:** `photon`.
- **Runtime:** `2.2.6.a`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Ambiente publicado:** Client & Server.
- **Papel:** framework/editor de efeitos visuais inspirado em ferramentas de VFX, oferecendo sistemas de partículas, trails e construção visual de efeitos.
- **Decisão:** Manter — decisão curatorial anterior preservada.
## 2. Authority: framework VFX
Photon fornece infraestrutura para definir, editar e reproduzir efeitos. Ele não é authority do gameplay que dispara esses efeitos.
Se um spell, máquina ou entidade usa Photon:
- o consumer decide quando o evento acontece;
- o servidor/consumer decide dano, cooldown, state e regras;
- Photon materializa a representação VFX conforme o efeito definido.
Logo ausência de partícula não deve ser usada como prova de ausência do evento lógico.
## 3. Particle system
O projeto publica um sistema de partículas configurável para autores criarem VFX modded. Superfícies relevantes incluem emissão, transformação, cor/tamanho ao longo do tempo e composição de múltiplos componentes visuais.
A ficha não inventa nomes de nodes, campos ou registries além dos documentados; efeitos concretos pertencem aos consumers/resources que os fornecem.
## 4. Trail system
Photon também fornece trails para efeitos contínuos ou ligados a movimento. Trails são particularmente sensíveis a:
- teleports;
- dimension changes;
- entity despawn;
- velocity muito alta;
- SubLevels/contraptions móveis;
- cleanup após o consumer encerrar o efeito.
Um trail órfão é problema visual/lifecycle, não persistência do gameplay correspondente.
## 5. Editor e autoria
A proposta do Photon inclui criação/edição visual de VFX. Isso torna arquivos de efeito parte do pipeline de conteúdo do pack.
Para projetos próprios, versionar os assets junto do consumer que os usa e evitar editar IDs compartilhados sem ownership claro. Alterações visuais precisam ser testadas em resource reload e cold boot.
## 6. Release 2.2.6.a
A build exata instalada é uma **Release** NeoForge 1.21.1 publicada em 06/09/2026.
O changelog específico de `2.2.6.a` registra:
- atualização da versão de LDLib;
- correção do **glTF loader**.
A release 2.2.6 imediatamente anterior também registrou correções de object space em nodes de Transform/View Direction; isso é lineage, não delta exclusivo do sufixo `.a`.
## 7. glTF loader
O fix do glTF loader é um regression gate para efeitos que carregam modelos/assets glTF. Testar:
- asset válido;
- asset ausente/malformado;
- reload;
- dimension/reconnect;
- múltiplas instâncias simultâneas.
Falha de asset deve degradar de forma controlada e não quebrar o state funcional do consumer.
## 8. LDLib e KilaGraph
Photon usa o ecossistema LDLib e o artefato físico inclui `kilagraph-neoforge-1.21.1-21.1.0.14.jar` sob `META-INF/jarjar`.
KilaGraph é **embedded** do host Photon nesta instalação:
- não recebe ordinal próprio;
- não recebe página top-level separada;
- não deve ser removido/manualmente atualizado isoladamente sem evidência de que o host suporta isso.
## 9. Client/server e networking
Photon é publicado para Client & Server porque consumers podem sincronizar a reprodução de efeitos ou referenciar assets em eventos de gameplay. O servidor, porém, não deve depender do frame/render local para validar state.
Testar dedicated server para classloading: renderer/editor/client classes não podem vazar para paths server-only.
## 10. Composição com o stack visual
O pack possui Particle Effects, Particle Rain, Particular, PartiCull, shaders/Iris e vários mods de spells/combate.
Riscos concretos:
- overdraw/densidade de partículas;
- PartiCull ocultando feedback;
- shader mudando blending/depth;
- dois consumers emitindo VFX equivalentes para o mesmo evento;
- efeitos em Sable/SubLevels usando transform errado.
## 11. Performance
Photon é infraestrutura capaz de produzir efeitos leves ou caros dependendo do conteúdo. Avaliar custo por efeito, não rotular o framework inteiro como pesado.
Benchmark representativo deve medir:
- spawn burst intenso;
- trails longos;
- muitos emitters simultâneos;
- glTF em cena;
- shader on/off;
- cleanup após encerrar o efeito.
## 12. Riscos
1. **Consumer/API drift:** efeito ou mod compilado para outra versão de Photon/LDLib.
2. **glTF loader:** regressão central corrigida em 2.2.6.a.
3. **Embedded dependency:** KilaGraph interno confundido com mod top-level.
4. **Dedicated-server classloading:** renderer/editor chamado no servidor.
5. **VFX overload:** consumer pode criar densidade excessiva.
6. **Culling/shaders:** feedback visual pode desaparecer ou renderizar incorretamente.
7. **Transform space:** efeitos ligados a entidades/contraptions podem usar espaço incorreto.
8. **Asset lifecycle:** reload/update pode deixar referências stale.
## 13. Matriz de testes
- [ ] Dedicated server e cliente iniciam com Photon 2.2.6.a.
- [ ] Um efeito simples de partículas inicia/encerra sem particle órfã.
- [ ] Trail ligado a entidade acompanha movement e limpa no despawn.
- [ ] glTF válido carrega; asset inválido falha de forma controlada.
- [ ] Resource reload reconstrói assets sem duplicação/stale state.
- [ ] Dimension change/reconnect limpam efeitos temporários.
- [ ] Efeito em entidade dentro de Sable/SubLevel mantém transform coerente.
- [ ] PartiCull/shader stack não torna telegraph crítico ilegível.
- [ ] Stress com múltiplos emitters mantém desempenho aceitável.
- [ ] Embedded KilaGraph resolve sem aparecer como mod top-level duplicado.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 14. Evidências e limites
- Modlist física: JAR, mod id/runtime, `photon.mixins.json` e KilaGraph 21.1.0.14 embutido.
- CurseForge oficial: project 871522, file ID 8824095, Release NeoForge 1.21.1 de 06/09/2026.
- Changelog 2.2.6.a: bump de LDLib e fix do glTF loader.
- Documentação oficial: framework/editor VFX com particle/trail systems para consumers.
- **Limite:** consumers específicos, graphs/nodes concretos e assets VFX do pack não foram atribuídos sem dependency graph/resource audit individual.

## 15. Atualização upstream 2.2.7 — não instalada
O runtime físico continua **2.2.6.a**. A release **2.2.7** para NeoForge 1.21.1 foi publicada em 21/09/2026; não há release intermediária entre 2.2.6.a e 2.2.7 na linha aplicável.

Changelog publicado completo:
- adiciona **modelos glTF animados**, com import de GLB rigged, seletor de animação, fase de animação por partícula e frame blend opcional;
- adiciona **dynamic mesh injection**, permitindo que outros mods forneçam geometria que muda enquanto é desenhada;
- adiciona **soft particles opcionais** aos materiais de texture e sprite;
- adiciona modos de **mesh facing** ao Model render mode, alinhados ao conceito `RenderAlignment` do Unity;
- adiciona atalhos de teclado no editor para gizmo, scene-view toggles e timeline transport;
- adiciona **playback rate** ao `FXRuntime`, escalando objetos e o relógio da timeline em conjunto;
- melhora o timeline transport com botões por ícone, step e jump-to-end;
- corrige GPU instancing abortando o processo em contexto **OpenGL 3.2**;
- corrige material ausente fazendo modelos serem desenhados sem transform sob GPU instancing;
- corrige model particles ignorando a rotação do parent e usando ordem Euler XYZ em vez de ZXY.

Impacto para este pack: animated glTF, dynamic meshes, soft particles e mesh-facing ampliam diretamente a superfície de rendering do framework; playback rate/timeline alteram a semântica temporal dos efeitos. As correções de instancing e transform são especialmente relevantes em hardware/contextos gráficos diferentes e para efeitos anexados a entidades/contraptions.

Gate de regressão numa promoção: import/preview de GLB rigged; animation clips/fases/frame blend; soft particles com shaders; mesh-facing; playback rate; resource reload; GPU instancing em contexto compatível/mais antigo; parent rotation; meshes dinâmicas; coexistência com KilaGraph, LDLib, PartiCull, Iris/shaders e Sable/SubLevels quando aplicável.

Fonte upstream: CurseForge Photon file ID 8941291, changelog v2.2.7.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** Photon
- **Último candidato 1.21.1 / NeoForge localizado:** **2.2.8 (NeoForge 1.21.1)**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Regressão de efeitos/VFX, resource reload, client/server separation e consumers antes de promoção.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/photon

## Revisão cumulativa auditada — 22/10/2026 — lote 01–10
**Autoridade física:** Photon 2.2.6.a; **latest release NeoForge 1.21.1:** 2.2.8 (08/10, arquivo photon-neoforge-1.21.1-2.2.8-all.jar, ID 9096743). A linha intermediária é **2.2.7 → 2.2.8**.

| Versão | Changelog upstream relevante |
|---|---|
| 2.2.7 | Modelos GLB/glTF rigged e animações, phases, soft particles, mesh-facing, alterações em instancing, transform/parent rotation, playback rate e timeline, com efeito nos projetos FX e em caches. O dossier já descreve com detalhes essa release. |
| 2.2.8 | **Dynamic clustered point/spot lights** com voxel soft shadows; volumetric lights e fog volumes; light emission em partículas, nó Dynamic Light para shaders; **KilaMaterial com 27 presets**, exportação como shader graph, render state opcional; custom space para força/velocidade/rotação/gravidade ara trail; cópia/colagem/duplicação de FX. Correções do stutter de ara trail, speed/loop ignorados por animação por partícula, filhos de FX deletado reaparecendo, atalhos após menu de contexto e literais float em GLSL ES que quebravam shaders. |

**Gates:** resource reload, criação/serialização de materials e shader graphs, upload de GLB animado, renderer de GPU/instancing, comparativos on/off de lights e fog, integração com shaders e LDLib/KilaGraph, efeitos em entidades/contraptions/SubLevels quando aplicável, contexto GLSL ES, stutter FPS e classes client-only em dedicated server. **Nenhum binário novo/benchmark foi executado**, e as configurações padrão de luz não foram inferidas.

Fontes upstream: https://www.curseforge.com/minecraft/mc-mods/photon/files/8941291 (2.2.7); https://www.curseforge.com/minecraft/mc-mods/photon/files/9096743 (2.2.8).

## Auditoria incremental Photon 2.2.9–2.2.11 — 17/11/2026 (somente upstream)

JAR físico #442: photon-neoforge-1.21.1-2.2.6.a-all.jar. A revisão de 22/10 já documentou 2.2.7 (animação glTF, particles) e 2.2.8 (luzes dinâmicas, shader graphs, fog, trail). Novos deltas separados das publicações NeoForge 1.21.1:

- 2.2.9 — 24/10/2026: FX instances/prefabs aninhadas com overrides, collisions swept de partículas com entidades/fluids/triggers, FXHelper.preload de efeitos/texturas/shaders, conversão de arquivos .fx para projetos editáveis, manutenção de FXPack; fixes de reload e screen distortion com shader packs; LDLib2 bump 2.2.43. Fonte: https://www.curseforge.com/minecraft/mc-mods/photon/files/9305764
- 2.2.10 — 01/11/2026: API ParticleEmitter a partir de ParticleConfig; fixes de scene color/depth em editor destacado, reload de glTF, billboard rotation world/custom, window de FXPack e paste em curvas. Fonte: https://www.curseforge.com/minecraft/mc-mods/photon/files/9394280
- 2.2.11 — 07/11/2026: timeline sections nomeadas com start/loop/end e FXRuntime.sections()/comando /photon fx section; release sections para destroy(false), Drain exit mode, Loop/PingPong lifetime; fixes de timeline que revive efeitos em parada, particle lifetime 0, luzes terminando cedo, playback rate stuttering e remove entity interrompido. Fonte: https://www.curseforge.com/minecraft/mc-mods/photon/files/9489406

Gates físicos: QA de colisões, preloads, shader packs, glTF asset reload, FXPack, sections/start/loop/stop, rendering em Sable/sublevels, LDLib2/KilaGraph e dedicated server. Nenhum JAR foi substituído; conteúdo novo não está ativo no runtime 2.2.6.a. Histórico 2.2.7→2.2.11 documentado integralmente.

## Auditoria incremental — Photon 2.2.11.a (22/11/2026; upstream)

**Instalado:** #442 `photon-neoforge-1.21.1-2.2.6.a-all.jar`, `2.2.6.a`. As versões **2.2.7, 2.2.8, 2.2.9, 2.2.10 e 2.2.11** já foram auditadas no dossier.

A nova [release **2.2.11.a** NeoForge Minecraft 1.21.1, file ID 9684468](https://www.curseforge.com/minecraft/mc-mods/photon/files/9684468), de **18/11/2026**, disponibiliza `photon-neoforge-1.21.1-2.2.11.a-all.jar`. O changelog oficial registra exclusivamente **correção de crash ao redimensionar a janela durante o carregamento inicial dos mods**. Não extrapolar efeitos para gameplay, shaders ou desempenho.

**QA recomendado:** inicialização/redimensionamento, depois testes anteriores de FX prefabs/sections, shader packs, glTF, FXPack, LDLib2, GPU/render e dedicated server sem classes client-only. Não ocorreu instalação nem QA. Mantidas versão física e pasta oficial.

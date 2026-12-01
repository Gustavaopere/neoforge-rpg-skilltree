# AzureLib — 3.2.10

## Propriedades vigentes — 01/12/2026

- **Mod:** AzureLib
- **Arquivo JAR instalado (declarado):** `azurelib-neo-1.21.1-3.2.10.jar`
- **Versão instalada declarada:** `3.2.10` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #061 (preservada).
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** `3.2.9` → `3.2.10`.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção do JAR local.
- **Estado da pesquisa:** publicações e deltas documentados, com limites descritos abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** consultar seção vigente abaixo; divergências não bloqueiam sincronização documental. Mínimos exatos não inferidos.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/azurelib/files/9880523
- **Procedência:** declaração do usuário, publicação oficial e evidências qualificadas abaixo; sem novo SHA ou metadata binária.

## Auditoria incremental e contrato vigente

3.2.10 (29/11/2026): adiciona colisores de hitboxes de bones sólidos e plataformas unidirecionais, transporte/rotação de riders e proteção de borda ao agachar. `AzHitbox.Builder#platform()`/`#solid()`, `AzHitboxCollider.NONE/SOLID/PLATFORM`; default NONE preserva comportamento anterior. `AzHitboxHolder#canCollideWithHitbox` seleciona entidades e `#shouldRotateHitboxRiders` controla rotação; colisão por AABB mundial, não por volume inclinado exato. Flag opt-in `azurelib:clip_uvs` recorta quads que extrapolam a textura no bake; `ModelProperties.clipUvs`, `GeoQuad#clipToTexture` e overload `AzBakedModelFactory#buildQuads`. `AzEmissiveMapLayer` oferece emissão de intensidade variável por mapa grayscale, com animação/interpolação, seleção dinâmica de textura e múltiplas camadas independentes; custom RGBA glow direto e glowmask legado preservado. Corrige timing de frames repetidos/durações variáveis, índices/durações inválidos, uploads forçados e attachments stale após reload; cache usa par base/mapa. Construtores antigos preservados segundo autor, não prova ABI completa. Relevância para modelos de criaturas, plataformas animadas, combate e efeitos visuais; não inferir colisão server-authoritative de um consumidor sem teste. QA: riders, sneak, colisão inclinada, dedicated, Epic Fight/Better Combat, render layers, shaders e F3+T. Nenhum novo requisito mínimo de metadata confirmado; manter NeoForge/Java e consumers auditados anteriormente.

## Histórico documental preservado

> O material abaixo corresponde a snapshots/auditorias anteriores. Afirmações de instalação, status, mecânicas, dependências e gates antigos são históricas; prevalecem as propriedades e alterações vigentes acima. Não equivale a QA da nova versão.

# AzureLib — v3.2.9

## Estado documental vigente — 27/11/2026

- **Arquivo JAR instalado declarado:** `azurelib-neo-1.21.1-3.2.9.jar`
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** 3.2.9
- **Estado no pack:** instalação declarada pelo usuário em 27/11/2026; arquivo local e metadata não reinspecionados.
- **Estado da pesquisa:** identidade e distribuição confirmadas; changelogs oficiais e cadeia histórica reconciliados; runtime/QA não homologados.
- **Atualização/Status:** 3.1.11 → 3.2.9. Release — publicação 26/11/2026; instalação declarada em 27/11, sem leitura do JAR local.
- **Dependências:** Biblioteca estrutural para consumidores AzureLib; source 1.21.1 declara NeoForge [21,), Java 21. Revalidar consumidores, não intercambiar com GeckoLib.
- **Compatibilidade/Riscos:** requisitos e limites abaixo; instalação declarada não implica compatibilidade global ou teste aprovado.
- **Procedência:** declaração do usuário + publicação oficial: https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?page=1&pageSize=20&showAlphaFiles=hide&version=1.21.1 .

### Delta de atualização

A auditoria de 17/11 já cobre 3.1.12–3.2.8, inclusive alphas, individualmente. Para 3.2.9, a branch 1.21.1 confirma versão e changelog: AzSpringBone.Builder#maxDeflection(degrees) limita desvio angular; smooth shading para poly_mesh com azurelib:mesh_parts e smooth_angle (default 60), normais calculadas no bake. Corrige inversão/torção de spring bones, avaliação offscreen indevida com saltos do gameTime (janela de captura 250 ms), e simulação duplicada em GUI/HUD; previews reutilizam pose sem avançar controllers, spring/LOD ou capturar hitboxes. Novo MeshPart, PolyMesh#withParts, preservação do construtor anterior e AzRenderContext#isGuiRender(). Relevante para previews de entidades, render e hitboxes animadas, sem concluir compatibilidade de consumidores ou ABI. Fontes: https://github.com/AzureDoom/AzureLib/blob/1.21.1/changelog.md e https://github.com/AzureDoom/AzureLib/blob/1.21.1/gradle.properties . A nota 3.2.9 de 1.20.1 não representa este artefato.

## Histórico documental preservado — anterior à declaração de 27/11/2026

Os campos, snapshots, gates e referências de instalação abaixo representam o estado nas datas da auditoria anterior, não a versão vigente. As conclusões que condicionavam a sincronização documental a nova inspeção física foram supersedidas pela declaração do usuário; os testes técnicos e riscos permanecem válidos como pendências, não como veto documental.

> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#61**: `azurelib-neo-1.21.1-3.1.11.jar`, mod id `azurelib`, runtime `3.1.11`, SHA-1 `9a168688466b3f924c09a20a2d99febe4588ffa5`.

> **Reauditoria física — 19/09/2026.** JAR top-level reconfirmado na modlist física atual: `azurelib-neo-1.21.1-3.1.11.jar`, versão `3.1.11`. Paridade Notion → GitHub revalidada; URL da própria página Notion removida.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na exportação:** Instalado — Dossiê completo
- **Autoridade física usada:** `modlist(1).txt` de 22/09/2026 — autoridade física atual
- **Data da exportação:** 2026-09-09

## Propriedades do banco

- **Mod:** AzureLib
- **Arquivo JAR:** azurelib-neo-1.21.1-3.1.11.jar
- **Versão 1.21.1:** 3.1.11
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** Biblioteca, Visual
- **Função:** Engine/biblioteca de modelos Bedrock e animações por keyframes para entidades, blocos e itens, com controllers, easing e eventos de som/partícula/custom.
- **Dependências:** Biblioteca estrutural; necessidade determinada pelos consumidores instalados que usam AzureLib.
- **Sobreposição:** Biblioteca técnica, não conteúdo jogável.
- **Compatibilidade/Riscos:** Não é intercambiável automaticamente com GeckoLib. Riscos em classloading client/server, keyframe gameplay sem authority, eventos duplicados, controllers concorrentes e caches após resource reload.
- **Observações:** AzureLib 3.1.11 NeoForge 1.21.1. Release fix: `q.x` queries e crash ao sobrescrever Bedrock easings. Engine derivada do ecossistema GeckoLib 4.x; não é intercambiável automaticamente com GeckoLib.
- **Procedência:** modlist.txt física atual de 11/09/2026 + CurseForge/Modrinth oficial AzureLib 3.1.11 + source/documentação oficial já auditados no dossiê. Reconciliação final: JAR/runtime permanecem exatamente `azurelib-neo-1.21.1-3.1.11.jar` / `3.1.11`; sem divergência física.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/azurelib
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 11/09/2026 — reconciliação final física #61: `azurelib-neo-1.21.1-3.1.11.jar` / `3.1.11` conferidos contra a modlist atual; engine/model/controller/keyframe lifecycle e fixes específicos 3.1.11 preservados.
- **Histórico da decisão:** Sem decisão formal. Em 08/09/2026, a auditoria confirmou AzureLib 3.1.11 como biblioteca de modelos/animações e preservou seus contratos de side, controllers, keyframes e lifecycle. Em 09/09/2026, a release física foi revalidada e os dois fixes específicos de 3.1.11 foram incorporados sem converter presença em decisão curatorial.
- **Data da última decisão:** não definida

# Dossiê operacional — padrão Alex's Mobs

> ✅ Versão física confirmada: `azurelib-neo-1.21.1-3.1.11.jar`, mod id `azurelib`, runtime `3.1.11`, NeoForge 1.21.1. AzureLib é uma biblioteca de animação/modelos derivada do ecossistema GeckoLib 4.x.

## 1. Papel e autoridade
AzureLib fornece engine e APIs para **modelos Bedrock e animações complexas** de entidades, blocos e itens. Ela é infraestrutura visual/animacional para consumidores; não define por si só dano, IA, inventário ou progressão.

O mod consumidor continua authority da lógica de gameplay. AzureLib controla avaliação de animação, keyframes e apresentação dos modelos que usam sua engine.

## 2. Superfícies funcionais oficiais
O projeto documenta suporte a:
- animações 3D por keyframes;
- múltiplas animações concorrentes;
- mais de 30 funções de easing;
- keyframes de som;
- keyframes de partículas;
- keyframes/eventos customizados;
- modelos Bedrock aplicados a entities, blocks e items.

Essas superfícies devem ser tratadas como engine de apresentação/event dispatch, não como um segundo sistema de combate.

### Delta específico da release 3.1.11
A release instalada 3.1.11 registra dois fixes explícitos: correção de consultas `q.x` que não funcionavam corretamente e correção de crash ao sobrescrever Bedrock easings com outros Bedrock easings. Esses fixes pertencem ao runtime físico atual e entram no escopo de regressão de animação/modelos.

## 3. Controllers e causalidade
Animações podem coexistir e ser disparadas por estado do consumidor. O contrato seguro é:
- gameplay decide o estado;
- o estado seleciona/avança animação;
- keyframe visual não deve criar dano/loot diretamente sem validação server-side do consumidor;
- eventos animacionais que tenham efeito de gameplay precisam preservar owner/entity e exactly-once semantics.

## 4. Modelos e recursos
AzureLib usa assets/modelos/animações fornecidos pelo consumidor. Resource reload deve reconstruir caches/model data sem reter referências stale. Model missing ou animação ausente deve falhar de forma diagnosticável, não alterar state de servidor.

## 5. Client/server
- render, pose interpolation e efeitos puramente visuais são cliente;
- IA, atributos, dano, inventário e transições autoritativas pertencem ao servidor/mod consumidor;
- packets de animação, quando usados pelo consumidor, devem refletir estado aprovado pelo servidor em vez de transformar o cliente em authority.

## 6. Concorrência de animações
Como a engine suporta animações simultâneas, consumidores precisam definir prioridades/transições de forma determinística. Riscos típicos: dois controllers disputarem o mesmo bone, animação de ataque reiniciar continuamente, ou evento de keyframe disparar mais de uma vez após reconnect/reload.

## 7. Relação com outras bibliotecas
AzureLib não é automaticamente intercambiável com GeckoLib ou outras engines mesmo tendo herança conceitual semelhante. Model classes, controller lifecycle e assets do consumidor devem usar a API para a qual foram escritos.

## 8. Lifecycle
Validar:
- entity spawn/despawn;
- chunk unload/reload;
- dimension change;
- item equip/unequip;
- block entity load/unload;
- resource reload;
- server reconnect;
- troca de animation state durante latência.

Controllers/caches associados a objetos destruídos devem ser liberados.

## 9. Riscos
1. Classloading de renderer/model no dedicated server.
2. Keyframe gameplay executado apenas no cliente.
3. Evento duplicado ao reiniciar animação.
4. Cache stale depois de F3+T/resource pack change.
5. Conflito de bones/controllers em animações concorrentes.
6. Consumidor compilado contra API incompatível.

## 10. Matriz de testes
1. Dedicated server boot com consumidores AzureLib.
2. Resource reload com entities/blocks/items já carregados.
3. Spawn/despawn e chunk unload sem controller órfão.
4. Ataque animado: dano exactly-once pelo provider de gameplay.
5. Som/partícula/event keyframes em multiplayer sem duplicação.
6. Dois controllers concorrentes com transição estável.

## 11. Evidência
- modlist física atual: AzureLib 3.1.11;
- CurseForge oficial da build NeoForge 1.21.1;
- source/documentação oficial do projeto AzureLib e descrição de suas capacidades de animação/keyframes.

> 🎞️ A ficha é exaustiva para o papel de uma engine: modelo, animação, keyframes, concorrência, side e lifecycle. Nenhum comportamento de gameplay foi atribuído à biblioteca sem evidência.

## 12. Histórico upstream 3.1.12 → 3.1.18 — 10/10/2026

**Última versão fisicamente verificada:** `azurelib-neo-1.21.1-3.1.11.jar`, runtime 3.1.11. O índice CurseForge para **NeoForge 1.21.1** mostra releases **3.1.12 → 3.1.13 → 3.1.14 → 3.1.15 → 3.1.16 → 3.1.17 → 3.1.18**. A **3.1.18**, publicada em 08/10/2026 (file ID **9095629**), é a última NeoForge desta linha identificada. **3.1.19 (09/10)** aparece para **Fabric 1.21.1**, mas não foi localizada como JAR NeoForge 1.21.1 no índice consultado; não a promover por analogia.

### Deltas intermediários de source/release
- **3.1.12 (25/09, NeoForge file 8969045):** registro de `AzArmorRendererRegistry`, `AzItemRendererRegistry` e `AzIdentityRegistry` fica **thread-safe**. Corrige falhas intermitentes de render, incluindo itens/armaduras roxos/missing textures, e trigger animations não disparando em setups paralelos. Para compatibilidade com builds antigas, o upstream recomenda `event.enqueueWork(...)` em eventos FML de setup.
- **3.1.13 (27/09):** introduz **`AzSequence`** com stages `play`, `loop`, `hold` e `then`, e **eventos temporizados** via `AzSequencePlayer`. APIs de sequência alteram orquestração de animação e keys de som/partícula; loops e holds precisam ter precedência bem definida.
- **3.1.14 (01/10):** adiciona **`AzWeightedPoolBehavior`**, selecionando animação seguinte por pesos após completar a anterior; relevante para idles/walk variety, com necessidade de testar determinismo/persistência de state client-side.
- **3.1.15 (05/10):** suporte à **reprodução reversa** de animações (por stage/controller), incluindo Molang `query.anim_time`, keyframe events e transições que misturam até o frame final apropriado. Mudança de ordem de eventos exige evitar som/partícula duplicados.
- **3.1.16 (06/10):** otimiza avaliação de **keyframes** com cache da posição por bone/controller, inclusive playback reverso/`PING_PONG`; ao saltar/looping faz busca binária nos timestamps carregados. Reduz trabalho em mobs animados de alta densidade.
- **3.1.17 (07/10, NeoForge file 9090376):** expõe `math.min_angle(value)` e hooks de **`AzProfiler`**; corrige resolução de `math.copy_sign`, `math.sign`, `math.inverse_lerp` e 30 `math.ease_*` no Molang. O registro padronizado passa a exigir nomes com prefixo `math.`, podendo **quebrar scripts/expressions sem prefixo**. Otimizações em glowmask, faces zero-area, rotations e loops/bones; `AzModelRenderer#renderCube` deixa de modificar o pose stack automaticamente, e subclasses que alteram o stack precisam push/pop explícitos.
- **3.1.18 (08/10, NeoForge file 9095629):** menos alocação render-thread por bone (pose/matrix reutilizadas), resolução única de animation bones por controller, LOD mais barato sem bones ocultos e texturas animadas sem reflection/exception per-render. Corrige transições que paravam todos os bones ao encontrar um bone sem snapshot/queue, passando a pular apenas o bone inválido. Os ganhos de GC descritos no changelog são do upstream e **não são benchmark deste pack**.

### Compatibilidade crítica
AzureLib é uma **engine de animação** consumida por outros mods; migração 3.1.11→3.1.18 não deve ser julgada só por versão maior. Conferir consumers de armaduras/items customizados, render pipelines, shaders, EMF/ETF, animação de entidades com GeckoLib coexistente e record destructuring no código de addons que estendem AzureLib. Testar cliente+dedi server, centenas de entidades com os mesmos controllers, setup paralelo, resource reload, reverse animation `PING_PONG`, Molang `math.` e sound/particle exactly-once, restart de mundo. Não afirmar que um teste de CodeQL ou CI documental executou essas regressões.

**Fontes oficiais:** https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?version=1.21.1 ; https://www.curseforge.com/minecraft/mc-mods/azurelib/files/8969045 ; https://www.curseforge.com/minecraft/mc-mods/azurelib/files/9090376 ; https://www.curseforge.com/minecraft/mc-mods/azurelib/files/9095629

**Decisão:** deixar 3.1.11 como estado instalado e 3.1.18 como candidato upstream; dependências/consumers e testes físicos pendentes.

## Atualização upstream e gate de manutenção — 11/10/2026

**Estado upstream:** o catálogo CurseForge para **NeoForge 1.21.1** passou a incluir `azurelib-neo-1.21.1-3.1.19.jar` em **09/10/2026**. Corrige a limitação da seção 12, que havia visto 3.1.19 só em Fabric antes da publicação/identificação NeoForge. **Última física:** `azurelib-neo-1.21.1-3.1.11.jar` (3.1.11); versão **3.1.19** é apenas **candidata disponível**, não instalada. Esta checagem confirma a existência do artefato, sem atribuir changelog não verificado a 3.1.19. **Gate:** compat de consumers, renderers/controller APIs, Molang `math.`, animation reverse/sequence, reload, resource packs e shaders, servidor dedicado e carga alta de mobs. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?version=1.21.1

> **Autoridade e limites:** revisão documental baseada no último inventário físico histórico, sem novo dump de JARs/SHA e sem testes in-game nesta execução. Não alterar versão instalada, filename ou modlist sem evidência física atual.

## Reauditoria de publicação e compatibilidade — 13/10/2026

**Projeto:** AzureLib. **Última publicação oficial NeoForge 1.21.1 identificada:** `3.1.19 Release; 3.1.20-alpha.1 pré-release`; artefato de referência: `azurelib-neo-1.21.1-3.1.20-alpha.1.jar (pré-release)`. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?page=1&version=1.21.1.

Em 12/10 apareceu **3.1.20-alpha.1** para NeoForge Minecraft 1.21.1, superior numericamente à 3.1.19 estável, mas **alpha não deve ser eleita automaticamente como recomendação**. Atualizar somente de forma coordenada com consumers que usam AzureLib, mantendo GeckoLib independente. A família 3.1.x já evoluiu APIs de keyframe/sequence, Molang e render/controller; esta alpha exige changelog exato e teste de source/ABI antes de imputar feature nova. Gate client+server, threaded setup, poses/bones, reverse playback, sound/particle keyframes exactly-once, F3+T e stress de entidades.

**Autoridade física:** estado histórico do JAR documentado neste dossiê e `modlist(1).txt` permanece intacto; novo dump do pack, hashes, metadata e testes runtime não foram fornecidos. **Decisão:** candidato upstream (ou revalidação sem release nova), não uma atualização instalada. **Filename:** preservar prefixo ✅ e versão física histórica no nome até evidência da instalação.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** AzureLib
- **Último candidato 1.21.1 / NeoForge localizado:** **3.1.22 (Release estável); 3.1.23-alpha.2 (Alpha)**
- **Estado:** **3.1.22 CANDIDATO PENDENTE; 3.1.23-alpha.2 BLOQUEADO**
- **Gate de promoção:** Priorizar a release estável. Testar animation/model APIs, armor/entities, networking e todos os consumers; não promover alpha.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/azurelib

## Lote 21–30 — catálogo de versões e lacunas (22/10/2026)

**Versão física:** AzureLib `3.1.11` NeoForge Minecraft 1.21.1; **última publicação com número não-alpha:** `azurelib-neo-1.21.1-3.1.22.jar` (16/10). Também existe `azurelib-neo-1.21.1-3.1.23-alpha.2.jar` (16/10). **Cuidado de metadados:** o CurseForge marcou ambos como **Type R / Release**, mas o próprio filename da última publicação contém `alpha.2`; o nome do artefato deve prevalecer na avaliação de estabilidade, não assumir que um arquivo alpha é estável por causa do canal mostrado.

**Sequência pública posterior ao instalado:**
- 3.1.12, 3.1.13, 3.1.14, 3.1.15, 3.1.16, 3.1.17 e 3.1.18: dossiê anterior seção 12 contém notas históricas de changes/source; não repetidas como novidades da 3.1.22.
- 3.1.19 (09/10): arquivo NeoForge publicado, delta individual **não atribuído sem changelog pinado**.
- 3.1.20-alpha.1 (12/10): **pré-release** NeoForge, deve permanecer segregada da trilha estável; não tratar suas funcionalidades como entrada de produção sem confirmar absorção posterior.
- 3.1.21 (14/10), 3.1.22 (16/10): publicações NeoForge comprovadas, mas mapeamento exato das mudanças de cada build **não confirmado por source/tag/changelog**.
- 3.1.23-alpha.2 (16/10): artefato posterior com sufixo **alpha**, não candidato estável. Números de AzureLib para Minecraft 26.x ou Forge 1.20.1 são branches diferentes e excluídos.

**Riscos ao migrar:** resource reload com caches de geo models/animations em background, `animation includes` inválidos, controller threading, Molang, sound/particle keyframes, bone LOD e entity state leak, armor/models de mobs, ABI de consumidores do pack e verificação client/dedicated. A descrição pública de AzureLib 3.1.20 aborda fixes de cache e model bake, **mas não é prova de que a mesma mudança pertença exclusivamente à alpha 3.1.20**.

**Decisão fail-closed:** falta detalhar release-by-release pelo changelog oficial **3.1.19, 3.1.20-alpha.1, 3.1.21, 3.1.22 e 3.1.23-alpha.2**; por isso a auditoria da cadeia permanece **BLOQUEADA para remoção do Bloco de Notas**, apesar da atualização do catálogo. Não alterar versão física, JAR ou filename.

Fontes: https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?page=1&pageSize=20&showAlphaFiles=hide&version=1.21.1 ; https://modrinth.com/mod/azurelib/version/qahsHKgR .


## Auditoria documental individual completa — 3.1.11 → 3.2.8 (17/11/2026)

**Identidade e limites físicos:** projeto correto [AzureLib](https://www.curseforge.com/minecraft/mc-mods/azurelib) (CurseForge ID **817423**, autor AzureDoomC, categoria temática oficial **API and Library**); Minecraft **1.21.1**, loader **NeoForge**. A autoridade física atual do projeto registra o JAR top-level **`azurelib-neo-1.21.1-3.1.11.jar`**, versão **3.1.11**, posição **#061** da modlist instalada. A **3.2.8**, de **09/11/2026**, é última release NeoForge 1.21.1 localizada e **não está instalada**; **3.2.9** listada para outros alvos (por exemplo 1.20.1) e 4.x para Minecraft 26.x não foram confundidas com esta linha.

**Método de reconciliação:** [índice CurseForge filtrado NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/azurelib/files/all?version=1.21.1) e [metadados CurseForge por projeto/loader](https://api.curse.tools/v1/cf/mods/817423/files?gameVersion=1.21.1&modLoaderType=6&pageSize=100) consultados. A enumeração com 84 arquivos retornados pela API de consulta (espelho de dados CurseForge) expõe a sequência sem saltos **3.1.12–3.1.19, 3.1.20-alpha.1, 3.1.21, 3.1.22, 3.1.23-alpha.2, 3.2.0–3.2.8** após 3.1.11. A série **3.1.12–3.1.18** já foi analisada individualmente na seção 12 deste dossiê (keyframes, cache, Molang math, transforms, LOD e render). Os **14 arquivos posteriores à 3.1.18** tiveram sua metadata e changelog específico consultados individualmente nesta auditoria, inclusive quando as fichas HTML do CurseForge estavam inacessíveis. Os links abaixo apontam ao **changelog de cada file ID exato** no espelho da API CurseForge, não a notas Fabric/Forge extrapoladas.

### Releases intermediárias — fontes específicas NeoForge 1.21.1

| Versão / publicação | File ID, changelog do JAR exato | Delta autoral auditado e relevância |
|---|---|---|
| **3.1.19 — 09/10** | [9107208](https://api.curse.tools/v1/cf/mods/817423/files/9107208/changelog) | **Animation LOD passa a funcionar**: animações distantes atualizadas a cada N ticks; cache de modelos/animações construído fora da thread de render e trocado atomicamente no fim do reload, sem assets obsoletos de packs removidos; modelo com erro não impede outros; LOD agora **opt-in** e renderers custom precisam consultar `shouldAnimateThisFrame()` |
| **3.1.20-alpha.1 — 12/10** | [9150848](https://api.curse.tools/v1/cf/mods/817423/files/9150848/changelog) | Pré-release adiciona **animadores separados em primeira/terceira pessoa** por item (`useSeparateFirstPersonAnimator` e comandos por view). `AzItemStackDispatchCommandPacket` muda formato da rede, exigindo **mesma versão AzureLib no cliente/servidor**. **Não** declarar alpha como baseline estável |
| **3.1.21 — 14/10** | [9169065](https://api.curse.tools/v1/cf/mods/817423/files/9169065/changelog) | Corrige **glow full-bright** (`LightTexture.FULL_BRIGHT`) e **glowmask de block entities sob shader Iris**; impacto de render/shader, sem novo gameplay |
| **3.1.22 — 16/10** | [9202756](https://api.curse.tools/v1/cf/mods/817423/files/9202756/changelog) | Novos hooks `AzAnimator#onFirstAnimate`, `getOrCreateContext` e **fila de comandos antes da inicialização do animator** para entidades, block entities e itens; corrige **T-pose de um frame**, transições com duração zero e **animações de spawn/packets perdidos**. Comandos enfileirados de item expiram após 10 s |
| **3.1.23-alpha.2 — 16/10** | [9213708](https://api.curse.tools/v1/cf/mods/817423/files/9213708/changelog) | Alpha otimiza **bone cache** e não renderiza subárvores com scale zero. Necessário validar em mods consumidores e confirmar efeito nas releases subsequentes; não tratar sufixo alpha como release estável mesmo com Type R no CurseForge |
| **3.2.0 — 23/10** | [9303606](https://api.curse.tools/v1/cf/mods/817423/files/9303606/changelog) | **Novo sistema de hitboxes por bones animados**: `AzHitboxHolder`/`AzHitboxSet`, papéis COMBAT/INTERACT/ANCHOR, damage por parte, projectiles, alcance, debug F3+B. **Poses sincronizadas pelo cliente são limitadas por bounds, mas não estritamente confiáveis**; `clientOnly()` recomendado quando exploração seria risco. Também sleeves em itens first-person com armor/trims/glint e integração opcional com Walkers/ReMorphed |
| **3.2.1 — 25/10** | [9318201](https://api.curse.tools/v1/cf/mods/817423/files/9318201/changelog) | Fix de atribuição de variáveis Molang `v.` e `t.`: parser confundia expressão do lado direito com alvo; bugfix relevante a animações que dependem de variáveis |
| **3.2.2 — 27/10** | [9340527](https://api.curse.tools/v1/cf/mods/817423/files/9340527/changelog) | Sequences com propriedades por estágio (velocidade, easing, offset, freeze, repeat), **events ancorados a estágios** e timing; parser Molang aceita `loop`, blocos, assignments, condições/curto-circuito e variáveis por animatable. Corrige freeze, repetições (antes havia uma execução extra), direção de transição e races; mudanças de semântica podem exigir atualizar scripts/ajustes dos addons |
| **3.2.3 — 29/10** | [9366255](https://api.curse.tools/v1/cf/mods/817423/files/9366255/changelog) | Grande avanço de **procedural posing**, IK two-bone/CCD, look-at, springs, constraints, sockets, attachments, blendspaces 1D/2D, layers com animação própria, translucency sorting opcional, hitboxes condicionais e Molang strings/arrays/targets. Corrige hitboxes invalidando na render layer, model deep-copy e queries obsoletas. **Mudança incompatível:** `query.ground_speed` passa de blocos/tick a **blocos/segundo** (scripts calibrados antes precisam dividir por 20); overlays animados próprios devem migrar de `reRenderWithBakedModel` para `reRenderWithAnimatedBakedModel` |
| **3.2.4 — 30/10** | [9369404](https://api.curse.tools/v1/cf/mods/817423/files/9369404/changelog) | Novo **colisor esférico/cápsula para spring bones**, incluindo raio e limite de chão; cadeias secundárias passam a flexionar por joint em vez de oscilar rigidamente. Ajustes anteriores de rig/stiffness podem requerer retuning |
| **3.2.5 — 04/11** | [9429611](https://api.curse.tools/v1/cf/mods/817423/files/9429611/changelog) | Novo target IK que acompanha bone animado (`AzIkTargets.bone`), **Better Combat com animação de arma/hitboxes AzureLib**, e renderização de armor GeckoLib em `AzArmorLayer`. Integrações só relevantes quando consumidores respectivos usam a API |
| **3.2.6 — 05/11** | [9447694](https://api.curse.tools/v1/cf/mods/817423/files/9447694/changelog) | Correções relevantes de **identidade/caching de animação por ItemStack** (animações que reiniciavam após GC, pilhas clonadas compartilhando UUID, resync desnecessário, malformed tag) e Better Combat: ataque agora usa hitbox animada para busca/colisão/range/ângulo, com fallback vanilla se não houver hitbox combat. **Limite upstream:** `ItemStack.split` ainda pode duplicar ID em itens animados empilháveis; cache passa a expirar após 5 minutos inativo |
| **3.2.7 — 06/11** | [9468384](https://api.curse.tools/v1/cf/mods/817423/files/9468384/changelog) | Suporte **Blockbench polygon meshes** e **skinned meshes com deformação suave** (até quatro pesos por vértice), Bedrock poly_mesh corrigido, hitboxes geométricas incluem mesh rígido. **Requer AzureLib Animator 2.4.0** para esse workflow de autor |
| **3.2.8 — 09/11** | [9533128](https://api.curse.tools/v1/cf/mods/817423/files/9533128/changelog) | Nova **Simple API `AzSimple`**, controllers/dispatch simplificados, idle/walk/death, custom states, prioridades, layers e masks; pesos `pose_weights` de IK/look-at/spring/limits animáveis em keyframes com fade/reset automático. O recurso de autoria indicado requer **AzureLib Animator 2.4.0** |

**Significado técnico do salto 3.1.11 → 3.2.8:** a linha passa a expor APIs e comportamento de render/animator/hitbox substantially mais amplos. Há modificações documentadas do **formato de pacotes de animação** (3.1.20 alpha), semântica de **Molang** (3.2.2 e 3.2.3) e **identidade dos ItemStacks** (3.2.6), além de IK/hitboxes, que exigem revisão de addons consumidores e de quaisquer integrações RPG/combate. **Não** assumir ABI retrocompatível sem analisar consumidores do pack.

### Gates para promover o JAR candidato no modpack

- [ ] Resolver dependências e compatibilidade por mod consumidor de AzureLib 3.x; a presença de **GeckoLib** não significa substituir sua engine por AzureLib
- [ ] Verificar interações com **Epic Fight**, **Better Combat**, armor renderers, shaders, EMF/ETF, resource packs e trocas de first-person/third-person
- [ ] Testar hitboxes animados e validade server-side contra mods de combate; cuidado com posições de bones informadas pelo cliente, com fallback vanilla e alcance
- [ ] Exercitar `query.ground_speed`, parser Molang novo, repeat/freeze/sequence events, animation commands antes de render e `AzSimple`
- [ ] Testar clone/split/crafting/container de itens animados, resync client/server e reload F3+T; stress de entidades/bones sob LOD e spring colliders
- [ ] Backup, verificação de metadata/SHA do JAR candidato, cliente/servidor dedicado e regressões reais antes de marcar a versão nova como instalada

**Conclusão documental (não homologação física):** foram auditadas as **21 releases** específicas NeoForge Minecraft 1.21.1 após a 3.1.11: **3.1.12–3.1.19 (8), 3.1.20-alpha.1 (1), 3.1.21–3.1.22 (2), 3.1.23-alpha.2 (1) e 3.2.0–3.2.8 (9)**. Todas as releases aparecem na sequência oficial do catálogo; cada changelog da release exata foi revisado, sendo que 3.1.12–3.1.18 já tinham análise individual anterior no dossier. **Auditoria documental do intervalo encerrada.** A certificação já existente no filename `✅-azurelib v3.2.9.md` permanece vinculada à **versão efetivamente instalada 3.1.11**; *nenhum* JAR, configuração, diretório ou filename foi alterado. O upgrade para 3.2.8 **não** está executado/testado.

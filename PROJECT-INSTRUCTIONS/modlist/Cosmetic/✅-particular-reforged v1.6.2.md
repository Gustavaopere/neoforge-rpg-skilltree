# Particular ✨ Reforged — 1.6.2

## Estado documental vigente — 07/12/2026

- **Posição física histórica:** 436
- **JAR instalado (declaração do usuário):** `particular-1.21.1-NeoForge-1.6.2.jar`
- **Versão publicada e declarada instalada:** `1.6.2` (Release); Minecraft 1.21.1 / NeoForge.
- **Catálogo oficial:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/particular-reforged/files/all?page=1&version=1.21.1).
- **Categorias oficiais:** Cosmetic.
- **Proveniência:** atualização declarada pelo usuário em 07/12/2026; fontes de identificação e limites detalhados abaixo. Sem leitura de metadata/hash local nem teste de execução. Dependências documentais antigas não impedem registro.

## Auditoria incremental: 1.5.7 → 1.6.2

Catálogo confirma 1.6.0 e 1.6.1 (13/11) e 1.6.2 (03/12). Histórico detalhado abaixo preservado: 1.6.0 introduz novos efeitos (incluindo cascatas, arco-íris e screen shake), 1.6.1 ajusta aviso de atualização para mundos preexistentes e toggle updateNotice. [Changelog da versão exata 1.6.2 NeoForge 1.21.1](https://modrinth.com/mod/particular-reforged/version/cmqHOCrO): respiração fria considera temperatura local de Cold Sweat, Tough As Nails ou TerraFirmaCraft quando presentes; advancedSettings.emberSettings.emberBlocks aceita IDs/tags de blocos, com brasas condicionadas a estado lit quando aplicável; corrige arco-íris com shader packs, usando camada de céu texturizada e adição de luz, e compatibilidade com céu/sol e precipitação de TFC. Integrações opcionais não demonstram instalação dos mods citados. Client-side, revisar shaders, Sable, Particle Rain, PartiCull, configurações e performance; não presumir resultados de QA.

## Histórico documental preservado

> O conteúdo a seguir é o registro anterior à atualização de 07/12/2026, incluindo suas auditorias intermediárias. Valores antigos de versão/JAR, status e dependências não substituem o estado vigente acima. Nenhuma verificação de runtime é inferida.

## Registro anterior — Particular Reforged

## Propriedades do registro

- **Mod:** Particular Reforged
- **Arquivo JAR:** particular-1.21.1-NeoForge-1.5.7.jar
- **Versão 1.21.1:** 1.5.7
- **Categoria:** Visual
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/particular-reforged/files/8662697
- **Função:** Camada client-side de ambience/particles ambientais, com splashes, wakes e outros efeitos contextuais; 1.5.7 inclui integração/fix específico para Sable ships/boats.
- **Dependências:** Cliente NeoForge 1.21.1. Sable é integração opcional relevante e está presente no pack; nenhuma hard dependency externa adicional foi confirmada para esta build.
- **Compatibilidade/Riscos:** Riscos: Sable splash/wake regression, particle density com Particle Rain/Effects, PartiCull, shaders/blending e cave-dust exclude list. Mixin TFC empacotado não prova TFC instalado.
- **Sobreposição:** Complementa Particle Rain e Particle Effects em outro domínio visual; não substitui física Sable, clima lógico ou MobEffects.
- **Observações:** Runtime 1.5.7, file ID 8662697, Release 16/08/2026. Sable ships deixam foam wake ao navegar e splashes só devem ocorrer ao cair/entrar na água; toggle `enabledEffects.sableSplashes` disponível.
- **Procedência:** modlist(1).txt física reconferida em 25/09/2026 + CurseForge/Modrinth oficiais da release 1.5.7 e mixin metadata física.
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 25/09/2026 — Particular Reforged 1.5.7/JAR físico reconfirmado; integração Sable e visual authority preservadas.
- **Histórico da decisão:** 
- **Data da última decisão:** 2026-09-10

> **Autoridade física atual — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #436: JAR `particular-1.21.1-NeoForge-1.5.7.jar`, mod id `particular`, runtime `1.5.7`, SHA-1 `d6d33e8233481ad8fc6f8c351f52783ed431a800`.

<callout icon="🔎" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `particular-1.21.1-NeoForge-1.5.7.jar`, mod id `particular`, versão `1.5.7`, NeoForge 1.21.1. Particular Reforged é uma camada visual de ambience/particles. A release instalada possui correção **específica para Sable ships/boats**: cruising deixa foam wake e splashes deixam de disparar continuamente, ocorrendo quando a ship realmente cai na água.
</callout>
## 1. Identidade e papel
- **Mod:** Particular Reforged.
- **JAR físico:** `particular-1.21.1-NeoForge-1.5.7.jar`.
- **Mod id:** `particular`.
- **Runtime:** `1.5.7`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Ambiente funcional publicado:** Client-side.
- **Licença:** LGPLv3.
- **Papel:** enriquecer ambience com efeitos visuais contextuais, especialmente partículas ambientais e interações com água/mundo.
- **Decisão:** Sem decisão.
## 2. Boundary: visual, não gameplay
Particular controla efeitos de apresentação. Ele não deve receber ownership de:
- física de água;
- movimento real de ships/boats;
- damage/fall state;
- clima lógico;
- estado de entidades.
Uma splash ou foam wake é consequência visual de um evento; não deve ser usada como fonte de verdade do evento.
## 3. Escopo visual publicado
O projeto descreve muitos efeitos artesanais de ambience. Exemplos documentados incluem 3D water splashes, cascades/waterfalls, ripples/spray e outros feedbacks ambientais.
O efeito concreto depende de contexto e config. Esta ficha não inventa uma contagem total de particles nem assume todos os efeitos habilitados no config local.
## 4. Water splashes
A documentação do projeto descreve splashes 3D que podem acompanhar cor da água e variar visualmente com entidade/queda.
Isso cria uma superfície de composição com:
- mobs grandes/pequenos;
- movimento rápido;
- Sable ships;
- shaders/transparência;
- fluid mods.
O evento funcional continua pertencendo à entidade/physics provider.
## 5. Delta exato 1.5.7 — Sable ships/boats
A release 1.5.7 corrige o comportamento em Sable:
- ships e boats não devem mais **spam splashes** apenas por navegar;
- splash ocorre quando a ship efetivamente cai/entra na água;
- cruising deixa uma **foam wake** em vez do spam anterior;
- a config adiciona `enabledEffects.sableSplashes` para desligar splashes/wakes de Sable.
Como o pack possui Sable 2.0.5 e Create Aeronautics, esse delta é diretamente relevante ao runtime atual.
## 6. Cave dust exclude biomes
A 1.5.7 também corrige a lista de **exclude biomes** do cave dust para efetivamente funcionar.
Testar:
- biome explicitamente excluído;
- biome permitido;
- fronteiras de bioma;
- worldgen modded BWG/Terralith.
Config de exclusão é apresentação; não altera a classificação do bioma em si.
## 7. Mixin surfaces físicas
A modlist física registra mixins:
- `particular.mixins.json`;
- `particular.neoforge.mixins.json`;
- `particular.sable.mixins.json`;
- `particular.tfc.mixins.json`.
A presença de um mixin config TFC no JAR **não significa TFC instalado**. É código de compatibilidade empacotado; a authority de presença continua sendo a modlist top-level, onde TFC não está presente atualmente.
## 8. Sable integration ownership
Particular 1.5.7 conhece Sable para rendering de splash/wake, mas não controla:
- ship physics;
- SubLevel coordinates;
- propulsion;
- collision;
- buoyancy.
Se uma ship se move errado, investigar Sable/Aeronautics antes de atribuir problema ao visual. Se move certo mas splash/wake é incorreto, Particular é superfície relevante.
## 9. Relação com Particle Rain e Particle Effects
- **Particle Rain:** weather/atmosphere particles.
- **Particle Effects:** MobEffect particles.
- **Particular:** ambient/world interaction effects.
- **PartiCull:** redução dinâmica de particles por performance.
As quatro camadas podem coexistir. O risco é densidade, blending e culling, não equivalência funcional.
## 10. Iris/shaders
Shaders podem mudar water color, transparency, depth e blending. Como Particular desenha efeitos em água/ambiente, testar:
- splash color;
- foam wake visibility;
- cave dust;
- cascades/ripples;
- shader on/off.
Visual discrepante não altera o estado funcional do mundo.
## 11. Client lifecycle
Eventos importantes:
- resource reload;
- dimension change;
- Sable ship assembly/disassembly;
- entrar/sair de água;
- shader toggle/reload;
- config toggle `sableSplashes`;
- relog.
Particles temporárias devem desaparecer e não ficar órfãs após transição.
## 12. Riscos
1. **Sable splash spam regression:** fix central da 1.5.7.
2. **Foam wake alignment:** efeito pode ficar deslocado em SubLevel/movement edge cases.
3. **Particle density:** soma com Particle Rain/Effects.
4. **PartiCull:** culling pode reduzir ambience em FPS baixo.
5. **Shaders:** blending/water tint podem alterar legibilidade.
6. **Cave dust config:** exclude list precisa funcionar em biomas modded.
7. **Compat code confusion:** mixin TFC empacotado não prova mod instalado.
8. **Performance:** water-heavy scenes/ships podem gerar muitos efeitos.
## 13. Matriz de testes
- [ ] Cliente NeoForge 1.21.1 inicia com Particular 1.5.7.
- [ ] Splash vanilla em queda na água aparece uma vez e com posição correta.
- [ ] Sable ship cruising não spamma splashes e produz foam wake coerente.
- [ ] Sable ship caindo na água produz splash apenas no evento apropriado.
- [ ] `enabledEffects.sableSplashes=false` desliga splash/wake da integração sem quebrar ship.
- [ ] Cave dust não aparece em biome excluído e aparece em biome permitido.
- [ ] BWG/Terralith biome borders não deixam cave dust stale.
- [ ] Shader on/off preserva splash/wake legível.
- [ ] PartiCull sob stress reduz particles sem deixar effects presos após recovery.
- [ ] Resource reload/dimension change/ship disassembly limpam particles temporárias.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 14. Evidências e limites
- Modlist física: JAR, mod id/runtime e quatro mixin configs, inclusive Sable/TFC compat empacotada.
- CurseForge oficial: project 1219053, file ID 8662697, Release NeoForge 1.21.1 de 16/08/2026.
- Modrinth oficial: ambiente client-side e changelog 1.5.7.
- Changelog 1.5.7: fix Sable ship/boat splash spam, foam wake, `enabledEffects.sableSplashes` e cave-dust exclude list.
- **Limite:** config local e lista completa de efeitos habilitados não foram lidas; presença de mixin compat não foi confundida com presença top-level do mod alvo.

## Versões 1.6.0 e 1.6.1 — NeoForge 1.21.1 (17/11/2026, não instaladas)

**Runtime físico do pack:** `particular-1.21.1-NeoForge-1.5.7.jar` (#436), versão 1.5.7, projeto oficial [Particular ✨ Reforged, CurseForge ID 1219053](https://www.curseforge.com/minecraft/mc-mods/particular-reforged). O catálogo [filtrado para NeoForge Minecraft 1.21.1](https://www.curseforge.com/minecraft/mc-mods/particular-reforged/files/all?page=1&pageSize=20&version=1.21.1) mostra **exatamente duas releases posteriores publicadas: 1.6.0 e 1.6.1**, ambas de **13/11/2026**, antes da última versão compatível **1.6.1**. A lista não mostra 1.5.8 ou 1.5.9 como publicações para a plataforma.

### 1.6.0 — novos sistemas de ambientação

**Novos efeitos, todos client-side/cosméticos e configuráveis:**
- Cascades/foam overhaul: espuma em cascatas com múltiplos puffs menores, variando escala/brilho e surgindo na base da queda; **mist** translúcida e escala/intensidade segundo altura da queda.
- **Leaf Snow:** folhas cobertas por neve ou recebendo neve soltam partículas em flocos, com toggles `enabledEffects.leafSnow` e `advancedSettings.leafSnowSettings.spawnChance`.
- **Cold Breath:** sopro de vapor de jogadores/mobs em biomas frios; exclui undead, underwater e invisíveis. `enabledEffects.coldBreath`, `advancedSettings.coldBreathSettings`.
- **Footstep Dust:** poeira colorida pelo bloco ao correr/aterrar em areia, cascalho, terra, grama e semelhantes, substituindo partículas vanilla nessas condições; seleção de blocos/tags em `advancedSettings.footstepDustSettings`.
- **Pollen/Spores:** pólen diurno perto de flores, esporos em musgos/cogumelos e cavernas exuberantes; `enabledEffects.pollen`, `enabledEffects.spores` e ajustes `advancedSettings.pollenAndSporeSettings`.
- **Embers:** brasas em campfires e fornos acesos; brasas azuis em soul campfires. `enabledEffects.embers` e `advancedSettings.emberSettings`.
- **Tumbleweeds:** arbustos secos rolando em biomas áridos; `enabledEffects.tumbleweeds` e `advancedSettings.tumbleweedSettings`.
- **Rainbows:** arco-íris após chuva, oposto ao sol, às vezes com arco secundário, com chance/duração/opacidade configuráveis via `enabledEffects.rainbows` e `advancedSettings.rainbowSettings`.
- **Screen Shake:** tremor de câmera por Warden, Ravager, Ender Dragon e explosões próximas, dependente da distância, desligável por `enabledEffects.screenShake` e personalizável por `shakeIntensity`/`shakeSounds`.

**Compatibilidade:** configuração `advancedSettings.cascadeSettings` (`heightScaling`, `minIntensity`, `maxIntensity`, `maxFallHeight`, `foamDensity`, `puffSize`, `mistDensity`) e `enabledEffects.cascadeMist`. Nova API `ParticularApi.addCascadeFilter((level,pos) -> ...)` permite a outros mods **bloquear cascatas em posições específicas**, criada para **Streams Reflowing**. Cache das cascatas agora respeita os filtros quando atualizado; mobs e outros jogadores caindo na água geram novamente splashes 3D conforme altura. Um aviso única vez por mundo informa novos efeitos na primeira visita após atualizar.

### 1.6.1 — aviso de atualização

A nota oficial da 1.6.1 corrige o **update notice**: a mensagem uma vez no chat passa a aparecer somente em **mundos preexistentes**, não mundos recém-criados. Acrescenta `enabledEffects.updateNotice` para desligar a mensagem. Não há nova família de partículas documentada exclusivamente nesta micro-release.

**Limite/QA:** o changelog foi publicado pelo mesmo autor no CurseForge da família de plataformas, com headings **1.6.0** e **1.6.1**; a listagem física NeoForge 1.21.1 confirma ambos os JARs, mas ainda é necessário testar o próprio binário com shaders, Sable (splashes/wake), Streams Reflowing, Particle Rain/PartiCull, wind/water physics, chunk unload, camera shake e carga de partículas. Esta auditoria não demonstra presença de todas as integrações citadas no perfil físico. Configs antigas não foram lidas; não presumir quais toggles estão habilitados.

**Fontes oficiais:** [CurseForge, changelog cumulativo 1.6.0 e 1.6.1](https://www.curseforge.com/minecraft/mc-mods/particular-reforged/files/9595401), [arquivo NeoForge 1.21.1 1.6.1 e histórico](https://www.curseforge.com/minecraft/mc-mods/particular-reforged/files/all?page=1&pageSize=20&version=1.21.1). **Conclusão documental:** 1.5.7→1.6.0→1.6.1 auditadas; versão instalada 1.5.7 e nome certificado preservados, sem mudanças no JAR nem testes de instalação.

# FTB XMod Compat — 21.1.15

## Propriedades vigentes — 08/12/2026

- **Mod:** FTB XMod Compat
- **Arquivo JAR instalado (declarado):** `ftb-xmod-compat-neoforge-21.1.15.jar`
- **Versão instalada declarada:** `21.1.15` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #293.
- **Categoria CurseForge / pasta:** API and Library (estrutura preexistente preservada).
- **Atualização/Status:** 21.1.11 → 21.1.15.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** Cadeia .12–.15 documentada em changelog oficial upstream; basename .15 corroborado por histórico secundário de CF; ficha NeoForge individual inacessível.
- **Dependências / Compatibilidade/Riscos:** FTB Library #289 2101.1.41 satisfaz o mínimo explícito >=2101.1.38 da .14; pendência documental anterior encerrada. Mínimo novo de FTB Quests para .15 não extraído; #290 2101.1.40 registrado. SG Economy API >=1.1.0 se integração utilizada; presença não confirmada. KubeJS removido do índice vigente, integração histórica não ativa por mera existência no código. Validar JEI, tarefas de fluidos, rewards, currency, cliente/servidor.
- **Fonte:** [Publicação oficial](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/10118842).
- **Procedência:** declaração do usuário e fontes indicadas; sem hash/metadata local novo.

## Auditoria incremental e contrato vigente

21.1.12 (18/09, [CF 8909889](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/8909889)): API tipada JEI para busca de recipes, bookmarks pela API estável, fundo e clicks de recipes de quests, tarefas de fluidos como ingredientes fluidos. Preservação de quantidade/componentes ao abrir fluid recipes anunciada para Fabric apenas. 21.1.13 (20/10, [CF 9267870](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/9267870)): SG Economy API >=1.1.0, incompatível com releases anteriores. 21.1.14 (27/10, [CF 9344504](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/9344504)): adaptação obrigatória à FTB Library >=2101.1.38 após quebra da API de moeda. 21.1.15 (07/12): [changelog oficial upstream 1.21.1](https://github.com/FTBTeam/FTB-XMod-Compat/blob/1.21.1/main/CHANGELOG.md) confirma adaptação às adições de RecipeModHelper em FTB Quests e implementação de métodos JEI de display de receitas de fluidos. Publicação NeoForge CF 10118842 corroborada por [espelho do registro](https://bbsmc.net/mod/ftb-xmod-compat/version/10118842) e [histórico de arquivos](https://files.xmdhs.com/curseforge/history?id=889915&ver=1.21.1); não confundir com Fabric 10118843. Ficha CF NeoForge não abriu integralmente.

## Histórico documental preservado

> O material abaixo é histórico; prevalecem os campos vigentes acima. Selo preexistente não constitui certificação integral de lacunas novas. Nenhum QA da nova versão realizado.

## Registro anterior — FTB XMod Compat

## Propriedades do registro

- **Mod:** FTB XMod Compat
- **Arquivo JAR:** `ftb-xmod-compat-neoforge-21.1.11.jar`
- **Versão 1.21.1:** `21.1.11`
- **Categoria:** Compat, QoL
- **Decisão:** Dependência
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat
- **Função:** Módulo oficial de compatibilidade cruzada do ecossistema FTB. Detecta mods FTB e não-FTB presentes e habilita integrações condicionais; sozinho não adiciona gameplay útil. Na linha 1.21.1 documentada, integra FTB Quests com KubeJS, Game Stages e JEI/REI.
- **Dependências:** Todas as integrações são soft dependencies segundo o projeto oficial. O mod inicia mesmo sem os alvos, mas só produz efeito quando os mods correspondentes estão presentes. No pack físico atual estão presentes FTB Quests 2101.1.36, KubeJS 2101.7.2-build.377 e JEI 19.56.0.440.
- **Compatibilidade/Riscos:** Risco principal é detecção condicional/API drift entre FTB Quests, KubeJS, JEI/REI e outros alvos. A release 21.1.11 corrige crash de startup quando TooManyRecipeViewers se apresenta como JEI, demonstrando sensibilidade à identificação de recipe viewers. Validar ausência de double-registration, eventos duplicados, stage ownership ambíguo e client/server classloading. O pack usa JEI 19.56.0.440; upstream 21.1.12 corrige problemas específicos com JEI mais novo, então 21.1.11 deve ser smoke-tested com atenção antes de qualquer patch local.
- **Sobreposição:** Não substitui FTB Quests, KubeJS, Game Stages, JEI ou REI. Sua sobreposição é apenas de integração; bridges duplicadas ou mods externos que façam a mesma conexão podem causar eventos/handlers duplicados.
- **Observações:** JAR físico: ftb-xmod-compat-neoforge-21.1.11.jar; mod id: ftbxmodcompat; versão instalada 21.1.11. Upstream publicou 21.1.12 para NeoForge 1.21.1 em 18/09/2026; ela melhora integração com JEI e corrige crash/bookmarks/background/click handling/fluid tasks, mas não está instalada.
- **Procedência:** modlist.txt física atual de 21/09/2026 — 587 entradas top-level incluindo o modloader — confirma `ftb-xmod-compat-neoforge-21.1.11.jar`, mod id `ftbxmodcompat`, runtime `21.1.11` e SHA-1 `06061863f24e1c0d9b2bb2646e96e07cbf0029f5`. A versão física não mudou nesta rodada; as evidências técnicas já registradas permanecem preservadas.
- **Atualização/Status:** REAUDITADO EM 21/09/2026 — lote físico #293: FTB XMod Compat 21.1.11 reconfirmado; stack atual reconciliado para FTB Quests 2101.1.36, KubeJS 2101.7.2-build.377 e JEI 19.56.0.440. Upstream 21.1.12 (18/09/2026) registrado como atualização disponível, não instalada.
- **Data da última decisão:** 2026-09-06

> **Autoridade física atual — 24/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #293: JAR `ftb-xmod-compat-neoforge-21.1.11.jar`, mod id `ftbxmodcompat`, runtime `21.1.11`, SHA-1 `06061863f24e1c0d9b2bb2646e96e07cbf0029f5`.

<callout icon="🔎" color="blue_bg">
	**ESCOPO CANÔNICO.** O runtime físico é `ftb-xmod-compat-neoforge-21.1.11.jar`, mod id `ftbxmodcompat`, em NeoForge 1.21.1. FTB XMod Compat é uma bridge oficial: detecta combinações de mods e ativa integrações; não é provider de quests, stages, recipes ou progressão por si só.
</callout>

## 1. Identidade, versão e papel

- **Mod:** FTB XMod Compat.
- **JAR físico:** `ftb-xmod-compat-neoforge-21.1.11.jar`.
- **Versão instalada:** `21.1.11`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Mod id físico/catalogado:** `ftbxmodcompat`.
- **Distribuição oficial:** release NeoForge 1.21.1 publicada em 15/08/2026.
- **Papel:** centralizar integrações entre mods FTB e mods externos sem obrigar cada projeto FTB a duplicar bridges.

## 2. Authority e ownership

FTB XMod Compat não deve adquirir authority sobre sistemas dos mods que conecta.
- **FTB Quests** continua authority de quest graph, tasks, rewards e quest state.
- **KubeJS** continua authority de scripts e eventos KubeJS.
- **Game Stages**, quando usado, continua provider de stages.
- **JEI/REI** continuam providers de recipe/item display.

A bridge apenas adapta chamadas, eventos e apresentação entre esses providers. Implementações próprias do modpack não devem criar uma terceira cópia de quest state ou stage state só para “acompanhar” a integração.

## 3. Dependências e ativação condicional

A documentação oficial afirma que **todas as dependências de integração são soft dependencies**. Isso significa:
- o mod pode carregar mesmo sem outros mods presentes;
- sem pares compatíveis ele simplesmente não faz trabalho útil;
- cada integração deve ser tratada como condicional à presença dos providers envolvidos.

No snapshot físico atual estão presentes, entre outros alvos relevantes:
- `ftb-quests-neoforge-2101.1.36.jar`;
- `kubejs-neoforge-2101.7.2-build.377.jar`;
- `jei-1.21.1-neoforge-19.56.0.440.jar`.

Não foi localizado Game Stages como top-level nesta checagem física específica, portanto o caminho KubeJS é o relevante para stages no pack atual.

## 4. Integração FTB Quests ↔ KubeJS

Quando KubeJS está presente, a documentação oficial registra duas superfícies:
- FTB Quests dispara eventos KubeJS quando determinados eventos de quests ocorrem;
- FTB Quests usa KubeJS como implementação de game stages.

Consequência de ownership: scripts podem reagir ao estado de quests, mas não devem duplicar a resolução interna de tasks/rewards. Stage mutation precisa convergir para um único estado observável pelos consumidores.

## 5. Integração FTB Quests ↔ Game Stages

Se Game Stages estiver presente **e KubeJS não estiver**, FTB Quests pode usar Game Stages como implementação de stages e reagir a eventos de stage add/remove/edit rechecando stage tasks existentes.
No pack físico auditado, KubeJS está presente. Portanto esta rota é documentada como capacidade do mod, não como rota ativa confirmada desta instância.

## 6. Integração FTB Quests ↔ JEI/REI

Quando JEI ou REI está presente, FTB Quests pode usar o recipe viewer para:
- exibir recipes relacionadas a item tasks com item rewards;
- mostrar itens que podem sair de loot crates configuradas;
- mostrar recipes de itens diretamente no painel da quest.

No pack atual JEI está presente. Essa integração é de apresentação/navegação; não transfere recipe authority para FTB Quests nem para XMod Compat.

## 7. Fallback de stages

A documentação oficial registra um fallback quando **nem KubeJS nem Game Stages** estão carregados: FTB Quests usa uma implementação interna baseada em tags string associadas ao jogador. O próprio projeto a descreve como funcional, porém muito limitada.
Como KubeJS está presente fisicamente, não assumir que esse fallback esteja ativo no runtime atual.

## 8. Release 21.1.11 e regressão relevante

A 21.1.11 é a release física atual da linha NeoForge 1.21.1. O changelog registra correção de **startup crash quando TooManyRecipeViewers está presente e se apresenta como JEI**.
Esse fix é evidência concreta de que recipe-viewer detection é uma superfície sensível. Mesmo sem TMRV top-level localizado no snapshot atual, o caso deve permanecer como regression gate para futuras mudanças do stack de recipe viewers.

## 9. Client/server e lifecycle

O projeto é publicado para **Client & Server**.
Pontos de lifecycle que precisam permanecer seguros:
- mod discovery durante startup sem hard-fail por ausência de integrações opcionais;
- registro condicional de handlers apenas uma vez;
- login/relogin sem duplicar listeners de stage/quest;
- reload de scripts KubeJS sem produzir handlers duplicados;
- alteração de stage disparando rechecagem de tasks somente pelo caminho correto;
- recipe-viewer discovery sem classloading de classes ausentes ou masquerading incompatível.

## 10. Multiplayer

O estado de quests e stages é por jogador/team conforme os providers correspondentes. A bridge não deve criar um segundo estado paralelo.
Regression gates:
- dois jogadores em estados de quest diferentes não podem compartilhar stage por erro de cache;
- eventos KubeJS devem preservar o jogador/team causal correto;
- reconexão não deve reaplicar rewards ou reemitir side effects não idempotentes por duplicação de listener.

## 11. Integrações concretas no pack

- **FTB Quests 2101.1.36:** consumer direto das integrações documentadas.
- **KubeJS 2101.7.2-build.377:** provider de scripts e, no caminho documentado, implementação de stages usada por FTB Quests.
- **JEI 19.56.0.440:** recipe viewer presente fisicamente e usado pela superfície de display quando detectado.

Outros mods FTB podem receber integrações em versões/source além do conjunto descrito publicamente nesta página; sem pin exato do source 21.1.11, esta ficha não inventa módulos adicionais.

## 12. Riscos técnicos

- double-registration de listeners/eventos;
- stage state duplicado entre KubeJS, Game Stages e fallback interno;
- recipe-viewer masquerading/class detection causando crash;
- classloading client/server de integração opcional ausente;
- handler stale após script reload;
- reward/task side effect duplicado após reconnect ou evento repetido;
- version drift entre FTB Quests, KubeJS e XMod Compat.
- **JEI atual vs XMod instalado:** o pack usa JEI 19.56.0.440, enquanto XMod Compat 21.1.11 antecede a 21.1.12, que corrige crash com versões novas de JEI, bookmarks, background/click handling de quest recipes e representação de fluid tasks.

## 13. Matriz de testes

- [ ] Dedicated server boot com o stack físico atual.
- [ ] Client join/rejoin sem duplicar listeners.
- [ ] Quest task disparando evento KubeJS exatamente uma vez.
- [ ] Add/remove de stage refletindo corretamente em stage tasks.
- [ ] JEI 19.56.0.440 abrindo recipes a partir do painel de quest sem crash no XMod Compat 21.1.11 instalado.
- [ ] Bookmarks, background/click handling e fluid tasks no JEI sem regressão; se houver falha, comparar com o delta oficial 21.1.12 antes de criar patch próprio.
- [ ] Reload de scripts sem double handlers.
- [ ] Dois jogadores/teams com progressão distinta sem vazamento de state.
- [ ] Ausência de reward duplication após reconnect.
- [ ] Regression test com recipe viewer alternativo/masquerading antes de qualquer troca do stack.

Nenhum desses testes foi marcado como executado nesta catalogação.

## 14. Upstream 21.1.12 — disponível, não instalado

A release **FTB XMod Compat 21.1.12** para NeoForge 1.21.1 foi publicada em 18/09/2026. O delta oficial melhora lookups de recipes via typed recipe manager do JEI e corrige: crash com versões mais novas do JEI usando API estável de bookmarks; background/click handling ausente em JEI quest recipes; exibição de fluid tasks como fluid ingredients; e preservação de amount/components ao abrir fluid recipes no JEI no Fabric. O pack físico permanece em **21.1.11**, portanto esses fixes são referência de atualização disponível/regression comparison, não comportamento instalado.

## 15. Evidências e limites

**Confirmado por modlist física:** JAR, mod id, versão 21.1.11 e presença de FTB Quests, KubeJS e JEI.
**Confirmado pela documentação/CurseForge oficial:** finalidade de bridge, soft dependencies, integrações FTB Quests↔KubeJS, Game Stages e JEI/REI, fallback de stages, ambiente Client & Server e release instalada NeoForge 21.1.11. A release mais recente para 1.21.1 é 21.1.12 (18/09/2026), não instalada.
**Confirmado pelo changelog 21.1.11:** fix de crash quando TooManyRecipeViewers se apresenta como JEI.
**Limite:** source/commit exato do binário 21.1.11 não foi pinado nesta auditoria; portanto não são inventadas classes, métodos, eventos internos ou integrações adicionais não sustentadas pela documentação pública.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** FTB XMod Compat
- **Último candidato 1.21.1 / NeoForge localizado:** **21.1.12**
- **Estado:** **CANDIDATO PENDENTE**
- **Gate de promoção:** Revalidar FTB Library/Teams/Chunks/Quests e integrações cross-mod; garantir ausência de dupla aplicação de eventos/permissões.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat

## Lote 11–20: histórico cumulativo FTB XMod Compat 21.1.11→21.1.13
**Retificação:** última versão publicada NeoForge 1.21.1 é 21.1.13 (20/10/2026), não 21.1.12. Instalado 21.1.11 permanece imutável.
| Release | Mudanças documentadas |
|---|---|
| 21.1.12, 18/09 | JEI typed recipe manager lookup; stable bookmark API contra crashes nas versões JEI mais novas; background e click handling de JEI quest recipes; fluid tasks como ingredients. A preservação de amount/components ao abrir fluid recipes foi explicitamente declarada para **Fabric**, não aplicar como correção comprovada NeoForge. |
| 21.1.13, 20/10 | Adapta a integração a **SG Economy API 1.1.0 ou superior**. O autor alerta que essa API 1.1.0 é incompatível com suas versões anteriores; é mudança de contrato cross-mod, não alteração do JAR SG Economy instalado. |
Gates: conferir se SG Economy API está realmente presente no perfil e em qual versão; testar FTB Quests/KubeJS, Game Stages, JEI bookmarks/fluid tasks, clique nas quests, APIs soft, servidor dedicado e reconexão, sem duplicação de eventos. Não inferir que todo mod opcional está fisicamente instalado.
Fonte oficial NeoForge 21.1.12: https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/8909889 ; catálogo NeoForge 21.1.13: https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/all ; texto 21.1.13 em https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/9267871 (esse arquivo é Fabric; serve somente ao changelog comum).

## Release NeoForge 21.1.14 — auditoria incremental (17/11/2026; não instalada)

**Autoridade física preservada:** entrada #293 do último snapshot modlist(1).txt: JAR ftb-xmod-compat-neoforge-21.1.11.jar / runtime **21.1.11**. A mesma autoridade registra FTB Library #289 em ftb-library-neoforge-2101.1.36.jar / **2101.1.36**. Não houve novo inventário físico nem teste de instalação neste lote.

**Cadeia de releases NeoForge 1.21.1 — documentada sem saltos após 21.1.11:**

| Release | Data | Fonte primária | Alteração e impacto |
|---|---|---|---|
| **21.1.12** | 18/09/2026 | [CurseForge NeoForge 8909889](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/8909889) | Lookups tipados de recipes JEI e fixes de crash/bookmarks, GUI de recipes de quests e fluid tasks. A preservação de amount/components ao abrir fluid recipes foi declarada especificamente para Fabric, não comprovada para NeoForge. |
| **21.1.13** | 20/10/2026 | [CurseForge NeoForge 9267870](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/9267870) | Compatibilidade com **SG Economy API 1.1.0+**; o upstream alerta que essa versão da API é incompatível com releases anteriores. Não foi comprovada a presença física de SG Economy API no pack. |
| **21.1.14** | 27/10/2026 | [CurseForge NeoForge 9344504](https://www.curseforge.com/minecraft/mc-mods/ftb-xmod-compat/files/9344504) | Adaptação para **FTB Library 2101.1.38+** após quebra de API na camada de abstração de moedas da FTB Library. O upstream declara esse mínimo como obrigatório para a nova release. |

**Gate para atualização física — BLOQUEADO:** FTB XMod Compat **21.1.14 não deve ser instalado isoladamente** sobre o snapshot com FTB Library **2101.1.36**, inferior à mínima exigida (2101.1.38). Revalidar a atualização conjunta de FTB Library, Teams, Chunks e Quests e, caso presente, SG Economy API. Testar JEI recipes/bookmarks/click handling/fluid tasks, provider monetário, rewards de quests, servidor dedicado, reconexão e ausência de duplo registro de eventos. Testes runtime, inspeção byte a byte do binário candidato e novo dump físico **não foram executados**.

**Conclusão documental:** versões intermediárias **21.1.12 → 21.1.13 → 21.1.14** examinadas a partir de changelogs oficiais, complementando as seções históricas deste dossier. Em 17/11/2026, **21.1.14 é a última publicação NeoForge 1.21.1 localizada**; o JAR e a versão instalada **21.1.11** permanecem intactos, assim como o nome do dossier. Sem nova mecânica de gameplay independente anunciada, mas com mudanças relevantes de contrato de integração.


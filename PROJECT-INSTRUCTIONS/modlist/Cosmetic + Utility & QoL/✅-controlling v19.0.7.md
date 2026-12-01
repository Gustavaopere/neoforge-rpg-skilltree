# Controlling — 19.0.7

## Propriedades vigentes — 01/12/2026

- **Mod:** Controlling
- **Arquivo JAR instalado (declarado):** `Controlling-neoforge-1.21.1-19.0.7.jar`.
- **Versão instalada declarada:** `19.0.7` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #108 (preservada).
- **Categoria CurseForge / pasta:** Cosmetic + Utility & QoL.
- **Atualização/Status:** `19.0.5` → `19.0.7`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local e metadata não reinspecionados.
- **Estado da pesquisa:** publicações e deltas verificáveis documentados; limitações de fonte explicitadas abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** Client-side; Searchables #498 1.0.2 registrado; mínimo novo não demonstrado.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/controlling/files/9874881
- **Procedência:** declaração do usuário, publicações oficiais e evidências upstream qualificadas; sem novo SHA de instalação ou metadata binária.

## Auditoria incremental e contrato vigente

19.0.7 (28/11/2026): corrige impossibilidade de definir teclas modificadoras em determinados casos. [Commit 2f0cefe](https://github.com/Jaredlll08/Controlling/commit/2f0cefec1469b22b477d35a7c7ced253159f17d2) remove chamada redundante ao handler genérico antes do tratamento NeoForge. [Commit 9692ce7](https://github.com/Jaredlll08/Controlling/commit/9692ce7c714bc4bed6bd86e419db48d52bc88edc) corrige publicação, acrescentando tag Client no pipeline; não é novo recurso de gameplay. 19.0.6: não localizada publicação independente para 1.21.1 NeoForge nos catálogos pesquisados; commits da branch mostram duas etapas após baseline, mas não atribuir distribuição .6 sem arquivo demonstrado. QA: atalhos com Ctrl/Shift/Alt, conflito, tecla não vinculada, search e persistência.

## Histórico documental preservado

> O conteúdo abaixo representa snapshots e auditorias anteriores; prevalecem os campos vigentes e mudanças acima. Afirmações históricas de instalação, status, dependências e gates não constituem aprovação de QA da versão nova.

# Controlling

> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#108**: JAR `Controlling-neoforge-1.21.1-19.0.5.jar`, mod id `controlling`, runtime `19.0.5`, SHA-1 `8a34424fc1428778be2fdbfa4da67b21b70bcbfe`.

## Propriedades do registro

- **Mod:** Controlling
- **Arquivo JAR:** `Controlling-neoforge-1.21.1-19.0.5.jar`
- **Versão 1.21.1:** `19.0.5`
- **Categoria:** QoL
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/controlling
- **Função:** Mod client-side que melhora a tela de keybindings com busca, filtros de conflitos e inspeção de teclas disponíveis para administrar controles em instalações com muitos mods.
- **Dependências:** Searchables é dependência confirmada para a linha instalada e está presente no pack. Client-side; não altera o registro server-side de ações dos mods consumidores.
- **Compatibilidade/Riscos:** Baixo risco e focado em UI/input management. Riscos: conflitos com outros mods que substituem a Controls screen, modifier keybinds, UI scale/search cache e Searchables version drift. 19.0.5 corrige double modifier keybinds.
- **Sobreposição:** Pode coexistir com outras utilidades de keybind enquanto não substituírem a mesma Controls screen de forma incompatível. Não altera a semântica da ação registrada pelos mods, apenas sua gestão/apresentação.
- **Observações:** mod id `controlling`; runtime 19.0.5. Recursos: busca de keybinds, filtro de binds em conflito e visualização/gestão de teclas disponíveis; 19.0.5 corrige double modifier keybinds (#214).
- **Procedência:** modlist(1).txt física atual de 20/09/2026 + runtime 19.0.5 + CurseForge oficial Controlling 19.0.5 NeoForge 1.21.1 + documentação oficial já auditada. Reconciliação final: JAR/runtime permanecem exatamente `Controlling-neoforge-1.21.1-19.0.5.jar` / `19.0.5`; Searchables continua dependência confirmada e o boundary client-side permanece inalterado.
- **Histórico da decisão:** Sem decisão formal. Em 08/09/2026, Controlling 19.0.5 foi reconfirmado fisicamente e reconstruído como utilitário client-side de gestão de keybinds. A presença não foi convertida em decisão curatorial.
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 20/09/2026 — reconciliação final física #107: `Controlling-neoforge-1.21.1-19.0.5.jar` / `19.0.5` conferidos contra a modlist atual; Searchables dependency, keybind search/conflict authority, client lifecycle, screen interoperability e regressão de double modifier preservados.
- **Data da última decisão:** não definida

# Dossiê operacional — padrão Alex's Mobs
> ⌨️ Versão física confirmada: `Controlling-neoforge-1.21.1-19.0.5.jar`, mod id `controlling`, runtime `19.0.5`, NeoForge 1.21.1. É um utilitário **client-side** para administrar keybindings; Searchables é dependência confirmada.
## 1. Papel e authority
Controlling reorganiza a experiência da tela vanilla de controles para instalações com muitos binds. Ele não redefine a semântica da ação de cada mod: o mod que registra o keybind continua authority do que acontece quando a tecla é usada.
## 2. Busca
A UI oferece busca para localizar bindings por nome/contexto. Filtrar a lista é apresentação local; bind oculto pelo filtro continua registrado e ativo.
## 3. Conflitos
Controlling facilita identificar keybinds que disputam a mesma tecla/modifier. Marcar dois binds como conflitantes não decide automaticamente qual ação deve vencer em runtime; isso depende do input handling dos mods envolvidos.
## 4. Teclas disponíveis
A interface ajuda a identificar teclas não utilizadas para remapeamento. Disponibilidade é calculada a partir dos binds conhecidos pelo cliente naquele momento e pode mudar quando mods/configs são alterados.
## 5. Searchables
Searchables fornece infraestrutura de busca usada pela linha atual. A presença de Searchables é dependency contract, não uma feature duplicada de Controlling.
Atualizar/remover Searchables exige smoke-test do Controlling e de outros consumers.
## 6. Release 19.0.5
O changelog oficial registra correção de **double modifier keybinds** (#214). Combinações com Ctrl/Shift/Alt ou múltiplos modifiers são regression gate da build física.
Não atribuir outras mudanças de input à 19.0.5 sem changelog versionado.
## 7. Screen interoperability
Outros mods podem substituir/injetar componentes na Controls screen. Sintomas possíveis: barra de busca ausente, botões sobrepostos, filtros quebrados ou screen override completo.
Conflito deve ser provado pelo cliente real, não por mera coexistência de dois mods de QoL.
## 8. Client-only boundary
Controlling é client-side. O servidor não precisa da sua UI para processar ações registradas pelos mods.
Um bind mostrado como livre/conflitante no cliente não autoriza ação server-side; packets/actions continuam validados pelo mod consumidor.
## 9. Lifecycle
Validar menu principal/world pause → Controls, alteração de keybind, reset, mudança de UI scale/idioma, resource reload quando aplicável, restart do cliente e modlist change.
Search/filter state não deve esconder permanentemente bindings depois de limpar o filtro.
## 10. Riscos
1. Controls screen substituída por outro mod.
2. Double modifier regressar.
3. Searchables version drift.
4. Bind conflitante aparecer como resolvido apenas visualmente.
5. Cache/search stale depois de modlist/keybind change.
6. UI scale quebrar componentes.
## 11. Matriz de testes
1. Abrir Controls com a modlist completa.
2. Buscar bind por nome parcial/exato.
3. Filtrar conflitos e limpar filtro.
4. Identificar teclas disponíveis e remapear.
5. Ctrl/Shift/Alt e double modifiers — regressão 19.0.5.
6. Restart cliente e confirmar persistência do bind pelo Minecraft/mod consumidor.
7. UI scale/idioma diferentes.
8. Coexistência com outros mods que alteram Controls screen.
9. Confirmar dedicated server independente do Controlling.
## 12. Evidência
- modlist física atual: Controlling 19.0.5 NeoForge;
- projeto oficial: search/conflict management para keybindings;
- dependency atual: Searchables;
- changelog 19.0.5: fix de double modifier keybinds (#214).
> 🎛️ Boundary canônico: Controlling **organiza a interface de keybindings**; cada mod consumidor continua decidindo o significado e a validação de sua ação.

# Reese's Sodium Options — 2.2.7-beta.2+mc1.21.1

## Propriedades vigentes — 01/12/2026

- **Mod:** Reese's Sodium Options
- **Arquivo JAR instalado (declarado):** `reeses-sodium-options-neoforge-2.2.7-beta.2-mc1.21.1.jar`
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `2.2.7-beta.2+mc1.21.1` — Beta.
- **Categoria CurseForge / pasta:** Miscellaneous
- **Ordem física histórica:** #473 (preservada).
- **Estado da pesquisa:** publicação, changelog/delta e requisitos documentados; metadata e QA pendentes.
- **Estado no pack:** instalação confirmada por declaração do usuário, não inspeção do JAR local.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/reeses-sodium-options/files/9922679).
- **Dependências / compatibilidade / riscos:** Template NeoForge e build do tag mc1.21.1-2.2.7-beta.2 exigem Sodium exatamente 0.8.14-beta.3+mc1.21.1; #512 agora registra beta.3, requisito exato reconciliado documentalmente em 01/12/2026 (item 14); sem QA de runtime. Controlify opcional >=3.0.0; sodiumoptionsapi incompatível em qualquer versão. O registro histórico de Sodium Options API 1.0.10 precisa de reconciliação, não é veto documental.
- **Atualização/Status:** atualizado documentalmente para 2.2.7-beta.2+mc1.21.1; sem homologação em jogo.
- **Procedência:** declaração do usuário + fontes oficiais; SHA e metadata binária não verificados.

## Auditoria incremental

A publicação Beta de 30/11/2026 é a sucessora de beta.1; filename oficial usa -mc1.21.1, build/source deriva versão +mc1.21.1. A página individual não abriu integralmente, mas o resultado indexado do CurseForge identifica o basename e file ID; catálogo oficial e tag confirmam o alvo. O [compare oficial](https://github.com/FlashyReese/reeses-sodium-options/compare/mc1.21.1-2.2.7-beta.1...mc1.21.1-2.2.7-beta.2) foi lido por API GitHub: dois commits (b6f94a6 e 21466c1) e apenas build.gradle.kts alterado; MOD_VERSION beta.2, SODIUM_VERSION beta.3. Não há novo conteúdo de UI demonstrado. [Manifesto template](https://github.com/FlashyReese/reeses-sodium-options/blob/mc1.21.1-2.2.7-beta.2/neoforge/src/main/resources/META-INF/neoforge.mods.toml). QA: abrir opções, navegação, search, reset/undo, persistência, detectar incompatibilidade de provider sem confundir frontend com renderer.

## Histórico documental preservado

> Todo conteúdo abaixo antecede 01/12/2026; expressões de estado vigente e versões de dependências são históricas. Prevalecem os metadados acima.


## Propriedades vigentes — 27/11/2026

- **Mod:** Reese's Sodium Options
- **Arquivo JAR instalado (declarado):** `reeses-sodium-options-neoforge-2.2.7-beta.1-mc1.21.1.jar`
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `2.2.7-beta.1+mc1.21.1` — Beta.
- **Categoria CurseForge / pasta:** Miscellaneous
- **Ordem física histórica:** #473 (preservada).
- **Estado da pesquisa:** atualização documental baseada nas publicações e histórico auditado; metadata interna e runtime não inspecionados.
- **Estado no pack:** instalação declarada pelo usuário em 27/11/2026; não constitui leitura do JAR físico nem aprovação de QA.
- **Fonte:** [arquivo/catálogo oficial CurseForge](https://www.curseforge.com/minecraft/mc-mods/reeses-sodium-options/files/9804580).
- **Dependências / compatibilidade / riscos:** [Template NeoForge](https://github.com/FlashyReese/reeses-sodium-options/blob/mc1.21.1-2.2.7-beta.1/neoforge/src/main/resources/META-INF/neoforge.mods.toml) e [build](https://github.com/FlashyReese/reeses-sodium-options/blob/mc1.21.1-2.2.7-beta.1/build.gradle.kts): Sodium requerido 0.8.14-beta.2+mc1.21.1 (faixa exata); Controlify opcional >=3.0.0; sodiumoptionsapi incompatível [0,). NeoForge 21.1.267 baseline de build, não mínimo demonstrado. Sodium 0.8.13+mc1.21.1 e Sodium Options API 1.0.10 históricos exigem reconciliação. Conflito é gate runtime, não documental.
- **Atualização/Status:** `2.2.3+mc1.21.1` → `2.2.7-beta.1+mc1.21.1`; dependências pendentes serão reconciliadas separadamente.
- **Procedência:** declaração do usuário + publicação oficial para o alvo; sem inferência de hash ou metadata binária.

## Auditoria incremental das versões

2.2.4 (16/09): ícones desfazer/reset. 2.2.6 (21/11): navegação de controle pula scrollbars, links suporte, traduções ucraniana/chinesa/espanhola, build/CI/dependências; [diff](https://github.com/FlashyReese/reeses-sodium-options/compare/mc1.21.1-2.2.4...mc1.21.1-2.2.6). Não localizada 2.2.5 para o alvo. 2.2.7-beta.1 (25/11): atualização Sodium, [diff](https://github.com/FlashyReese/reeses-sodium-options/compare/mc1.21.1-2.2.6...mc1.21.1-2.2.7-beta.1). Filename CF usa -mc1.21.1, artefato GitHub e versão gerada pelo source usam +mc1.21.1; metadata binária não relida.

## Histórico documental preservado

> O conteúdo a seguir antecede 27/11/2026. Expressões como “atual”, “físico”, “pendente”, versões de dependências, hashes e decisões de promoção dizem respeito à data do respectivo snapshot. Para versão instalada declarada prevalecem as propriedades vigentes acima. A análise técnica histórica continua útil quando não contradita pelo delta auditado; não constitui nova inspeção binária.

> **Autoridade física atual — 27/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física **#473**: JAR `reeses-sodium-options-neoforge-2.2.3+mc1.21.1.jar`, mod id `reeses_sodium_options`, runtime `2.2.3+mc1.21.1`, SHA-1 `904f815b1f5c48703c354d432fcbc3531022337f`. Sodium físico atual permanece `0.8.13+mc1.21.1`.
- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1

## Propriedades do banco

- **Mod:** Reese's Sodium Options
- **Arquivo JAR:** `reeses-sodium-options-neoforge-2.2.3+mc1.21.1.jar`
- **Versão 1.21.1:** 2.2.3+mc1.21.1
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** QoL, Visual, Performance
- **Função:** Frontend client-side alternativo para as opções do Sodium, com busca, navegação por tabs/grupos e controles de UI; não implementa o renderer nem otimização de FPS própria.
- **Dependências:** Sodium 0.8.13+mc1.21.1 é o provider-base presente. Sodium Options API 1.0.10 também está no pack, sem hook específico atribuído sem source pin.
- **Sobreposição:** Sobrepõe somente a interface de configuração do Sodium. Sodium continua authority de settings/render/performance; Reese's organiza a tela.
- **Compatibilidade/Riscos:** Client-only. Riscos: Sodium API drift, UI/provider mismatch, search/scroll state incorreto, conflito com outra screen injector e semântica stale de reset/undo. Não deve ser tratado como mod de performance independente.
- **Observações:** Build 2.2.3 para NeoForge 1.21.1. Delta confirmado inclui melhorias de search/highlight/scroll, navegação Enter/Shift+Enter, limite de resultados, Always Show Action Buttons e fix relacionado a Controlify.
- **Procedência:** modlist.txt física canônica de 10/09/2026 + metadata do JAR + publicação/changelog oficial Reese's Sodium Options 2.2.3.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/reeses-sodium-options
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — runtime físico permanece 2.2.3+mc1.21.1. Reese's Sodium Options 2.2.4 existe para NeoForge 1.21.1; o único delta publicado é visual, substituindo os ícones de undo/reset.
- **Histórico da decisão:**
- **Data da última decisão:** 2026-08-26

# Dossiê operacional — padrão Alex's Mobs

> **ESCOPO CANÔNICO.** Runtime físico: `reeses-sodium-options-neoforge-2.2.3+mc1.21.1.jar`, mod id `reeses_sodium_options`, versão `2.2.3+mc1.21.1`. É um mod **client-side de interface** para a tela de opções do Sodium; não implementa o renderer nem adiciona otimizações gráficas próprias.

## 1. Identidade e papel
- **Mod:** Reese's Sodium Options.
- **JAR:** `reeses-sodium-options-neoforge-2.2.3+mc1.21.1.jar`.
- **Mod id:** `reeses_sodium_options`.
- **Versão instalada:** `2.2.3+mc1.21.1`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Ambiente publicado:** Client.
- **Provider-base presente:** Sodium 0.8.13+mc1.21.1.

## 2. Papel no modpack
Substitui/reorganiza o frontend da tela de opções do Sodium para tornar um conjunto grande de opções mais navegável. Seu domínio é **UI/configuração gráfica**, não performance de renderização.

Remover Reese's não remove Sodium; apenas muda a forma de expor e navegar suas opções.

## 3. Autoridade e ownership
- **Sodium:** autoridade dos settings e do comportamento do renderer/performance.
- **Reese's Sodium Options:** autoridade da organização, pesquisa, navegação e apresentação da tela alternativa.
- **Minecraft/NeoForge:** continuam responsáveis por persistência e lifecycle base de options conforme as APIs utilizadas.

Uma opção exibida por Reese's não pertence funcionalmente ao Reese's só por aparecer em sua tela.

## 4. Superfície de UI confirmada
A documentação da linha 2.2.3 descreve:
- search bar;
- lista vertical rolável de tabs/pages;
- grupos de tabs de mods recolhíveis;
- grupos de opções recolhíveis;
- headers customizáveis com ícones/version labels.

A release 2.2.3 aprimora especificamente a experiência de busca e navegação em resultados.

## 5. Delta da versão 2.2.3
O changelog oficial da build instalada documenta:
- melhor highlight/selection border/tooltips nos resultados;
- limite configurável de resultados;
- Enter para próximo resultado e Shift+Enter para anterior;
- correção de resultado selecionado que não rolava para a área visível em páginas longas;
- opção **Always Show Action Buttons**;
- botões reset/undo visíveis mesmo quando desabilitados;
- correção de posição de cycling de tabs/headers relacionada ao Controlify.

Esses itens são regression gates objetivos da versão instalada.

## 6. Configuração e persistência
Reese's atua sobre opções gráficas existentes e sobre preferências de sua própria UI. O risco operacional principal é a tela apresentar um valor que não seja salvo/aplicado pelo provider correto.

Não foi inferido o arquivo/classe exato de configuração sem source pin da 2.2.3.

## 7. Client / Server
É **client-side**. Não deve registrar gameplay, alterar lógica de servidor ou ser requisito funcional de um dedicated server.

Um servidor sem Reese's continua compatível com clientes que o usam, desde que as dependências gráficas client-side estejam coerentes.

## 8. Lifecycle
Validar:
- abertura/fechamento repetido da options screen;
- alteração, Apply/Done e reabertura;
- restart completo do cliente;
- troca de resource pack/shader quando opções relacionadas são expostas;
- mudança de resolução/gui scale;
- entrada/saída de mundo sem perda de configuração;
- atualização de Sodium sem orphan tabs/options.

## 9. Integrações concretas no pack
- **Sodium 0.8.13:** provider-base das opções gráficas reorganizadas.
- **Sodium Options API 1.0.10:** está presente no pack; sua presença pode ampliar superfícies de opções de terceiros, mas esta ficha não atribui hooks específicos ao Reese's sem source correspondente.
- **Controlify:** a release 2.2.3 registra correção de navegação relacionada ao Controlify; isso é lineage da UI, não dependência obrigatória inferida.

## 10. Performance
O mod pode reduzir custo humano de encontrar/configurar opções, mas **não deve ser contabilizado como mod de otimização de FPS**. Ganhos ou perdas de FPS resultam principalmente do valor das opções do Sodium e do renderer, não da existência da tela alternativa.

## 11. Riscos técnicos
1. **UI/provider mismatch:** tela mostra opção que não aplica ou salva corretamente.
2. **Sodium API drift:** mudança na estrutura das pages/options quebra a UI.
3. **Search state bug:** highlight/scroll aponta para item errado.
4. **Third-party tab conflict:** dois mods tentam organizar/injetar a mesma screen.
5. **Reset/undo semantics:** botão visível mas ação incorreta ou stale.
6. **Misclassification:** tratar Reese's como otimização independente e remover Sodium por engano.

## 12. Matriz de testes
- [ ] Cliente NeoForge inicia com Reese's 2.2.3 + Sodium 0.8.13.
- [ ] Options screen abre sem crash.
- [ ] Search encontra uma opção conhecida e destaca o resultado correto.
- [ ] Enter e Shift+Enter percorrem resultados na direção documentada.
- [ ] Resultado em página longa é rolado para a área visível.
- [ ] Limite configurável de resultados é respeitado.
- [ ] Always Show Action Buttons altera somente apresentação esperada.
- [ ] Reset/undo executam sobre a opção correta e não alteram outras settings.
- [ ] Alteração gráfica persiste após restart do cliente.
- [ ] Dedicated server não exige o mod para iniciar.

Nenhum teste foi marcado como aprovado nesta auditoria documental.

## 13. Evidências e limites
- Modlist física: JAR/mod id/runtime exatos.
- Publicação oficial da 2.2.3: NeoForge 1.21.1, ambiente Client e changelog específico.
- Documentação oficial do projeto: arquitetura de navegação/search/groups.
- **Limite:** não foi feita inspeção de source pin exato para inventariar classes ou mixins internos; nenhum ganho de performance foi atribuído ao mod sem benchmark.


## 14. Atualização upstream 2.2.4 — não instalada
O pack continua fisicamente em **2.2.3+mc1.21.1**. O CurseForge publica **2.2.4** para NeoForge 1.21.1 em 16/09/2026.

Entre 2.2.3 e 2.2.4 há uma única mudança publicada: **substituição dos ícones de undo e reset** (upstream PR #182). Não há mudança documentada de ownership, settings do Sodium, algoritmo de renderização ou ganho de performance.

Impacto para o catálogo: atualização disponível, **baixa criticidade e somente UI**. Ao promover, o regression gate é abrir a tela de opções do Sodium e validar os botões de undo/reset, busca, tabs e persistência normal das configurações.

**Fontes upstream:** CurseForge Reese's Sodium Options 2.2.4 para NeoForge 1.21.1; release/tag upstream 2.2.4 / PR #182.

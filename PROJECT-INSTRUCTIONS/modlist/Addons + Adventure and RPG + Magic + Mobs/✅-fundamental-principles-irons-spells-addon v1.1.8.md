# Fundamental Principles - Iron's Spells Addon — 1.1.8

## Propriedades vigentes — 01/12/2026

- **Mod:** Fundamental Principles - Iron's Spells Addon, YpsilonM, CurseForge 1347399.
- **Arquivo JAR instalado (declaração do usuário):** `ypfundamentals-1.1.8.jar`; a ficha oficial usa display `fundamental_principles_v_1.1.8.jar`, distinto do filename real.
- **Versão instalada declarada:** `1.1.8` — Release de 29/11/2026, Minecraft 1.21.1 / NeoForge, file 9884928, client & server (classificação do projeto).
- **Ordem física histórica:** #575 (preservada).
- **Categoria CurseForge / pasta:** Addons + Adventure and RPG + Magic + Mobs (reconfirmadas na ficha oficial).
- **Atualização/Status:** 1.1.7.1 → 1.1.8; ficha oficial e changelog recuperados em 01/12/2026. Pendência anterior de identificação encerrada.
- **Estado no pack:** instalação declarada pelo usuário; arquivo local, SHA e metadata interna não relidos.
- **Estado da pesquisa:** delta publicado da 1.1.8 auditado; source pin e registry 15/15 históricos de 1.1.7.1 não são prova da ABI nem do catálogo da 1.1.8. Sem homologação de runtime.
- **Dependências:** Iron's Spells 'n Spellbooks, GeckoLib, Ace's Spell Utils (ASU). A release informa atualização de ASU e GeckoLib, sem declarar mínimos numéricos. O índice registra #003 ASU 1.2.7.2-1.21.1, #301 GeckoLib 4.9.6 e #342 Iron's 1.21.1-3.16.4. Catálogo secundário aponta ASU 1.2.7.5-1.21.1 como distribuição correspondente, não piso confirmado; ASU aguarda sincronização documental em lote próprio. GeckoLib 4.9.5 e Iron's 3.16.4 são referências correspondentes no mesmo catálogo, não mínimos de manifesto. Não tratar dependência transitiva como top-level presumido.
- **Compatibilidade/Riscos:** novos sistemas Efficiency, Incantations, Invasions e alterações em Reinforcement, Saeptum, economia de mana/XP/fatigue e Runear ampliam a fronteira de ownership do provider. Não duplicar settlement de progressão, mitigação ou recompensa, nem presumir novos hooks. Testes pendentes.
- **Fonte:** [ficha oficial 9884928 e changelog](https://www.curseforge.com/minecraft/mc-mods/fundamental-principles/files/9884928); [projeto oficial](https://www.curseforge.com/minecraft/mc-mods/fundamental-principles); [catálogo secundário](https://modpacks.ch/mods/minecraft/1347399/fundamental-principles-iron-s-spells-addon).
- **Procedência:** declaração do usuário e publicação oficial; sem inspeção local do novo JAR.

## Auditoria incremental — 1.1.7.1 → 1.1.8

O catálogo secundário atualizado enumera as duas releases consecutivamente; a ficha atual do projeto e a publicação individual confirmam 1.1.8. A listagem oficial antiga estava defasada. Não foi identificada publicação intermediária posterior a 1.1.7.1 e anterior a 1.1.8 nas fontes recuperadas; o filtro oficial de alphas mais recente não pôde ser recuperado. Não confundir com o backport Forge 1.20.1.

### Sistemas e conteúdo da 1.1.8

| Domínio | Delta publicado pelo autor |
|---|---|
| Star alignment | Chance em mobs reduzida de 5% para 2%; reduz cooldowns das spells à metade, com novo efeito visual de impacto e som alterado. |
| Mana Reinforcement | Não pode ser ativado durante casting; partículas por escola; desgaste de armadura passa a 25% do original por padrão (configurável); poder mágico da escola entra na defesa. Corrigida redução de spell power. Configuração de cliente permite ocultar camada adicional; servidor controla limiar de mana para quebra da barreira, escalas de mana/poder e custos por dano mitigado integralmente ou não. Partículas personalizadas por escola no formato `schoolname=minecraft:particle`, com tipo SimpleParticleType. |
| Incantations (opcional) | Gestos manuais recuperam um nível de fadiga por nível de incantation ou fortalecem a próxima spell; casting e incantation são mutuamente exclusivos; interrupção por dano configurável. Configura duração, bônus de spell power e redução de regeneração de mana, velocidade e salto durante a ação. |
| Efficiency (opcional) | Stat evolutivo que modifica custo de mana; perda periódica de pontos pode ser ativada/configurada. A progressão requer consumo crescente de mana por nível; consumo por reinforcement também participa. |
| Dominan spells | Concedem XP adicional às Principles correspondentes, ajustável. |
| Invasions | Sellia's Mage com variantes tanque, curador e combatente, podendo surgir com reinforcement. Sellia's Ruins em snowy plains; entrar com permafrost shard inicia invasão. Ondas dependem da dificuldade; todos os invasores devem morrer para vitória, enquanto a morte de qualquer jogador encerra o evento. Cada jogador recebe loot bag em caso de vitória. Escopo exato de participantes e IDs não publicados. |
| Runear | Receita de Aegis removida; encantamento passa a ser negociável. Runear's rock em stony peaks garante spawn de Runear; Hirsute Necklace é acessório Curios de resistência a spells. |
| Saeptum | Recast desativa a barreira; novo efeito visual cromático, tooltip de refinement, fórmulas de refinement e dano sure-hit modificadas, partículas e variantes de textura do bloco de barreira. Não inferir valores das fórmulas ou solução de bugs históricos sem source exato. |
| Interface e visual | Novas abas para Dominan e Efficiency na tela de Principles; textura de Ancient Scroll Case alterada. |
| Dependências | ASU e GeckoLib atualizadas na linha 1.1.8; mínimos e metadata binária não fornecidos pelo changelog. |

### Contrato operacional atualizado

- **Authority:** a classificação de spells, XP das Principles, exhaustion, Efficiency, Incantations, Reinforcement e Dominan são sistemas do Fundamental Principles. RPG Skill Tree / Black Arcana não devem contabilizar consumo de mana, mitigação, XP ou bônus uma segunda vez; evento visual não é confirmação causal.
- **Invasions:** a estrutura, gatilho por shard, ondas e loot bag pertencem ao provider. Não conceder loot adicional por morte individual de mob nem duplicar recompensa coletiva em recast/relog/restart. Não assumir que todos os jogadores do servidor participam sem inspeção da implementação.
- **Runear:** não documentar receita removida como vigente; reconciliar JEI, trades e gates de Aegis, loot e acessórios. Não introduzir IDs ou fórmula de resistência especulativos.
- **Saeptum:** lifecycle precisa ser revalidado com desligamento por recast, alteração de refinement e sure-hit; verificar world restoration, chunk tickets, concorrência e cleanup. Riscos source-level históricos de Lapsus, Laceration, Burning Spirit e Pyrokinesis continuam hipóteses de regressão, não bugs demonstrados na 1.1.8.
- **QA pendente:** boot cliente/dedicado com dependências coordenadas; progressão e decay de Efficiency; fadiga e buff de Incantations com interrupção/casting; defesa/armadura e consumo de mana em Reinforcement; Star alignment/cooldown; Dominan XP; invasões em múltiplas dificuldades e participantes (vitória, morte, logout, restart, recompensa idempotente); spawn/trades Runear e Curios; recast e restauração Saeptum; configuração e reload; registro de spells e consumers. Nenhum teste in-game executado.
- **Limites:** não foi obtido source pin correspondente ao binário 1.1.8, manifesto, SHA ou comparação de JAR. Não transportar mudanças do commit beta de agosto como se fossem prova de implementation atual. Changelog oficial suficiente para sincronização documental do release; integração de código permanece fail-closed até evidência apropriada.

## Histórico documental preservado

> O conteúdo abaixo descreve snapshots e auditorias da versão 1.1.7.1 e a pendência anterior à recuperação da ficha 9884928. As propriedades vigentes acima substituem afirmações antigas de versão atual, estado físico e bloqueio de publicação; datas, pin e evidências históricas são preservados.

# Fundamental Principles - Iron's Spells Addon

> **Pendência de atualização declarada — 01/12/2026:** alvo provável `1.1.8`, de 29/11/2026, NeoForge 1.21.1, conforme [catálogo secundário](https://modpacks.ch/mods/minecraft/1347399/fundamental-principles-iron-s-spells-addon) (display `fundamental_principles_v_1.1.8.jar`, basename indicado `ypfundamentals-1.1.8.jar`). A [listagem oficial recuperável](https://www.curseforge.com/minecraft/mc-mods/fundamental-principles/files/all) ainda exibe 1.1.7.1; ficha individual e changelog de 1.1.8 não recuperados. A versão 1.1.7.1 abaixo permanece a última certificada, não uma negação da atualização declarada. O catálogo secundário distingue três dependências diretas (Ace's Spell Utils, GeckoLib, Iron's Spells 'n Spellbooks) e quatro transitivas (playerAnimator, Iron's Lib, Curios API via Iron's; bendy-lib via playerAnimator, sem arquivo correspondente encontrado). As versões correspondentes indicadas pelo catálogo não estabelecem mínimos do manifesto. Não atribuir deltas do source posterior à 1.1.7.1 à nova distribuição sem comprovação. Nenhum bloqueio por dependências desatualizadas.

> **Autoridade física atual — 28/09/2026.** Ordem física **#575**: JAR `ypfundamentals-1.1.7.1.jar`, mod id `ypfundamentals`, runtime `1.1.7.1`, SHA-1 `a2855c253202a8fcc2925fcf5b1bf86d64fbe4da`.
- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1

## Propriedades do banco

- **Mod:** Fundamental Principles - Iron's Spells Addon
- **Arquivo JAR:** `ypfundamentals-1.1.7.1.jar`
- **Versão 1.21.1:** 1.1.7.1
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** Magia, RPG
- **Função:** Addon de Iron's Spells que adiciona progressão por 13 Principles classificadas automaticamente nos spells, leveling por casting, spell exhaustion, passivos por categoria, progressão de spellbooks, novos spells e mobs voltados a combate mágico PvE/PvP.
- **Dependências:** Iron's Spells 3.16.3 + Ace's Spell Utils 1.2.7.2 + GeckoLib 4.9.2 no pack; source 1.1.7.1 foi compilado contra Iron's 3.16.2.
- **Sobreposição:** Sobreposição alta e transversal: classifica spells de todos os providers por 13 Principles e liquida XP, níveis, fatigue/passivas, targeting/range/recast/teleport/healing/potentiation. Black Arcana não deve criar ledger paralelo nem reaplicar passivas.
- **Compatibilidade/Riscos:** Alta sobreposição transversal de progressão/gating. Não duplicar Principle XP, exhaustion, passivas, recasts ou spell settlement. Blockers source-level existentes permanecem fail-closed; interop com Iron's 3.16.3 requer runtime QA.
- **Observações:** JAR físico `ypfundamentals-1.1.7.1.jar`, mod id `ypfundamentals`, runtime 1.1.7.1. Metadata físico exibe `Ypsilon's Fundamentalism`; distribuição oficial atual usa o nome Fundamental Principles e publica a mesma versão 1.1.7.1. O filename oficial de distribuição é diferente do filename físico do pack; isso não constitui segundo mod. Source pin `a9b8f8222fb2a800edece8c1568984bd2a764fc2` preservado. Iron's 3.16.3 exige runtime QA.
- **Procedência:** modlist.txt física atual consultada em 13/09/2026 + source pin 1.1.7.1 + CurseForge/Modrinth oficiais Fundamental Principles 1.1.7.1 + Iron's Spells 3.16.3, Ace's Spell Utils 1.2.7.2 e GeckoLib 4.9.2. Nenhum runtime QA foi executado.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/fundamental-principles
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 13/09/2026 — Fundamental Principles / Ypsilon's Fundamentalism 1.1.7.1 permanece exatamente instalado e atual; source pin, catálogo 15/15, 13 Principles e runtime gate Iron's 3.16.3 preservados.
- **Histórico da decisão:** 
- **Data da última decisão:** 2026-09-09

# Dossiê operacional — padrão Alex's Mobs

> ✅ **Auditoria canônica 1.1.7.1 — 2026-09-07**
> Source pin exato: `ypsilonM/FundamentalPrinciples-1.21.1@a9b8f8222fb2a800edece8c1568984bd2a764fc2` (`final 1.1.7.1`). O registry possui **15 spells ativos** e a Wiki do Black Arcana documenta 15/15 individualmente na PR #74.
> Os **13 Principles** são um sistema transversal separado: o addon analisa o `SpellRegistry` global por ASM, gera categorias, mantém XP/nível 0–20 e aplica passivas/unlocks. Black Arcana deve observar esse settlement, não criar segundo ledger.
> Principais QA gates estáticos: Lapsus usa `BlockPos location` na instância singleton da spell; Laceration exibe 40% reduced healing mas o handler produz 52% de redução sem Blight; Burning Spirit nível 1 calcula pulse damage 0; Pyrokinesis identifica magic projectiles de fogo por nome de classe contendo `FIRE`; Saeptum usa domain lifecycle do Ace's Spell Utils com barrier/world restoration e region ticket.
> Source 1.1.7.1 compila contra Iron's 3.16.2; o pack usa 3.16.3, então comportamento sensível a API permanece em runtime QA.
## Fechamento operacional — auditoria histórica
### 1. Identidade física e nomenclatura
A modlist física vigente confirma `ypfundamentals-1.1.7.1.jar`, mod id `ypfundamentals`, runtime `1.1.7.1`. O nome exibido no metadata físico é **Ypsilon's Fundamentalism**, enquanto o projeto/distribuição oficial é **Fundamental Principles - Iron's Spells Addon**. Essa diferença de display name não representa dois mods distintos.
### 2. Authority consolidada
- **Iron's Spells 3.16.3**: authority de spell registry, mana, casting, school power e cooldown base.
- **Fundamental Principles**: authority das 13 Principles, classificação global, XP/níveis 0–20, exhaustion/passivas/unlocks e seus 15 spells próprios.
- **Ace's Spell Utils 1.2.7.2**: infrastructure consumida por mechanics como domains/barriers.
- **GeckoLib 4.9.2**: animation/runtime dependency quando aplicável.
Não criar ledger paralelo de Principle XP, não reaplicar passivas e não usar animação/VFX como prova causal de cast bem-sucedido.
### 3. Boundary para RPG Skill Tree / Black Arcana
A classificação automática por ASM atravessa spells de outros providers. Logo, uma spell de outro addon pode participar da progressão de Principles sem deixar de pertencer ao provider original. Mastery externa deve tratar o cast como **uma única cadeia causal**: cast provider → classificação Principle → settlement provider. Não contabilizar novamente cada projectile, recast, tick de exhaustion ou passive pulse.
### 3.1 Taxonomia das 13 Principles e efeitos de progressão

O guia mágico detalhado preserva o significado mecânico das **13 Principles** usadas pela classificação automática: concentração de mana, projéteis, summons, percepção, targeting, repetição de casts, teleporte, status effects, área (AoE), movimento, cura, imbuement e estabilidade estrutural.

A progressão 0–20 por Principle pode liberar/modificar passivos ligados, entre outros, a **mana máxima, precisão de projéteis, cooldown de summons, distância de targeting, chance de cargas extras, duração de efeitos, área, velocidade de movimento durante cast e bônus ligados a armas**. Esses efeitos pertencem ao settlement do Fundamental Principles; uma perk externa deve compor com o resultado do provider, não reproduzir o mesmo bônus por observar a mesma spell.

### 3.2 Spell Exhaustion e Remedium's Law

Além da progressão por Principle, o guia registra **Spell Exhaustion**: casts acumulam fadiga e níveis altos reduzem eficiência mágica até recuperação. A **Remedium's Law** altera especificamente a economia de healing spells: cura pode consumir recursos naturais do corpo, como food/saturation, em vez de ser tratada como conversão direta apenas de mana.

Para perks de cura, mana, alimentação ou redução de custo, essa cadeia deve ser tratada como uma única causalidade autoritativa. Não reembolsar/consumir food ou saturation em paralelo sem um hook comprovado do provider.

### 3.3 Progressão própria de spellbooks

Fundamental Principles também possui **progressão própria de spellbooks por tiers/covers**. Essa progressão aumenta a capacidade do spellbook, incluindo **mais slots e maior poder** conforme o livro evolui. Ela pertence ao addon e é separada tanto do unlock base de spells do Iron's quanto de qualquer progressão do RPG Skill Tree.

Consequência para perks: bônus de spell slots, spellbook tier ou spell power precisam compor com o estado real desse sistema sem conceder novamente os mesmos ganhos. Não inferir tier apenas pelo item visual, não contornar requisitos/custos do provider e não tratar um aumento de slots/poder do spellbook como se fosse XP de Principle. `Mana Reinforcement`, quando presente na linha instalada, pertence ao mesmo domínio de progressão do addon e deve permanecer provider-native até existir hook específico auditado.

### 4. Lifecycle crítico
Validar login/relog, death/respawn, dimension change, server restart, spell registry reload, troca de spellbook, cast interrompido e concorrência multiplayer. State persistente de Principles deve sobreviver apenas conforme contrato do addon; modifiers/passivas não podem ficar órfãos após mudança de condição.
### 5. Riscos source-level já conhecidos
Permanecem os blockers documentados na auditoria pinada: `Lapsus` com location em singleton, divergência tooltip/handler de Laceration, pulse 0 em Burning Spirit lvl1, classificação de Pyrokinesis por nome de classe contendo FIRE e lifecycle complexo de Saeptum. O source 1.1.7.1 compila contra Iron's 3.16.2, enquanto o pack usa 3.16.3; qualquer integração sensível a API permanece fail-closed até runtime QA.
### 6. Matriz de testes
- [ ] Dedicated server inicia com Fundamental Principles 1.1.7.1 + Iron's 3.16.3 + Ace's Spell Utils 1.2.7.2.
- [ ] Registry fecha 15/15 spells sem erro.
- [ ] 13 Principles classificam spells sem duplicar XP.
- [ ] Cast manual concede settlement exatamente uma vez.
- [ ] Recast/projectile/effect derivado não gera novo crédito indevido.
- [ ] Exhaustion/passivas não duplicam modifier após relog/respawn.
- [ ] Lapsus funciona corretamente com dois jogadores simultâneos.
- [ ] Saeptum limpa barrier/domain/chunk ticket em cancel, unload e restart.
- [ ] Interop com Iron's 3.16.3 não produz linkage/mixin regressions.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
### 7. Estado
**SOURCE-PINNED 1.1.7.1 / CATÁLOGO 15/15 + 13 PRINCIPLES PRESERVADO / DOSSIÊ OPERACIONAL COMPLETO / RUNTIME QA PENDENTE.**
## Revalidação física — 11/09/2026
A modlist física continua contendo `ypfundamentals-1.1.7.1.jar`, mod id `ypfundamentals`, versão `1.1.7.1`. O projeto oficial mantém **Fundamental Principles 1.1.7.1** como a release 1.21.1 atual, publicada em 02/08/2026; o filename de distribuição oficial difere do filename físico usado no pack, mas a identidade/runtime e o source pin auditado permanecem coerentes.
O pack continua com Iron's Spells `3.16.3`, Ace's Spell Utils `1.2.7.2` e GeckoLib `4.9.2`. Como o source 1.1.7.1 foi compilado contra Iron's `3.16.2`, o version gate permanece runtime QA, não incompatibilidade presumida. O estado **Integrado ao Github** e a decisão **Sem decisão** foram preservados. Nenhum cast, Principle XP, exhaustion, Saeptum/domain, multiplayer ou linkage test foi executado nesta recatalogação.
## Revalidação física e upstream — 13/09/2026
A posição física atual é #582. Fundamental Principles 1.1.7.1 permanece a release NeoForge 1.21.1 atual. O source pin, catálogo 15/15, 13 Principles e o gate de runtime com Iron's Spells 3.16.3 foram preservados. Nenhum runtime QA foi executado.

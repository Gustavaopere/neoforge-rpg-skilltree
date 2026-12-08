# Reliquified L_Ender 's Cataclysm new relics fix — 1.1.0

## Propriedades vigentes — 07/12/2026

- **Mod:** Reliquified L_Ender 's Cataclysm new relics fix
- **Arquivo JAR instalado (declarado):** `reliquified-lenders-cataclysm-new-relics-fix-1.1.0.jar`
- **Versão instalada declarada:** `1.1.0` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #475.
- **Categoria CurseForge / pasta:** Addons + Bug Fixes + Server Utility.
- **Atualização/Status:** 1.0.2 → 1.1.0.
- **Estado no pack:** instalação declarada pelo usuário, não inspeção física.
- **Estado da pesquisa:** publicações e deltas verificáveis registrados; limites explícitos; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** contrato incremental abaixo; divergências entre lotes não bloqueiam sincronização.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/reliquified-l-ender-s-cataclysm-new-relics-fix/files/9954702).
- **Procedência:** declaração do usuário e fontes oficiais; metadata/hash local não relidos.

## Auditoria incremental e contrato vigente

[1.0.3, 21/09/2026](https://www.curseforge.com/minecraft/mc-mods/reliquified-l-ender-s-cataclysm-new-relics-fix/files/8936348): reabilita Pursuit do Scouring Eye após uso inicial; Void Cloak passa a resgatar portador para última posição segura ou spawn do Overworld, visando corrigir queda interminável no void. [1.1.0, 01/12/2026](https://www.curseforge.com/minecraft/mc-mods/reliquified-l-ender-s-cataclysm-new-relics-fix/files/9954702): bridge da progressão de habilidades legadas e atributos de movimento para Relics 0.12.13; autor relata verificador de bytecode e startup do seu modpack aprovados, não se trata de QA deste repositório. Catálogo antigo exibe .3 como último; página .1.0 mais recente confirma nova release; outras intermediárias não localizadas. Relics #474 0.12.13 no índice e Reliquified L_Ender's Cataclysm #479 0.1.1, requisito alvo documentalmente alinhado. Testar progression/movement, Pursuit, Void Cloak, dimensão, persistência e server authority.

## Histórico documental preservado

> Registros anteriores à atualização de 07/12/2026; prevalece o estado vigente acima.

## Registro anterior — Reliquified L_Ender's Cataclysm — New Relics Fix

> **Autoridade física atual — 27/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física **#475**: JAR `reliquified-lenders-cataclysm-new-relics-fix-1.0.2.jar`, mod id `reliquified_lenders_cataclysm_new_relics_fix`, runtime `1.0.2`, SHA-1 `9d4710e665ec74af917bb9f5f819154ca9f74ca0`. Relics `0.12.8`, Curios `9.5.1+1.21.1`, OctoLib `0.6.2`, L_Ender's Cataclysm `3.33` e Reliquified L_Ender's Cataclysm `0.1.1` permanecem presentes.
- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1

## Propriedades do banco

- **Mod:** Reliquified L_Ender's Cataclysm — New Relics Fix
- **Arquivo JAR:** `reliquified-lenders-cataclysm-new-relics-fix-1.0.2.jar`
- **Versão 1.21.1:** 1.0.2
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** Compat, RPG
- **Função:** Bridge de compatibilidade que adapta Reliquified L_Ender's Cataclysm 0.1.1 da API Relics 0.10 para Relics 0.12.x por Mixins/bytecode, sem substituir o addon original.
- **Dependências:** Presentes fisicamente: Relics 0.12.8, Curios 9.5.1, OctoLib 0.6.2, L_Ender's Cataclysm 3.33 e Reliquified L_Ender's Cataclysm 0.1.1.
- **Sobreposição:** Não é duplicata do addon-base. Reliquified Cataclysm define o conteúdo temático; este fix traduz/adapta chamadas antigas para o framework Relics 0.12.x.
- **Compatibilidade/Riscos:** Bridge de alto acoplamento à API Relics. Riscos: transform/mixin drift, double adaptation após eventual suporte nativo, Curios modifiers stale/duplicados, XP/rank/cooldown migration e motion packet desync. As cinco relics corrigidas permanecem regression gates.
- **Observações:** Revalidado sem reescrever o corpo já completo. A bridge continua separada do addon-base e não assume ownership de relic gameplay; adapta Reliquified Cataclysm 0.1.1 ao Relics 0.12.x.
- **Procedência:** modlist.txt física canônica de 10/09/2026 + JAR/mixins do fix 1.0.2 + publicação oficial do fix + stack físico atual de Relics/Curios/OctoLib/Cataclysm/Reliquified Cataclysm.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/reliquified-l-ender-s-cataclysm-new-relics-fix
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — runtime físico permanece 1.0.2. CurseForge publicou **1.0.3** para NeoForge 1.21.1 em 21/09/2026; o delta de Scouring Eye/Void Cloak foi revisado integralmente e está registrado abaixo.
- **Histórico da decisão:**

# Dossiê operacional — padrão Alex's Mobs

> **ESCOPO CANÔNICO.** Runtime físico: `reliquified-lenders-cataclysm-new-relics-fix-1.0.2.jar`, mod id `reliquified_lenders_cataclysm_new_relics_fix`, versão `1.0.2`. Este mod é uma **bridge de compatibilidade** para manter Reliquified L_Ender's Cataclysm 0.1.1 funcional com Relics 0.12.x; ele não substitui o addon original.

## 1. Identidade, versão e papel
- **Mod:** Reliquified L_Ender's Cataclysm — New Relics Fix.
- **JAR físico:** `reliquified-lenders-cataclysm-new-relics-fix-1.0.2.jar`.
- **Mod id:** `reliquified_lenders_cataclysm_new_relics_fix`.
- **Versão:** `1.0.2`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Papel:** adaptar chamadas antigas do addon `reliquified_lenders_cataclysm` feitas contra a API Relics 0.10 para a API Relics 0.12, usando Mixins e transformação de bytecode sem modificar o JAR original.

## 2. Stack físico confirmado
A modlist canônica contém:
- **Relics:** `relics-1.21.1-0.12.8.jar`.
- **Curios API:** `curios-neoforge-9.5.1+1.21.1.jar`.
- **OctoLib:** `OctoLib-NEOFORGE-0.6.2+1.21.jar`.
- **L_Ender's Cataclysm:** `L_Enders_Cataclysm 1.21.1-3.33.jar`.
- **Reliquified L_Ender's Cataclysm:** `reliquified_lenders_cataclysm-1.21.1-0.1.1.jar`.

Todos os requisitos publicados pelo fix estão fisicamente presentes.

## 3. Authority e ownership
O fix não deve se tornar authority de relic gameplay. Ownership permanece dividido assim:
- **Relics 0.12.8:** framework atual de RelicTemplate, ranks, levels, XP, cooldowns e infraestrutura Relics.
- **Reliquified L_Ender's Cataclysm 0.1.1:** conteúdo/identidade das relíquias do Cataclysm.
- **L_Ender's Cataclysm:** mobs, drops e conteúdo-base de origem.
- **Curios:** slots/equip state.
- **este fix:** somente tradução/compatibilidade entre APIs antigas e atuais.

## 4. Problema que a bridge resolve
A descrição oficial informa que o addon original referencia classes e métodos da antiga API **Relics 0.10** removidos ou alterados na **Relics 0.12**. Sem bridge, isso pode produzir startup errors, linkage failures ou abilities quebradas.

A bridge implementa adaptação sem substituir o JAR original, reduzindo o escopo da intervenção a pontos de compatibilidade.

## 5. Correções funcionais publicadas
A release 1.0.2 documenta:
- correção de startup errors ligados ao `IRelicItem` removido;
- conversão de definições antigas para o sistema `RelicTemplate`;
- restauração de Curios integration e attribute modifiers;
- adaptação de stats, levels, ranks, cooldowns e experience;
- restauração de legacy active ability behavior;
- substituição do antigo player-motion network packet;
- preservação da ordem de abilities e progression values;
- compatibilidade de descriptions/tooltips.

## 6. Relíquias explicitamente corrigidas
O upstream lista exatamente cinco relics:
1. **Void Cloak**.
2. **Scouring Eye**.
3. **Void Vortex in Bottle**.
4. **Vacuum Glove**.
5. **Void Bubble**.

Não foi inferido que outras relíquias sejam alteradas pela bridge sem evidência publicada.

## 7. Client / server e networking
O mod é publicado como Client & Server. A migração inclui substituição de packet de player motion, portanto há superfície de networking real.
- servidor deve continuar authority de progressão/state funcional;
- cliente recebe/renderiza tooltip, Curios state e efeitos locais;
- packet replacement precisa ser testado em multiplayer para evitar double execution, rubber-banding ou ability que só funcione em singleplayer.

## 8. Lifecycle
Validar:
- startup com os cinco requisitos presentes;
- criação/loot/equip de cada relic;
- Curios equip/unequip;
- gain de XP/level/rank e persistência após relog/restart;
- cooldown begin/end e dimension change;
- active ability em singleplayer e dedicated server;
- morte/respawn preservando ou limpando state conforme Relics;
- atualização/reload de datapacks sem perder templates.

## 9. Integrações concretas no pack
- **Relics 0.12.8:** alvo principal da bridge; qualquer update 0.12.x→linha maior é regression gate prioritário.
- **Curios 9.5.1:** equip slots e modifiers.
- **OctoLib 0.6.2:** requisito publicado do stack.
- **Cataclysm 3.33:** provider dos conteúdos-base relacionados.
- Outros addons Reliquified instalados compartilham o framework Relics, mas esta bridge não deve ser aplicada a eles por associação nominal.

## 10. Riscos técnicos
1. **API drift:** Relics update pode tornar Mixins/transforms incompatíveis.
2. **Double adaptation:** se o addon original ganhar suporte nativo à Relics 0.12, manter o fix pode duplicar transforms.
3. **Curios modifiers:** stale/duplicated modifiers após equip/unequip/relog.
4. **Progression migration:** XP/rank/cooldown podem resetar ou duplicar se IDs/serialização divergirem.
5. **Networking:** player-motion replacement precisa de causalidade única e server authority.
6. **Tooltip only ≠ state:** descrição correta não prova que ability/progressão funciona.

## 11. Matriz de testes
- [ ] Dedicated server boot sem linkage error de `IRelicItem`.
- [ ] Todas as cinco relics aparecem/instanciam corretamente.
- [ ] Equip/unequip em Curios sem modifier duplicado.
- [ ] Level/rank/XP avançam uma vez e persistem após restart.
- [ ] Cooldowns não resetam/duplicam indevidamente.
- [ ] Active abilities das cinco relics funcionam em singleplayer.
- [ ] Active abilities funcionam em multiplayer remoto.
- [ ] Motion-related behavior sem desync/rubber-band.
- [ ] Tooltips/descriptions corretos após evolução da relic.
- [ ] Remover o fix em ambiente de teste reproduz a incompatibilidade esperada; reinstalar restaura o stack.

Nenhum teste foi marcado como aprovado nesta auditoria.

## 12. Evidências
- Modlist física canônica de 10/09/2026: JARs e versões do stack.
- CurseForge oficial do fix 1.0.2: propósito, API 0.10→0.12, técnicas Mixins/bytecode, oito famílias de correção, cinco relics e requisitos.

## 13. Atualização upstream 1.0.3 — não instalada
A autoridade física continua em **1.0.2**. A próxima release pública para NeoForge 1.21.1 é **1.0.3**, publicada em 21/09/2026.

O changelog oficial corrige três problemas diretamente ligados a state persistente/teleporte:
- corrige a habilidade **Pursuit do Scouring Eye** ficando permanentemente inutilizável depois da primeira ativação;
- corrige o **Void Cloak** fazendo o jogador cair indefinidamente no void;
- o Void Cloak passa a resgatar o usuário para a **última posição segura**, usando o spawn do Overworld como fallback quando necessário.

Impacto para o pack: Pursuit precisa limpar/reconstruir cooldown/activation state corretamente; Void Cloak passa a depender de uma referência de posição segura, portanto dimension change, relog, death e chunk unload são superfícies críticas. O fallback de spawn deve executar uma única vez e não criar loop de teleport/rubber-band.

Gate de promoção 1.0.2→1.0.3: Pursuit repetido em várias ativações; cooldown + relog; Void Cloak sobre void, em outra dimensão e sem posição segura válida; fallback ao spawn do Overworld; multiplayer remoto; death/respawn; Curios equip/unequip; ausência de double teleport; persistência de XP/rank/cooldown das demais relics.

Fonte upstream: CurseForge file ID 8936348, `reliquified-lenders-cataclysm-new-relics-fix-1.0.3.jar`.
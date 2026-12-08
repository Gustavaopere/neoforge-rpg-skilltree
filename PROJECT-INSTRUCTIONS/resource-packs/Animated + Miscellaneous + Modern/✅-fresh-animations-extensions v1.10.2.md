# Fresh Animations: Extensions — 1.10.2

## Propriedades vigentes — 08/12/2026

- **Tipo:** Resource Pack / Addon (All Extensions).
- **Arquivo ZIP instalado (declarado):** `FA-All_Extensions-v1.10.2.zip`.
- **Versão declarada:** 1.10.2, Release, Minecraft 1.21.1 explicitamente suportado.
- **Posição histórica:** #38 no índice de resource packs.
- **Categoria/pasta:** Animated + Miscellaneous + Modern (organização temática preexistente; 16x é resolução, não tema).
- **Atualização/Status:** 1.8.1 → 1.10.2.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** cadeia de publicações aplicáveis 1.10, 1.10.1 e 1.10.2 documentada; 1.9.x excluída pelo catálogo filtrado 1.21.1; sem comparação binária ou QA.
- **Dependências / Compatibilidade/Riscos:** Fresh Animations base, EMF/ETF; formato FA 1.11 utilizado por modelos novos. Versão de base registrada 1.10.4 é histórica e deve ser reconciliada com as extensões; não bloqueia sincronização. Testar load order, assets de villagers/creepers/spiders e quivers, overlays Excalibur/Refreshed, emissives, `pack.mcmeta` e reload. Não atribuir assets de versões futuras a Minecraft 1.21.1.
- **Fonte:** [CurseForge 10050975](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/10050975).
- **Procedência:** declaração do usuário e distribuição oficial; hash e pack.mcmeta do ZIP novo não inspecionados.

## Auditoria incremental

1.10 e 1.10.1 (31/10/2026): [CF 9381532](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/9381532), [CF 9389506](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/9389506). Auditoria detalhada anterior preservada abaixo: modelos/texturas de filhotes e adaptação ao formato FA 1.11, correção de aranhas em Spiders Edit 2.3.1. 1.10.2 (05/12/2026, CF 10050975): Details 2.4.1 corrige animações da cabeça de zombie villagers em 1.21.1 e anteriores, corrige baby zombie villager e ajusta modelo; Quivers 2.3.1 corrige animações de cabeça na mesma faixa. Bundle mantém Objects 2.1.3, Emissive 1.7, Creeper Edit 2.2 e Spiders Edit 2.3.1. Mudanças exclusivamente visuais, sem implicação de gameplay.

## Histórico documental preservado

> Os dados e estados abaixo são de snapshots anteriores e não substituem a declaração vigente. Nenhum QA de runtime ou inspeção do novo ZIP realizado.

## Registro anterior — Fresh Animations: Extensions

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na exportação:** Instalado — Dossiê completo
- **Tipo de conteúdo:** Resource Pack, Addon
- **Arquivo:** `FA+All_Extensions-v1.8.1.zip`
- **Versão 1.21.1:** 1.8.1
- **Data da exportação:** 2026-09-11

## Autoridade e limite físico na exportação

- O dossiê Notion registra `FA+All_Extensions-v1.8.1.zip` como fisicamente confirmado por captura da pasta Resource Packs do perfil em 08/09/2026.
- A modlist física acessível de 08/09/2026 confirma `entity_model_features-3.3.5-1.21-neoforge.jar` (mod id `entity_model_features`, runtime `3.3.5`) e `entity_texture_features-7.2.1-1.21-neoforge.jar` (mod id `entity_texture_features`, runtime `7.2.1`).
- Fresh Animations `1.10.4` e o próprio bundle de Extensions são autoridades visuais registradas pela captura de Resource Packs, não por JAR top-level da modlist.
- A release 1.8.1 agrega seis extensões oficiais; a exportação não transforma essa lista em autoridade funcional sobre entidades, itens, AI ou gameplay.

## Propriedades do banco

- **Mod:** Fresh Animations: Extensions
- **Arquivo JAR:** `FA+All_Extensions-v1.8.1.zip`
- **Tipo de conteúdo:** Resource Pack, Addon
- **Versão 1.21.1:** 1.8.1
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** Visual
- **Função:** Bundle oficial de extensões para Fresh Animations que agrega módulos visuais de objects, quivers, emissive effects, creeper edit, spiders edit e details em um único resource pack.
- **Dependências:** Ecossistema Fresh Animations. O perfil contém Fresh Animations 1.10.4, EMF 3.3.5 e ETF 7.2.1; esses componentes formam o stack visual no qual as extensões são usadas.
- **Sobreposição:** Pode disputar creeper/spider/entity details e outros assets com packs dedicados. Creepers Refreshed + Fresh Animations, Mobs Refreshed + Fresh Animations e outras camadas específicas devem ter prioridade deliberada conforme o visual desejado.
- **Compatibilidade/Riscos:** All Extensions 1.8.1 suporta explicitamente Minecraft 1.21.1. Como o bundle toca múltiplas famílias de assets, pode competir com packs dedicados de creepers/spiders/objects/emissives e com compats Refreshed. Prioridade precisa ser validada asset por asset.
- **Observações:** Arquivo físico `FA+All_Extensions-v1.8.1.zip`, versão 1.8.1. Inclui Objects 2.1, Quivers 2.2, Emissive 1.5, Creeper Edit 2.1, Spiders Edit 2.1 e Details 2.2.1; changelog corrige villagers não dormindo em algumas versões.
- **Procedência:** CurseForge oficial Fresh Animations: Extensions, `FA+All_Extensions-v1.8.1.zip` + captura Resource Packs do perfil em 08/09/2026 + stack físico Fresh Animations/EMF/ETF.
- **Fonte:** https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/7953813
- **Atualização/Status:** PADRÃO ALEX'S MOBS APLICADO EM 11/09/2026 — Fresh Animations Extensions 1.8.1, bundle oficial de seis extensões, suporte 1.21.1, stack FA/EMF/ETF, overlaps, riscos e QA catalogados.
- **Histórico da decisão:**

# Dossiê operacional — padrão Alex's Mobs

> **Resource pack físico confirmado:** `FA+All_Extensions-v1.8.1.zip`, versão `1.8.1`. O arquivo oficial inclui Minecraft `1.21.1` entre as versões suportadas.

## 1. Papel e authority
Fresh Animations: Extensions é um bundle oficial de extensões visuais do ecossistema Fresh Animations. Ele amplia presentation/model resources; Minecraft continua authority de entidades, itens, AI, stats e gameplay.

## 2. Conteúdo confirmado da 1.8.1
A release agrega **Objects Add-on 2.1**, **Quivers Add-on 2.2**, **Emissive Add-on 1.5**, **Creeper Edit 2.1**, **Spiders Edit 2.1** e **Details Add-on 2.2.1**. O changelog também registra correção para villagers que não dormiam em algumas versões.

## 3. Stack visual físico
O perfil contém Fresh Animations `1.10.4`, EMF `3.3.5` e ETF `7.2.1`. As extensões são uma camada adicional sobre esse stack, não um sistema independente de gameplay.

## 4. Load order
Como o bundle cobre várias famílias de assets, ele deve ser ordenado conscientemente em relação a packs dedicados. Em paths coincidentes, maior prioridade vence; compats específicos podem precisar ficar acima do bundle.

## 5. Sobreposição
Creeper Edit pode disputar assets com Creepers Refreshed + Fresh Animations; Details/Spiders/Objects/Emissive podem competir com outros resource packs que alterem as mesmas entidades/objetos. A existência do bundle não significa que toda extensão tenha precedência desejada.

## 6. Client e reload
É conteúdo visual client-side. Resource reload/relog deve reconstruir os assets afetados sem alterar AI, items, entity state ou dados persistentes.

## 7. Riscos
1. Extensão genérica sobrescrever compat dedicado.
2. Duas extensões tocarem subconjuntos coincidentes.
3. EMF/ETF cache manter model/texture stale.
4. Mistura parcial de estilos por load order.
5. Update de Fresh Animations mudar assumptions internas do bundle.

## 8. Matriz de testes
- [ ] Objects e Quivers em situações representativas.
- [ ] Emissive effects em iluminação clara/escura.
- [ ] Creepers com o compat Refreshed ativo.
- [ ] Spiders e detalhes gerais de entidades.
- [ ] Villagers dormindo normalmente.
- [ ] Resource reload/relog sem model/texture quebrado.
- [ ] Confirmar que pack on/off não altera gameplay.

Nenhum teste foi marcado como aprovado.

## 9. Evidências e limite
CurseForge oficial confirma `FA+All_Extensions-v1.8.1.zip`, suporte a 1.21.1, os seis módulos incluídos e a correção de villagers. O catálogo não extrapola cobertura além desses recursos publicados.

> Boundary canônico: **as Extensions controlam somente apresentação dos assets que incluem; Minecraft/Fresh Animations base e demais mods mantêm suas authorities funcionais**.

## Auditoria incremental — 21/11/2026 — All Extensions 1.10/1.10.1 (Minecraft 1.21.1)

**Base física preservada:** `FA+All_Extensions-v1.8.1.zip` / versão `1.8.1`, recurso #38. O catálogo oficial [CurseForge — arquivos do projeto](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/all) inclui as releases intermediárias **1.9, 1.9.1 e 1.9.2**, mas as apresenta **exclusivamente para Minecraft 26.1–26.3**, não para 1.21.1. A [página exata da 1.9](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/8005143) declara expressamente **remoção do suporte pré-26.1**. Por isso **não projetar os assets dessa linha 26.x sobre o perfil 1.21.1** nem tratá-los como atualizações compatíveis omitidas.

### 1.10 — 31/10/2026, Release

[CurseForge file ID 9381532](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/9381532), **`FA-All_Extensions-v1.10.zip`**, lista explicitamente **Minecraft 1.21.1** entre versões suportadas. O changelog oficial relaciona as seis extensões integradas:

| Módulo | Versão na 1.10 | Delta informado |
|---|---|---|
| Details | 2.4 | Novos modelos/texturas de bebês de porcos, ovelhas, vacas, mooshrooms, donkey/mule; variantes de filhotes e muddy pigs; ajustes de villagers/zombie villagers bebês, armaduras, baús de lhamas/jumentos, modelos de lhamas/vacas; correções de modelos, z-fighting de sobrancelha/pupila de iron golem e UV dos chifres de vaca fria |
| Emissive | 1.7 | Efeitos para classic bat, zombie villager e drowned bebês, lobos e abelhas bebês zangados, piglin/zombified piglin e hoglin/zoglin bebês |
| Quivers | 2.3 | Migração de modelos ao formato FA 1.11 e correção de modelos quebrados |
| Creeper Edit | 2.2 | Migração ao formato FA 1.11 e correção de modelos quebrados |
| Spiders Edit | 2.3 | Migração ao formato FA 1.11 e correção de modelos quebrados |
| Objects | 2.1.3 | Atualização de `pack.mcmeta` |

O changelog é **multiversão**: a inclusão de uma novidade nessa lista não prova, isoladamente, que uma variante exclusiva de uma geração posterior do Minecraft (por exemplo, um mob ou textura ausente em 1.21.1) exista ou seja carregada no perfil 1.21.1. Atribuir uma textura específica à variante do jogo requer inspeção dos paths do ZIP e do jogo-alvo. As notas do autor afirmam adaptação de vários modelos ao **formato Fresh Animations 1.11**. Isso não comprova compatibilidade visual perfeita quando o bundle candidato 1.10 é combinado com o **Fresh Animations 1.10.4 registrado no perfil**; conferir os dois artefatos e EMF/ETF no mesmo staging.

### 1.10.1 — 31/10/2026, Release

[CurseForge file ID 9389506](https://www.curseforge.com/minecraft/texture-packs/fresh-animations-extensions/files/9389506), arquivo **`FA-All_Extensions-v1.10.1.zip`**, também inclui **Minecraft 1.21.1**. O autor mantém os cinco módulos Details 2.4, Objects 2.1.3, Quivers 2.3, Emissive 1.7, Creeper Edit 2.2; altera **Spiders Edit 2.3 → 2.3.1**, corrigindo **modelos de aranhas quebrados em conjunto com Fresh Animations 1.11**. Não confundir esta correção visual com mudança de AI/combate.

**Conclusão da auditoria de changelogs:** as duas publicações **compatíveis identificadas após 1.8.1**, 1.10 e 1.10.1, foram individualizadas com data, arquivo, suporte, componentes e mudanças do autor. A linha 1.9.x foi explicitamente excluída por compatibilidade, não ignorada. O estágio **documental das notas de release** está **concluído até 1.10.1**. **Não equivale a aprovação de atualização**: não foram baixados ou comparados os ZIPs 1.8.1/1.10/1.10.1, nem verificados `pack.mcmeta`, asset paths, hashes atuais, load order ou QA com FA 1.10.4/1.11.x, EMF 3.3.5, ETF 7.2.1 e overlays Refreshed. Sem alterar versão física, prefixo, nome ou diretório do dossier.

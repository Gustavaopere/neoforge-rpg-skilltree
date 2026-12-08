# BCLib: New Dawn — 21.0.32

## Estado documental vigente — 07/12/2026

- **Posição física histórica:** 066
- **JAR instalado (declaração do usuário):** `bclib-21.0.32.jar`
- **Versão publicada e declarada instalada:** `21.0.32` (Release); Minecraft 1.21.1 / NeoForge.
- **Catálogo oficial:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/all).
- **Categorias oficiais:** API and Library + Biomes + Utility & QoL + World Gen.
- **Proveniência:** atualização declarada pelo usuário em 07/12/2026; fontes de identificação e limites detalhados abaixo. Sem leitura de metadata/hash local nem teste de execução. Dependências documentais antigas não impedem registro.

## Auditoria incremental: 21.0.31 → 21.0.32

Release NeoForge 1.21.1 em 06/12/2026, projeto CF 1422283; file ID 10097875 e basename corroborados pela [listagem de modpack](https://modpacks.ch/modpacks/1829808/create-with-the-bros). Página individual CF inacessível; catálogo oficial confirma versão/loader. Evidência primária do delta: [comparação upstream 319ecb2…8867c54](https://github.com/Reijin2312/BCLib-New-Dawn/compare/319ecb2524fab2b4671e0d997d6483791e3c9b02...8867c543b1c23113cec2cea64087fbce4775e630) inclui mod_version 21.0.31→21.0.32, Minecraft 1.21.1, NeoForge 21.1.176 no build (não presumir mínimo de runtime). Commit 04f7057 atualiza formulário de bugs; 8867c54 adiciona opções wooden_furniture, wooden_utility_blocks e vanilla_wooden_utility_blocks (default true), para cadeiras/bancos e utilidades de madeira BetterEnd/BetterNether: filtra visibilidade criativa e receitas geradas, não remove registros de blocos. WoodenRecipeCompat prefere receitas de variantes efetivamente fornecidas por Woodworks/Quark (baús, estantes, escadas crimson/warped), removendo receitas BetterNether correspondentes após apply do RecipeManager; mantém variantes não sobrepostas. Fonte de código confirma intenção e implementação, não identidade byte-a-byte com JAR publicado. WorldWeaver #572 21.0.31 e WunderLib #573 21.0.10 no índice histórico; ranges novos não inspecionados. Testar creative tab, datapack reload, receitas com/sem Woodworks/Quark, saves existentes, consumidores BetterX, baús/portais e worldgen.

## Histórico documental preservado

> O conteúdo a seguir é o registro anterior à atualização de 07/12/2026, incluindo suas auditorias intermediárias. Valores antigos de versão/JAR, status e dependências não substituem o estado vigente acima. Nenhuma verificação de runtime é inferida.

## Registro anterior — BCLib: New Dawn — 21.0.31

## Propriedades vigentes — 01/12/2026

- **Mod:** BCLib: New Dawn
- **Arquivo JAR instalado (declarado):** `bclib-21.0.31.jar`
- **Versão instalada declarada:** `21.0.31` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #066 (preservada).
- **Categoria CurseForge / pasta:** API and Library + Biomes + Utility & QoL + World Gen.
- **Atualização/Status:** `21.0.29` → `21.0.31`.
- **Estado no pack:** instalação declarada pelo usuário; sem inspeção do JAR local.
- **Estado da pesquisa:** sequência publicada e deltas verificáveis identificados; limites binários e de QA registrados; não equivale a homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** WorldWeaver #572 21.0.31 e WunderLib #573 21.0.10 no índice; requisitos exatos da nova distribuição não verificados. BetterEnd/BetterNether consumidores; testar worldgen/registries, baús, portais e receitas.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/all
- **Procedência:** declaração do usuário, publicações oficiais e histórico Git; sem novo hash ou metadata física.

## Auditoria incremental e reconciliação

**21.0.30 — 22/11/2026, Release, NeoForge 1.21.1:** [CF 9750272](https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9750272): corrige limpeza incompleta de espaços de templates de estrutura, melhora compatibilidade com formatos de portais customizados, corrige crafting e drops de baús BetterX e estado residual do servidor integrado após sair do mundo; adiciona transferência automatizada de itens aos baús BetterX. Testar automação, drops, portais, templates e saída/reentrada de mundo.

**21.0.31 — 30/11/2026, Release, NeoForge 1.21.1:** [catálogo CurseForge](https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/all) e [Modrinth versão Ye6oLivk](https://modrinth.com/mod/bclib-neoforge/version/Ye6oLivk); JAR `bclib-21.0.31.jar`. O [commit upstream 319ecb2](https://github.com/Reijin2312/BCLib-New-Dawn/commit/319ecb2524fab2b4671e0d997d6483791e3c9b02) altera `mod_version` de 21.0.30 para 21.0.31 em Minecraft 1.21.1, remove registro e implementação de `WoodenChestRecipe` e override `data/minecraft/recipe/chest.json`, restaurando a receita vanilla; `ChunkGeneratorMixin` isola o contador de feature seeds por thread, inicializa antes de `applyBiomeDecoration` e remove no retorno. Não assumir preservação de receita custom de .30 após .31; testar receitas vanilla/BetterX/datapacks, automação, geração concorrente, determinismo e chunks antigos/novos. O source identifica NeoForge 21.1.176 no gradle.properties, não comprova range do manifesto. O file ID específico CF da .31 não foi recuperado; identidade pelo catálogo CF e versão/source upstream. Metadata e ABI binárias não inspecionadas.

## Histórico documental preservado

> Todo o material abaixo é histórico. Campos atuais, versões, status de instalação, recomendações de bloqueio, nomes de JAR e SHA antigos não prevalecem sobre as propriedades vigentes acima. Nenhum teste de Minecraft foi executado nesta sincronização.

# BCLib: New Dawn — 21.0.29 (versão instalada declarada em 22/11/2026)

> **Estado vigente — declaração do usuário de 22/11/2026:** `21.0.26` → **`21.0.29`**, NeoForge 1.21.1; JAR oficialmente publicado `bclib-21.0.29.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9511338)). Arquivo real local, SHA e metadata não relidos. Posição física histórica #066.

> **Auditoria:** Auditoria histórica cobre 21.0.27 (saplings com BehaviourSapling compostáveis), 21.0.28 (sincronização do anvil, VoxelShapes de plantas de parede, bounds de estruturas e arrays de random offsets) e 21.0.29 (corrige setas ausentes no anvil quando há múltiplas receitas com os mesmos ingredientes). Não atribuir a 21.0.29 mudanças da 21.0.28.

> **Dependências:** BCLib é base comum de BetterEnd/BetterNether; WorldWeaver e WunderLib possuem responsabilidades complementares. Requisitos exatos de consumidores devem ser conciliados com metadata do JAR distribuído.

> **Riscos:** Alterações em GUI/anvil, structures/worldgen e dados compartilhados BetterX; testar receitas concorrentes, mirrored/rotated structures, reload e antigos saves em cópia. Instalação declarada; não afirmar QA realizado.

> **Contexto histórico:** registros abaixo com “instalado”, “atual” ou “não instalado” anteriores a 22/11/2026 descrevem o snapshot de setembro ou auditorias antigas. Os campos vigentes e esta declaração prevalecem. Não foram realizados testes de runtime, save ou multiplayer.

---


> **Snapshot físico histórico — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#66**: `bclib-21.0.26.jar`, mod id `bclib`, runtime `21.0.26`, SHA-1 `06cc971fd149d7dae65c75792798b98be7439141`.

> **Reauditoria física histórica — 19/09/2026.** JAR top-level reconfirmado na modlist física atual: `bclib-21.0.26.jar`, versão `21.0.26`. Paridade Notion → GitHub revalidada; URL da própria página Notion removida.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na origem:** Integrado ao Github
- **Autoridade física usada:** `modlist(1).txt` — 586 mods top-level
- **Auditoria de migração Notion → GitHub:** 2026-09-19

## Propriedades do banco

- **Mod:** BCLib: New Dawn
- **Arquivo JAR instalado (declarado):** `bclib-21.0.29.jar` ([CurseForge](https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9511338)), sem leitura do arquivo local.
- **Versão instalada declarada:** `21.0.29` (anterior `21.0.26`, NeoForge/Minecraft 1.21.1); metadata novo não lido.
- **Estado no pack:** `21.0.29` declarada instalada pelo usuário, como autoridade do inventário documental; JAR local e QA não verificados.
- **Estado da pesquisa:** alvo/JAR e cadeia histórica conferidos conforme seção vigente; lacunas específicas indicadas sem certificação indevida.
- **Decisão:** Sem decisão
- **Categoria:** Biblioteca, Worldgen
- **Função:** Biblioteca foundation do ecossistema BetterX/New Dawn para registries, worldgen, materiais/blocos e compatibilidades compartilhadas de BetterEnd/BetterNether.
- **Dependências:** BCLib é base comum de BetterEnd/BetterNether; WorldWeaver e WunderLib possuem responsabilidades complementares. Requisitos exatos de consumidores devem ser conciliados com metadata do JAR distribuído.
- **Sobreposição:** Biblioteca de worldgen/infraestrutura; não é substituível automaticamente por Biolith, TerraBlender ou outras APIs.
- **Compatibilidade/Riscos:** Alterações em GUI/anvil, structures/worldgen e dados compartilhados BetterX; testar receitas concorrentes, mirrored/rotated structures, reload e antigos saves em cópia. Instalação declarada; não afirmar QA realizado.
- **Observações:** 21.0.26 adiciona suporte reutilizável a Chiseled Bookshelf para custom wood sets; 21.0.25 documenta compat OBE para BetterX chests e Voxy/distant-terrain.
- **Procedência:** modlist.txt física atual de 11/09/2026 + CurseForge/changelog oficial BCLib: New Dawn 21.0.26 + BetterEnd 21.0.34 e BetterNether 21.0.26 físicos e fontes já auditadas. Reconciliação final: JAR/runtime permanecem exatamente `bclib-21.0.26.jar` / `21.0.26`; sem divergência física.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9511338
- **Atualização/Status:** 22/11/2026 — `21.0.26` → `21.0.29` por declaração de instalação. Auditoria histórica cobre 21.0.27 (saplings com BehaviourSapling compostáveis), 21.0.28 (sincronização do anvil, VoxelShapes de plantas de parede, bounds de estruturas e arrays de random offsets) e 21.0.29 (corrige setas ausentes no anvil quando há múltiplas receitas com os mesmos ingredientes). Não atribuir a 21.0.29 mudanças da 21.0.28.
- **Histórico da decisão:** Sem decisão formal. Em 08/09/2026, a auditoria confirmou BCLib: New Dawn 21.0.26 como foundation do stack BetterX e registrou BetterEnd/BetterNether como consumidores físicos. Em 09/09/2026, as três versões foram revalidadas no snapshot atual, sem converter dependência estrutural em decisão curatorial.
- **Data da última decisão:** não definida

# Dossiê operacional — padrão Alex's Mobs

> ✅ Versão física confirmada: `bclib-21.0.26.jar`, mod id `bclib`, runtime `21.0.26`, NeoForge 1.21.1. O pack também possui BetterEnd `21.0.34` e BetterNether `21.0.26`, consumidores diretos do stack BetterX/New Dawn.

## 1. Papel e autoridade
BCLib: New Dawn é a biblioteca compartilhada mantida para o ecossistema **BetterX/New Dawn**. Centraliza utilidades de registro, worldgen, blocos/materiais e infraestrutura usada por BetterEnd/BetterNether. Não é um worldgen provider independente que deva ser configurado como dimensão separada.

BetterEnd/BetterNether continuam authority do conteúdo e geração das respectivas dimensões; BCLib fornece as fundações compartilhadas.

## 2. Worldgen e registries
Como biblioteca de mods de dimensão, BCLib participa de lifecycle de registries/worldgen e de dados consumidos por BetterX. Integrações devem:
- preservar IDs/holders do provider;
- respeitar datapack/registry reload;
- não copiar biome/feature placement para um segundo pipeline;
- resolver referências depois do bootstrap apropriado, não em static init prematuro.

## 3. Materiais/blocos compartilhados
A linha 21.0.26 adicionou suporte reutilizável a **Chiseled Bookshelf para custom wood material sets**. Isso mostra que BCLib fornece componentes de bloco/material compartilhados para consumidores. O conteúdo final continua pertencendo ao mod que registra o material/bloco concreto.

## 4. Compatibilidade de block entities
O changelog 21.0.25 registra compatibilidade com **Optimised Block Entities** para chests BetterX. Para o pack, isso implica que block-entity behavior/render otimizado deve ser testado como integração do stack, sem criar mixin paralelo que bypassa BCLib/BetterX.

## 5. Fog e render de dimensão
A mesma linha documenta compatibilidade com **Voxy**, incluindo desativação do custom fog renderer quando necessário, e melhorias com distant-terrain renderers. Fog/render é apresentação client-side; não deve alterar biome/worldgen server-side.

## 6. BetterEnd e BetterNether no pack
Presenças físicas:
- BetterEnd 21.0.34;
- BetterNether 21.0.26.

BCLib 21.0.26 deve permanecer enquanto consumidores exigirem a API. A existência de outras libs como TerraBlender/Biolith não prova substituibilidade.

## 7. Client/server
- registry/worldgen/block state são server/common;
- fog/model/render compatibility é cliente;
- uma classe de renderer não pode vazar para dedicated server;
- mudanças de datapack precisam sincronizar worldgen/registry state sem depender de cache visual.

## 8. Lifecycle
Pontos críticos:
- server bootstrap de dimensions/registries;
- datapack reload;
- world create/load;
- chunk generation/load/unload;
- dimension travel;
- resource reload de assets;
- block entity load/unload;
- ativação de renderers de distância.

Worldgen já materializado não deve ser “regerado” por reload ou por bridge de compat.

## 9. Riscos
1. Registry/holder stale após datapack reload.
2. Dois frameworks de worldgen tentando registrar o mesmo conteúdo.
3. Client fog renderer conflitando com Voxy/distant terrain/shaders.
4. Block entity compat alterando tick/render duas vezes.
5. Remover BCLib por aparente redundância e quebrar BetterEnd/BetterNether.
6. Version drift entre BCLib e consumers BetterX.

## 10. Matriz de testes
1. Criar/carregar mundo com BetterEnd/BetterNether.
2. Dedicated server boot e dimension travel.
3. Datapack reload sem registry error.
4. Geração de chunks novos após reload sem duplicação de features.
5. Chests/BE BetterX com otimizações presentes.
6. Voxy/distant terrain/custom fog em cliente, se providers estiverem presentes.
7. Resource reload sem renderer/model stale.

## 11. Evidência
- modlist física atual: BCLib 21.0.26, BetterEnd 21.0.34, BetterNether 21.0.26;
- CurseForge oficial BCLib: New Dawn 21.0.26;
- changelog 21.0.26: Chiseled Bookshelf reutilizável para custom wood sets;
- changelog 21.0.25: OBE/BetterX chests, Voxy e distant-terrain compatibility.

> 🌍 BCLib é foundation do BetterX, não uma terceira dimensão/worldgen authority. O dossiê registra os contratos que importam para integração e troubleshooting.

## Atualização de catálogo — 22/10/2026

> **Autoridade física preservada.** Esta revisão registra apenas o estado upstream solicitado; nenhum JAR, filename físico, posição da modlist, configuração ou save foi alterado.

- **Projeto solicitado:** BCLib: New Dawn
- **Último candidato 1.21.1 / NeoForge localizado:** **21.0.28 (NeoForge 1.21.1)**
- **Estado:** **CANDIDATO COORDENADO NEW DAWN**
- **Gate de promoção:** Testar em conjunto com WorldWeaver, BetterNether, BetterEnd e WunderLib; preservar mundo existente e validar registries/worldgen/restart antes de promoção.
- **Fonte primária do dossier reconsultada:** https://www.curseforge.com/minecraft/mc-mods/bclib-new-dawn

## Revisão cumulativa auditada — 22/10/2026 — lote 01–10
**Autoridade física:** BCLib: New Dawn 21.0.26 (arquivo bclib-21.0.26.jar). **Releases NeoForge 1.21.1 após o instalado:** 21.0.27 (14/10) → 21.0.28 (19/10). O projeto source investigado é o fork oficial do port **Reijin2312/BCLib-New-Dawn**, não BCLib original de outra plataforma. Os commits são evidência do **source**, não autenticação byte-a-byte do JAR distribuído.

| Release | Evidência source da linha de versão | Alteração com impacto |
|---|---|---|
| **21.0.27** | Commit de configuração/versionamento **5000ccb76ef44840e9d96a8a04901e5ab4884348** fixa mod_version=21.0.27; commit de funcionalidade **feca624a11cc36be446b95bdd83e3f25ba9feffe** em FeatureSaplingBlock. | **FeatureSaplingBlock passa a implementar BehaviourSapling (compostagem de saplings custom)**. Ajustes de metadata de publicação e lista de módulos incluídos Wover, incluindo wover-pottable-api; há necessidade de comparar dependências efetivamente empacotadas com consumidores. Não transformar alteração de Gradle automaticamente em mudança de gameplay. |
| **21.0.28** | Commit **19f4af12161afbc3214fa3cceee01da254917aaa** fixa mod_version=21.0.28 e backporta “upstream generation and anvil fixes”. | BaseWallPlantBlock admite VoxelShapes parametrizadas; WallMushroomBlock usa SoundType.FUNGUS; **AnvilMenuMixin introduz flag sincronizada de recipe ativa, separa avaliação server/client** (evita estado stale); **MHelper.getOffsets e StructureErode usam cópias de arrays antes do shuffle**, evitando mutação global; StructureHelper usa bounding box nativa transformada por mirror/rotation. Acrescenta es_ar e es_mx no source. |

**Riscos novos:** compatibilidade de worldgen/estrutura quando bounds e random offsets mudam; receitas custom de anvil com clientes simultâneos; validadores e templates de saplings/materials; interoperabilidade BCLib, WorldWeaver, WunderLib, BetterEnd e BetterNether. Priorizar geração de chunks inéditos e loading de chunks antigos, structures rotacionadas/refletidas, anvil recipe swap com latência, compostagem e packets; backup de mundo antes de qualquer substituição. Compatibilidade de classes/registries e JarJar do artefato publicado **não foram inspecionadas**. Não atualizar uma única biblioteca isolada do conjunto BetterX.

Fontes primárias pinadas: https://github.com/Reijin2312/BCLib-New-Dawn/commit/5000ccb76ef44840e9d96a8a04901e5ab4884348 ; https://github.com/Reijin2312/BCLib-New-Dawn/commit/feca624a11cc36be446b95bdd83e3f25ba9feffe ; https://github.com/Reijin2312/BCLib-New-Dawn/commit/19f4af12161afbc3214fa3cceee01da254917aaa ; https://www.curseforge.com/minecraft/mc-mods/bclib-new-dawn/files/all?version=1.21.1.

## Auditoria complementar BCLib 21.0.29 — 17/11/2026 (somente upstream)

Instalado no snapshot #066: bclib-21.0.26.jar. As releases 21.0.27 e 21.0.28 já foram auditadas na revisão 22/10 (saplings compostáveis, recipe anvil/client-server, geração de estruturas e random offsets). O arquivo oficial seguinte para NeoForge Minecraft 1.21.1 é bclib-21.0.29.jar, de 08/11/2026: https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9511338 .

Delta isolado do changelog 21.0.29: corrige setas ausentes no anvil ao haver múltiplas receitas usando os mesmos ingredientes. É relevante para seleção de receitas/GUI com BetterX e outros mods; não há nova mecânica de mundo/bioma anunciada nesta release. Testar recipes concorrentes de anvil, mudança de saída, datapack reload, coexistência com BetterEnd/BetterNether/WorldWeaver e integridade de inventário. Documentação completa 21.0.26→21.0.29; atualização física/QA pendentes e v21.0.26 preservada no dossier.


## Sincronização documental de 22/11/2026 — BCLib: New Dawn 21.0.29

**Estado atual declarado:** `21.0.26` → `21.0.29`; arquivo oficial `bclib-21.0.29.jar` (NeoForge 1.21.1), https://www.curseforge.com/minecraft/mc-mods/bclib-neoforge/files/9511338. Posição original #066. Nenhum novo JAR, hash ou metadata do PC foi consultado.

**Versões auditadas / lacunas:** Auditoria histórica cobre 21.0.27 (saplings com BehaviourSapling compostáveis), 21.0.28 (sincronização do anvil, VoxelShapes de plantas de parede, bounds de estruturas e arrays de random offsets) e 21.0.29 (corrige setas ausentes no anvil quando há múltiplas receitas com os mesmos ingredientes). Não atribuir a 21.0.29 mudanças da 21.0.28.

**Dependências aguardando sincronização e testes:** BCLib é base comum de BetterEnd/BetterNether; WorldWeaver e WunderLib possuem responsabilidades complementares. Requisitos exatos de consumidores devem ser conciliados com metadata do JAR distribuído. Divergências em outros dossiers ainda não atualizados são pendências documentais, não bloqueio automático nem prova de compatibilidade.

**Riscos e limites:** Alterações em GUI/anvil, structures/worldgen e dados compartilhados BetterX; testar receitas concorrentes, mirrored/rotated structures, reload e antigos saves em cópia. Instalação declarada; não afirmar QA realizado.

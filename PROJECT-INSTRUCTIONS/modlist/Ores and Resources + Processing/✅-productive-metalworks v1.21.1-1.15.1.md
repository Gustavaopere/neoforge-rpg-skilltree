# Productive Metalworks

## Propriedades do registro

- **Mod:** Productive Metalworks
- **Arquivo JAR:** productivemetalworks-1.21.1-1.15.1.jar
- **Versão 1.21.1:** 1.21.1-1.15.1
- **Categoria:** Metalurgia, Tecnologia, Automação
- **Decisão:** Manter
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/productive-metalworks
- **Função:** Sistema de fundição/casting com foundry multiblock, metais líquidos e processamento de metais em escala industrial.
- **Dependências:** NeoForge 1.21.1. JAR embute Productive Lib 0.2.0, Flywheel 1.0.4-30 e Ponder 1.0.81 sob o host.
- **Compatibilidade/Riscos:** Foundry/casting com sobreposição parcial a outras metalurgias. Riscos: recipe/API drift, dupes, capability invalidation, chunk/multiblock lifecycle, FE/fuel balance, block-render regression.
- **Sobreposição:** Sobreposição funcional parcial com TFMG e outras rotas; não há equivalência integral.
- **Observações:** Runtime 1.21.1-1.15.1, Release 02/08/2026. Delta exato: fix de crash ao renderizar na foundry/casting table blocos que não podem ser renderizados sem level.
- **Procedência:** modlist(1).txt física reconferida em 25/09/2026 + CurseForge oficial Productive Metalworks 1.15.1 + hierarquia embedded.
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 25/09/2026 — Productive Metalworks 1.21.1-1.15.1/JAR físico reconfirmado; decisão curatorial de 29/11/2026: Manter como provider do Blacksmith.
- **Histórico da decisão:** 29/11/2026 — manter como provider metalúrgico do Blacksmith, com integração nativa prevista.
- **Data da última decisão:** 2026-11-29

> **Autoridade física atual — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #458: JAR `productivemetalworks-1.21.1-1.15.1.jar`, mod id `productivemetalworks`, runtime `1.21.1-1.15.1`, SHA-1 `56fb61c28d5a1d053ae26abb3042bbfd75110c79`.

<callout icon="🔎" color="orange_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `productivemetalworks-1.21.1-1.15.1.jar`, mod id `productivemetalworks`, versão `1.21.1-1.15.1`, NeoForge 1.21.1. Productive Metalworks fornece foundry multiblock, metais líquidos, melting, casting e alloying. O provider permanece por decisão curatorial para fundição e casting do Blacksmith.
</callout>
## 1. Identidade e papel
- **Mod:** Productive Metalworks.
- **JAR:** `productivemetalworks-1.21.1-1.15.1.jar`.
- **Mod id:** `productivemetalworks`.
- **Runtime:** `1.21.1-1.15.1`.
- **Loader/jogo:** NeoForge 1.21.1.
- **Ambiente:** Client & Server.
- **Licença:** All Rights Reserved.
- **Papel:** foundry/smeltery multiblock para fundir, armazenar e moldar metais líquidos.
- **Decisão:** Manter.
## 2. Papel no Blacksmith
O projeto utiliza receitas nativas do provider e integração NeoForge/DataGen para peças modulares, conforme o plano 11.16; não exige addon de scripting.
## 3. Foundry multiblock
O projeto adiciona uma foundry configurável construída com componentes como bricks, tanks, drains e windows. A estrutura pode variar em tamanho/layout e possui opções visuais de cores.
Testar formação, invalidação ao remover bloco, reconstrução e persistência após chunk unload/reload.
## 4. Melting e metais líquidos
Inputs metálicos podem ser derretidos em fluidos/molten metals. A foundry pode processar múltiplos materiais e o projeto se posiciona como processamento eficiente/industrial.
Ownership de recipe e quantidade permanece no provider/datapack. Não assumir equivalência 1:1 com TFC/Create Metallurgy sem recipe audit.
## 5. Casting
Molten metal pode ser convertido em ingots, blocks e outros itens por casting tables/basins/casts conforme recipes. A lineage inclui correções para capability invalidation, fluid containers e extração de casts durante operação.
Esses pontos são regression gates para automação e inventários externos.
## 6. Alloying
A linha suporta ligas a partir de múltiplos molten fluids. Releases anteriores corrigiram velocidade de alloying e duplicações específicas. O teste precisa verificar proporção, consumo e output, inclusive com receitas próprias do Blacksmith.
## 7. Tanks, transferência e upgrades
A lineage 1.13.x registra mudanças de tank column fill, transfer rate, tank tick config e speed upgrades afetando alloying. Isso demonstra que throughput/config fazem parte do sistema operacional.
Não inventar valores locais: configs da instância não foram lidos.
## 8. Energia FE e aquecimento
A linha adicionou powered heating coils e foundry capacitors para FE. Esse caminho pode cruzar Create/energia do pack, mas não transforma Productive Metalworks em sistema elétrico geral.
Testar energia recebida, aquecimento, falta de energia e transição entre fuels/energia quando aplicável.
## 9. Create e JEI
A lineage registra suporte a Create e visualização de entity melting no JEI. Além disso, o JAR físico embute Flywheel 1.0.4-30 e Ponder 1.0.81+mc1.21.1.
A compatibilidade com Create não implica equivalência entre todas as rotas metalúrgicas.
## 10. Productive Lib embedded
O JAR embute `productivelib-1.21.1-0.2.0.jar`; não há Productive Lib top-level na modlist atual. Esse artefato permanece sob o host e não recebe ordinal/página própria.
Também estão embedded Flywheel e Ponder. Atualização isolada desses jars internos não deve ser feita sem suporte do host.
## 11. Release 1.15.1
A release física 1.15.1 é a atual para Minecraft 1.21.1 e foi publicada em 02/08/2026.
Delta exato: **corrige crash ao renderizar, na foundry ou casting table, blocos que não conseguem ser renderizados sem um level**.
Regression gate: recipes/casts que referenciem block rendering não devem reproduzir esse crash.
## 12. Histórico de dupes e lifecycle
A lineage inclui correções para:
- item removido duas vezes ao destruir bloco;
- `foundryCoolingModifier` dupe;
- Menril dupe;
- slots após chunk reload;
- client lag com itens não derretíveis;
- dedicated server crash.
Essas notas justificam testes específicos de save/reload, break/rebuild e automação, sem afirmar que os bugs continuam presentes.
## 13. Sobreposição metalúrgica
O perfil-alvo possui TFMG e outras rotas. Productive Metalworks oferece foundry/casting próprio e não contém o sistema completo de ferramentas/armas de Tinkers Construct.
Curadoria deve comparar recipes, ligas, fuels, automação e estética feature-by-feature. A decisão Manter decorre de sua função no Blacksmith.
## 14. Client/server e multiplayer
Recipes, inventories, molten fluids, energy e multiblock state precisam ser server-authoritative. Clientes devem receber render/JEI sem controlar resultado funcional.
Testar dois players interagindo, chunk boundaries, reconnect e restart.
## 15. Riscos
1. Remoção comprometeria a integração planejada do Blacksmith.
2. Recipe overlap com Create Metallurgy/TFMG.
3. Dupes/regressões de casting/alloying/inventory.
4. Capability invalidation em tables/basins.
5. Chunk reload/multiblock state.
6. Render de blocks sem level — fix específico 1.15.1.
7. FE/fuel balance e throughput.
8. Embedded libraries confundidas com top-level.
9. Receitas próprias divergindo dos serializers após update.
## 16. Matriz de testes
- [ ] Dedicated server e cliente iniciam com PMW 1.15.1.
- [ ] Foundry forma, invalida e reforma corretamente.
- [ ] Melting consome input uma vez e gera volume esperado.
- [ ] Item/block casting consome fluido/cast corretamente.
- [ ] Alloying respeita proporções e speed upgrades.
- [ ] Chunk unload/reload preserva slots, tanks e multiblock state.
- [ ] Break/rebuild não reproduz double-removal/dupe históricos.
- [ ] Powered heating/FE, se usado, mantém balanço correto.
- [ ] JEI e receitas próprias convergem ao state server-side.
- [ ] Block rendering em foundry/casting table não reproduz crash corrigido da 1.15.1.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 17. Evidências e limites
- Modlist física: PMW 1.15.1; embedded Flywheel, Ponder e Productive Lib.
- CurseForge oficial: project 1184570, Release NeoForge 1.21.1 1.15.1 de 02/08/2026, Client & Server.
- Changelog 1.15.1 e lineage anterior para multiblock/casting/alloying/capability/dupe/lifecycle.
- **Limite:** configs e recipes locais efetivos não foram enumerados; sobreposição com outras metalurgias não foi convertida em incompatibilidade sem evidência.

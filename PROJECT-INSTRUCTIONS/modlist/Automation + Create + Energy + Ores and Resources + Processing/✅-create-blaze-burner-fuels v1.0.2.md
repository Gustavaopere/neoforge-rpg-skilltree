# Create: Blaze Burner Fuels — 1.0.2

## Propriedades vigentes — 01/12/2026

- **Mod:** Create: Blaze Burner Fuels
- **Arquivo JAR instalado (declarado):** `create_blaze_burner_fuels-1.0.2-neoforge-1.21.1.jar`
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `1.0.2` — Release.
- **Categoria CurseForge / pasta:** Automation + Create + Energy + Ores and Resources + Processing
- **Ordem física histórica:** #135 (preservada).
- **Estado no pack:** versão confirmada pela declaração do usuário; sem leitura do binário local.
- **Estado da pesquisa:** cadeia de publicações e deltas oficiais documentados; metadata e QA pendentes.
- **Fonte:** [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-blaze-burner-fuels/files/all).
- **Dependências / compatibilidade / riscos:** Create 6.0.10 documentado; nenhum requisito novo publicado. Não revalidada faixa do manifesto.
- **Atualização/Status:** Revalidação sem mudança de versão. Sem homologação em jogo.
- **Procedência:** declaração do usuário e publicação oficial; JAR local, hash e metadata novos não inspecionados.

## Auditoria incremental

Revalidação 01/12/2026: catálogo oficial mostra 1.0.2 de 11/01/2026 como publicação mais recente para 1.21.1 NeoForge; sem release posterior identificada. Mantém a remoção de log recycling para evitar conflito com sawing do Create, já auditada abaixo. Nenhum bump artificial. QA de combustíveis, tags, superheat e economia permanece pendente.

## Histórico documental preservado

> Todo conteúdo abaixo antecede 01/12/2026; versões, hashes, presença de providers e gates de promoção referem-se aos snapshots anteriores. Prevalecem os metadados vigentes e deltas acima; não atribuir comportamentos históricos revogados à versão atual.


> **Autoridade física atual — 23/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#135**: JAR `create_blaze_burner_fuels-1.0.2-neoforge-1.21.1.jar`, mod id `create_blaze_burner_fuels`, runtime `1.0.2`, SHA-1 `9f055fedf963a6c352c655cb6d58b720b08256b2`.

## Propriedades do registro

- **Mod:** Create: Blaze Burner Fuels
- **Arquivo JAR:** create_blaze_burner_fuels-1.0.2-neoforge-1.21.1.jar
- **Versão 1.21.1:** 1.0.2
- **Categoria:** Tecnologia, Automação
- **Função:** Adiciona combustíveis alternativos para Blaze Burners, como pellets, coke, peat, briquetes e outras rotas de aquecimento/superheating.
- **Dependências:** Create 6.0.10 físico. O addon estende combustíveis do Blaze Burner/Steam Boiler; não substitui lava/coal nem cria uma segunda autoridade de heat state.
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Compatibilidade/Riscos:** Riscos: fuel-time imbalance, superheat concedido indevidamente, recipe/tag loops, fuel duplication, boiler throughput inflation e overlap com outras cadeias de coke/peat. Burn times publicados são provider data e não devem ser recalculados por outro mod.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/create-blaze-burner-fuels
- **Procedência:** modlist.txt física atual de 16/09/2026 + runtime `create_blaze_burner_fuels` 1.0.2 + CurseForge/Modrinth oficiais 1.0.2 revalidados em 20/09/2026.
- **Observações:** JAR físico `create_blaze_burner_fuels-1.0.2-neoforge-1.21.1.jar`, mod id `create_blaze_burner_fuels`, runtime 1.0.2. Release NeoForge 1.21.1 de 11/01/2026, Client & Server. 1.0.2 remove log recycling para evitar conflito com recipes de sawing do Create.
- **Atualização/Status:** REVALIDADO EM 20/09/2026 — lote físico #134: create_blaze_burner_fuels-1.0.2-neoforge-1.21.1.jar / 1.0.2 confirmados; fuel/superheat authority preservada e remoção upstream de log recycling conflitante com Create sawing permanece regression gate.
- **Decisão:** Sem decisão
- **Sobreposição:** Amplia especificamente combustível de Blaze Burner/boiler. Cadeias de coke/peat de outros mods podem fornecer materiais semelhantes, mas a aceitação/tempo deste addon continua sendo sua superfície própria.

> 🔥 **ESCOPO CANÔNICO.** Runtime físico 1.0.2. Blaze Burner Fuels amplia a lista/economia de combustíveis reconhecidos por Blaze Burners e, por consequência, opções de alimentação de Steam Boilers Create.

## 1. Authority de heat
Create continua owner dos estados de Blaze Burner e da exigência de heated/superheated recipes. O addon define quais combustíveis adicionais alimentam esses estados e por quanto tempo. Não deve existir uma segunda máquina de heat paralela.
## 2. Combustíveis próprios publicados
O catálogo oficial inclui, entre outros:
- Kindling Sticks — 400 ticks;
- Wood Pellets — 600;
- Fiery Coal e Fiery Charcoal — 4800;
- Coal/Charcoal Briquettes — 1000;
- Blazing Rocks — 3600;
- Coal Coke — 2400;
- Refined Coal Coke — 3200;
- Peat e Peat Briquettes, com briquette a 3200;
- Dung Brick — 800;
- Blaze Core — 8200;
- Superheated Blaze Core — 8200 e capacidade de superheating.
Wood Dust, Compost, Inactive Blaze Core e materiais associados compõem as cadeias de produção. Esses valores são dados publicados do provider; integrations não devem duplicá-los em lógica própria.
## 3. Blocos e vanilla fuels
O projeto também publica Stick Bundle, Makeshift Trapdoor e família de Peat Bricks. Entre fuels vanilla adicionais estão Hay Bale, Wheat, Gunpowder, Blaze Powder, Fire Charge, Paper e várias formas de books, com burn times próprios.
O Dung Brick possui interação de arremesso/easter egg; isso é conteúdo secundário e não deve ser confundido com fuel processing.
## 4. Superheating e balanceamento
Superheated Blaze Core é a superfície mais sensível: conceder superheating altera recipes avançadas Create. Qualquer datapack/KubeJS que também mexa na mesma fuel tag deve evitar conceder superheat duas vezes ou tornar um combustível barato equivalente ao caminho de progressão pretendido.
## 5. Steam Boiler economy
O projeto se posiciona como alternativa renovável/variada para construção de boilers, sem eliminar lava/coal. O impacto real depende do custo das rotas de coke, peat, pellets e cores no pack. TFMG e outros mods industriais podem fornecer materiais nominalmente semelhantes; validar item/tag exato antes de assumir interoperabilidade.
## 6. Data, recipes e reload
Fuel acceptance e crafting recipes devem ser tratados como data/provider state. Após `/reload`, viewer, burner e recipes precisam convergir. Não manter cache de burn time de item que deixou de ser aceito.
A release **1.0.2** removeu explicitamente **log recycling** para evitar conflito com recipes de sawing do próprio Create. Esse delta é um regression gate de recipe coexistence: não reintroduzir a rota removida por KubeJS/datapack sem revisar o conflito que motivou a remoção upstream.
## 7. Client/server e multiplayer
Flame animation/HUD são feedback; consumo de combustível, remaining burn time e superheat são server-authoritative. Inserções simultâneas por automação devem consumir exatamente o stack esperado.
## 8. Riscos
1. Fuel barato recebe tempo excessivo e quebra economia.
2. Superheat é concedido por item/tag incorreto.
3. Duas integrações registram o mesmo combustível com valores divergentes.
4. Automação consome/duplica fuel sob lag.
5. Boiler throughput aumenta além do balance esperado.
6. `/reload` deixa burn-time stale.
7. Coke/peat de outro provider é aceito por tag ampla sem intenção.
8. Log recycling removido na 1.0.2 é reintroduzido e volta a conflitar com sawing recipes do Create.
## 9. Matriz de testes
- [ ] Dedicated server inicia com 1.0.2 + Create 6.0.10.
- [ ] Amostra de pellets/briquettes/coke respeita burn times publicados.
- [ ] Blaze Core dura conforme provider e não superaquece indevidamente.
- [ ] Superheated Blaze Core produz superheat e somente ele/itens autorizados o fazem.
- [ ] Automação insere combustível sem dupe/loss.
- [ ] Boiler mantém consumo proporcional sob carga.
- [ ] `/reload` atualiza fuel/recipe state de forma idempotente.
- [ ] Tags de coke/peat não capturam itens semanticamente errados.
Nenhum teste foi marcado como aprovado.
## 10. Evidências e limite
A página oficial 1.0.2 sustenta a lista de fuels, burn times e blocos acima e o changelog confirma a remoção de log recycling para evitar conflito com Create sawing recipes. Esta ficha não afirma que materiais homônimos de outros mods sejam automaticamente intercambiáveis; essa equivalência depende de registry/tag runtime.

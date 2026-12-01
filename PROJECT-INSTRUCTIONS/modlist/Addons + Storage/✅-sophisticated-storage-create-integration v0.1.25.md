# Sophisticated Storage Create Integration — 0.1.25

## Propriedades vigentes — 01/12/2026

- **Mod:** Sophisticated Storage Create Integration
- **Arquivo JAR instalado (declarado):** `sophisticatedstoragecreateintegration-1.21.1-0.1.25.260.jar`.
- **Versão instalada declarada:** `0.1.25` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #520 (preservada).
- **Categoria CurseForge / pasta:** Addons + Storage.
- **Atualização/Status:** `0.1.23` → `0.1.25`.
- **Estado no pack:** instalação declarada pelo usuário; JAR local e metadata não reinspecionados.
- **Estado da pesquisa:** publicações e deltas verificáveis documentados, limitações de origem e granularidade explicitadas abaixo; sem homologação de runtime.
- **Dependências / Compatibilidade/Riscos:** Source pin 3036eda4: ss_version=[1.21.1-1.6.23,1.21.2), sc_version=[1.21.1-1.5.44,1.21.2), Create build 6.0.7-159, NeoForge >=21.1.229. #519 Storage agora registra 1.6.24 (item 47, 01/12/2026, 20:08), acima do mínimo source 1.6.23. **Pendência documental encerrada**; compatibilidade binária e QA pendentes. #518 Core 1.5.44 coincide numericamente, #116 Create 6.0.10 acima do alvo. Não inferir requisito direto de Core além da evidência source.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration/files/9895343
- **Procedência:** declaração do usuário, fontes oficiais e evidências qualificadas abaixo; sem novo hash de instalação.

## Auditoria incremental e contrato vigente

**0.1.24.252**, 25/11, Release: corrige linked storage em contraptions que não recolhia itens, identificado por [commit 682c7e8](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/commit/682c7e894fb959201060518447346fbe7e43a9cc) e catálogo CF. **0.1.25.260**, 29/11, Release: adiciona tanques de armazenamento às contraptions do Create, [commit 3036eda](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/commit/3036eda4f4a8bef96829b68d427ea06bfab6aee7) e ficha oficial CF 9895343. [Gradle properties pinadas](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/blob/3036eda4f4a8bef96829b68d427ea06bfab6aee7/gradle.properties) confirmam nova faixa Storage e Core; não inventar manifesto expandido do binário. Preservar distinction versão runtime 0.1.25 documentada versus número de build .260 no JAR; runtime não relido. QA de conservação de itens/fluidos, linked groups, tanks em movimento, upgrades, assemble/destruction, reload e restart; não presumir capacidades universais. Pendência Storage encerrada documentalmente em 01/12/2026 (Storage 1.6.24); compatibilidade em runtime não certificada.

## Histórico documental preservado

> O material abaixo representa snapshots e auditorias anteriores. Afirmações de instalação, status, dependências, mecânicas e gates antigos são históricas; prevalecem as propriedades e alterações vigentes acima. Não equivale a QA da versão nova.

# Sophisticated Storage Create Integration — 0.1.23

## Propriedades vigentes — 27/11/2026

- **Mod:** Sophisticated Storage Create Integration
- **Arquivo JAR instalado (declarado):** `sophisticatedstoragecreateintegration-1.21.1-0.1.23.246.jar`
- **Versão instalada declarada (Minecraft 1.21.1 / NeoForge):** `0.1.23` — Release.
- **Categoria CurseForge / pasta:** Addons + Storage
- **Ordem física histórica:** #520 (preservada).
- **Estado da pesquisa:** atualização documental baseada nas publicações e histórico auditado; metadata interna e runtime não inspecionados.
- **Estado no pack:** instalação declarada pelo usuário em 27/11/2026; não constitui leitura do JAR físico nem aprovação de QA.
- **Fonte:** [arquivo/catálogo oficial CurseForge](https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration/files/9151604).
- **Dependências / compatibilidade / riscos:** Mínimos source: Storage 1.6.3, Create 6.0.7, NeoForge 21.1.229. Core 1.5.8 é referência de build, não mínimo direto demonstrado. Storage 1.5.91 e Core 1.5.1 são históricos, pendentes de reconciliação. QA de grupos vinculados, contraptions e inventários pendente.
- **Atualização/Status:** `0.1.21` → `0.1.23`; dependências pendentes serão reconciliadas separadamente.
- **Procedência:** declaração do usuário + publicação oficial para o alvo; sem inferência de hash ou metadata binária.

## Auditoria incremental das versões

0.1.22.238 (05/10): auditoria anterior preservada. 0.1.23.246 (12/10): grupos de armazenamento vinculados compartilhados entre Backpacks e Storage. [Source](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/blob/909b0dd1d9a8585d57a71c279f83ec8c378d2091/gradle.properties) declara mod_version 0.1.23; .246 é sufixo do build, não versão runtime confirmada por inspeção.

## Histórico documental preservado

> O conteúdo a seguir antecede 27/11/2026. Expressões como “atual”, “físico”, “pendente”, versões de dependências, hashes e decisões de promoção dizem respeito à data do respectivo snapshot. Para versão instalada declarada prevalecem as propriedades vigentes acima. A análise técnica histórica continua útil quando não contradita pelo delta auditado; não constitui nova inspeção binária.

> **Autoridade física atual — 27/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física **#520**: JAR `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar`, mod id `sophisticatedstoragecreateintegration`, runtime `0.1.21`, SHA-1 `d8f72f22459750496008a7c2a39dc865152d075c`.
- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1

## Propriedades do banco

- **Mod:** Sophisticated Storage Create Integration
- **Arquivo JAR:** `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar`
- **Versão 1.21.1:** 0.1.21
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Manter
- **Categoria:** Compat, Armazenamento
- **Função:** Allows Sophisticated Storage barrels/chests/shulker boxes to function on Create contraptions while preserving content, upgrades, settings and memorized slots and adapting position-sensitive upgrades to moving storage.
- **Dependências:** Create 6.0.10, Sophisticated Core 1.5.1 and Sophisticated Storage 1.5.91 are required and physically present; JEI 19.56.0.440 is present as an optional integration surface.
- **Sobreposição:** Does not create new storage; adapts existing Sophisticated Storage blocks/features to Create contraptions.
- **Compatibilidade/Riscos:** Create↔Sophisticated Storage bridge. Riscos: content/upgrades loss/dupe on assembly, dynamic-position mistakes for pickup/magnet, stale capability after movement, packed/tier operations in motion, lock/visual-state drift and concurrent access. 0.1.21 is the physical Release.
- **Observações:** JAR físico `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar`, runtime 0.1.21. Official docs explicitly cover dynamic positions for Pickup/Magnet, right-click upgrades, tier upgrades, Storage Tool and Paintbrush on contraption storage.
- **Procedência:** modlist(1).txt física atual de 27/09/2026 + CurseForge official Sophisticated Storage Create Integration 0.1.21 + JEI físico 19.56.0.440 + official project feature documentation.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration
- **Atualização/Status:** RECONCILIADO EM 27/09/2026 — Sophisticated Storage Create Integration 0.1.21.209 permanece físico; JEI optional integration surface reconciliada para 19.56.0.440.
- **Histórico da decisão:** Mantido para integração Sophisticated Storage ↔ Create. Em 11/09/2026 revalidado contra runtime físico 0.1.21.209 e providers atuais.
- **Data da última decisão:** 2026-08-22

# Dossiê operacional — padrão Alex's Mobs

> **ESCOPO CANÔNICO.** Runtime físico: `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar`, mod id `sophisticatedstoragecreateintegration`, versão `0.1.21`, NeoForge 1.21.1. A bridge mantém **Sophisticated Storage funcional em contraptions Create**; a decisão vigente **Manter** é preservada.

## 1. Identidade e dependências
- **Mod:** Sophisticated Storage Create Integration.
- **Versão:** `0.1.21`.
- **Providers físicos:** Create `6.0.10`, Sophisticated Core `1.5.1`, Sophisticated Storage `1.5.91`.
- **JEI:** presente como integration surface opcional.
## 2. Storage types suportados
A documentação oficial cobre storages Sophisticated como:
- barrels;
- chests;
- shulker boxes.
Quando montados em contraption, continuam sendo o mesmo storage lógico do provider, não uma cópia genérica de inventory Create.
## 3. Conteúdo persistente
O conteúdo do storage deve sobreviver assembly, movimento e disassembly. A operação precisa manter exatamente um owner state do inventário.
Se o block original deixa de existir no world durante assembly, sua capability não pode continuar disponível em paralelo.
## 4. Upgrades
A integração preserva **upgrades** dos storages montados. Isso inclui upgrades funcionais suportados pelo provider e suas settings.
A bridge não reimplementa upgrade logic; adapta o contexto para que o upgrade existente continue funcionando.
## 5. Settings e memorized slots
Official docs explicitam preservação de **settings** e **memorized slots** em contraptions.
Esse state precisa sobreviver save/restart e retornar intacto no disassembly, sem reset para defaults.
## 6. Position-sensitive upgrades
Upgrades como **Pickup/Magnet** dependem da posição real do storage. Em contraption, a integração usa a posição dinâmica/atual do storage em vez da posição estática de origem.
Esse é um dos maiores riscos técnicos: coordenada stale pode coletar entities/items no lugar errado.
## 7. Pickup/Magnet em movimento
Durante translação/rotação rápida, a área efetiva precisa acompanhar o storage. Um item não pode ser coletado duas vezes ao cruzar frames/posições sucessivas.
Também não deve existir coleta na origem depois que a contraption já se moveu.
## 8. Stack upgrades
A documentação informa que stack upgrades continuam funcionais em contraptions.
Limites efetivos e stack counts continuam sob authority do storage/provider; movimento não pode alterar capacidade nem recalcular stacks de modo destrutivo.
## 9. Crafting Upgrade
Crafting Upgrade também é suportado no contexto móvel. Inputs/outputs precisam operar sobre o inventory da contraption/storage correto.
Fechar GUI, mover contraption ou desmontar durante craft não pode duplicar preview/input/output.
## 10. Right-click upgrade installation
O projeto permite adicionar upgrades por **right-click** no storage montado. Target resolution precisa acertar o storage correto dentro da contraption.
Uma interação client-side com outline errado não pode instalar upgrade em storage diferente.
## 11. Tier upgrades em movimento
Tier upgrades podem ser aplicados ao storage em contraption conforme documentação oficial.
O upgrade deve preservar conteúdo/settings/memorized slots e atualizar block/storage identity sem criar block original paralelo.
## 12. Storage Tool
O **Storage Tool** funciona com storages montados para operações suportadas, incluindo gerenciamento de lock/indicadores visuais.
Targeting deve usar a transformação atual da contraption; lock state precisa sincronizar para todos os clientes.
## 13. Paintbrush
Paintbrush pode alterar tints/barrel materials em storages da contraption.
Isso é alteração visual/metadata e não deve recriar inventory nem resetar upgrades/settings.
## 14. Assembly lifecycle
Na montagem:
1. capturar state válido do storage;
2. transferi-lo ao representation da contraption;
3. invalidar acesso ao block original;
4. preservar upgrades/settings/memory.
Falha parcial deve rollback sem dupe/loss.
## 15. Disassembly lifecycle
Na desmontagem, state deve ser materializado uma única vez no storage colocado. Position-sensitive upgrades precisam voltar ao contexto world normal.
Capability da contraption antiga deve ser invalidada imediatamente.
## 16. Chunk crossing e unload
Contraptions podem cruzar chunks e descarregar/recarregar. Inventory state não deve depender de o chunk de origem permanecer carregado.
Save/restart com contraption carregada é teste crítico de persistence.
## 17. Client / server
Servidor é authority de:
- inventory/upgrades/settings;
- dynamic position usada em operações funcionais;
- tier/upgrade install;
- crafting commits;
- lock state.
Cliente apenas renderiza/interage. Posição visual não pode ser a única fonte para operação funcional.
## 18. Multiplayer
Dois players acessando storage móvel precisam convergir ao mesmo inventory state. Movimento não pode gerar GUI snapshot separado por jogador que permita retirar a mesma stack duas vezes.
Targeting/interação precisa respeitar contraption transform para todos os observadores.
## 19. JEI boundary
JEI pode exibir recipes de upgrades/crafting, mas não controla inventory móvel. Recipe transfer em GUI de contraption, se suportado no path atual, deve continuar validado pelo servidor/storage provider.
Não atribuir feature não documentada apenas pela presença do JEI.
## 20. Riscos técnicos
1. **Assembly dupe/loss:** world block e contraption coexistem.
2. **Dynamic-position stale:** Pickup/Magnet usa coordenada antiga.
3. **Double pickup:** item coletado em dois ticks/frames de movement.
4. **Capability stale:** inventory antigo continua acessível após disassembly.
5. **Settings/memory loss:** state não serializa na contraption.
6. **Tier upgrade corruption:** block identity muda sem transfer completo.
7. **Crafting race:** move/disassembly durante commit duplica inputs/outputs.
8. **Targeting error:** tool/right-click atinge storage errado.
9. **Concurrent multiplayer:** dois clientes retiram mesma stack.
## 21. Matriz de testes
- [ ] Boot com Integration 0.1.21 + Create 6.0.10 + Storage 1.5.91 + Core 1.5.1.
- [ ] Barrel/chest/shulker com conteúdo monta sem dupe/loss.
- [ ] Upgrades/settings/memorized slots persistem durante movimento.
- [ ] Pickup Upgrade usa posição atual da contraption.
- [ ] Magnet Upgrade idem e não coleta duas vezes.
- [ ] Stack Upgrade mantém capacidade correta.
- [ ] Crafting Upgrade não duplica input/output ao mover/desmontar.
- [ ] Right-click instala upgrade no storage correto.
- [ ] Tier upgrade em movimento preserva todo state.
- [ ] Storage Tool altera lock/indicator correto.
- [ ] Paintbrush altera aparência sem resetar inventory.
- [ ] Chunk crossing/save restart preserva state.
- [ ] Disassembly restaura exatamente um storage íntegro.
- [ ] Dois players acessando storage móvel não causam dupe/lost update.
Nenhum teste foi marcado como aprovado nesta auditoria documental.
## 22. Evidências e limites
- Modlist física atual: Integration 0.1.21.209 e providers atuais.
- CurseForge oficial: barrels/chests/shulkers em contraptions; content/upgrades/settings/memorized slots; dynamic position de Pickup/Magnet; stack/crafting/tier upgrades; Storage Tool/Paintbrush.
- **Limite:** nenhum contraption runtime test foi executado; detalhes não publicados de implementação não foram inventados.

## 23. Atualização upstream 0.1.21 → 0.1.22 — 10/10/2026

**Autoridade física:** `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar` / 0.1.21, verificada no snapshot anterior.

A release de 05/10/2026, **`sophisticatedstoragecreateintegration-1.21.1-0.1.22.238.jar`** (CurseForge file **9074616**), acrescenta explicitamente **linked storage em Create contraptions**. Não foi localizada uma release intermediária 1.21.1 entre as duas linhas semânticas, e não se atribuem outros recursos à atualização sem evidência.

**Contrato funcional:** storage local de barrels/chests/shulkers em movimento, inventory/settings/upgrades e links entre endpoints/containers deixam de poder ser testados como superfícies independentes. É preciso verificar membership, endpoint identity, permissões e sincronização de conteúdo enquanto o contraption se move, monta/desmonta, troca de chunk ou reinicia. Linked storage é um recurso com estado persistente: risco de referências órfãs, inconsistência de saldo, dupe e perda de itens.

**Version skew:** atualizar a bridge sem validar Sophisticated Core, Sophisticated Storage, Create e o stack de Sophisticated Backpacks/linked storage é inadequado. Este lote também revisa Backpacks (#9), e o lote posterior inclui Sophisticated Storage (#17) e Core (#51). Os JARs físicos atuais não foram substituídos nesta operação documental.

**Gate:** montagem/desmontagem com links ativos; barrel quebrado/reconectado; save/restart; chunk unload/reload; dois clientes abrindo inventário; upgrades Pickup/Magnet em movimento; stress com shared controllers; compat com Create 6.0.10 e Sable/Aeronautics quando pertinente. Nenhum teste é declarado aprovado.

**Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration/files/9074616

**Estado:** documentação atualizada, **promoção física pendente**.

## Atualização de publicação e gates — 13/10/2026

**Mod:** Sophisticated Storage Create Integration. **Última release NeoForge 1.21.1 identificada:** `0.1.23.246`. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration/files/all.

Release NeoForge 1.21.1 **`sophisticatedstoragecreateintegration-1.21.1-0.1.23.246.jar`** publicada em 12/10/2026; anteriormente 0.1.22.238 (05/10), JAR físico histórico 0.1.21. É bridge de Sophisticated Storage com **Create contraptions**, não um container paralelo. Gate coordenado com Core 1.5.11, Storage 1.6.4, Backpacks 3.26.12 e bridge de Backpacks 0.2.3: armazenamento em movimento, capabilities, interações de upgrades, atualização de inventário exatamente uma vez, invalidations em assemble/unload/restart, rollback e backup sem dupe/loss. Sem changelog granular desta release, não imputar novas features.

**Autoridade física:** JAR/metadata e versão efetivamente instalados permanecem os do snapshot histórico `modlist(1).txt`; não há novo dump. Preservar o prefixo ✅ e a versão física no filename do `.md`; não substituir o arquivo com uma versão candidata. **Estado:** reauditoria documental; QA Minecraft (client/server/mundo) não executado nesta ação.

## Contrato gerado e link compartilhado — 13/10/2026

**Evidência física:** `sophisticatedstoragecreateintegration-1.21.1-0.1.21.209.jar` / runtime `0.1.21`. **Candidato externo:** [`0.1.23.246`, CurseForge 9151604](https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage-create-integration/files/9151604) para NeoForge 1.21.1 (12/10/2026), cujo changelog oficial registra compartilhamento de linked storage groups entre Backpacks e Storage.

No [source pinado `909b0dd1d9a8585d57a71c279f83ec8c378d2091`](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/tree/909b0dd1d9a8585d57a71c279f83ec8c378d2091), o [template NeoForge](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/blob/909b0dd1d9a8585d57a71c279f83ec8c378d2091/src/main/templates/META-INF/neoforge.mods.toml) exige `sophisticatedstorage` e `create` obrigatórios. [`gradle.properties`](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/blob/909b0dd1d9a8585d57a71c279f83ec8c378d2091/gradle.properties) declara `ss_version=[1.21.1-1.6.3,1.21.2)`, `create_version=6.0.7-159`; [geração de metadata](https://github.com/P3pp3rF1y/SophisticatedStorageCreateIntegration/blob/909b0dd1d9a8585d57a71c279f83ec8c378d2091/build.gradle) produz `[1.6.3,)` e `[6.0.7,)`. Storage `1.6.5` candidato e Create `6.0.10` do snapshot satisfazem pisos **declarativos**, não substituem teste real.

**Gates PENDENTES:** binário publicado/manifesto expandido e SHA, Core 1.5.11 e Backpacks 3.26.12, linked Backpack↔Storage sobre Create contraptions; Pickup/Magnet com posição atual, crafting/tier/stack upgrades, controller deposit após chunk unload, movimentação/unload, desmontagem e restart; dois jogadores e anti-dupe, integração `arssophisticatedcompat-0.3.0.jar` com APIs de Storage. Não houve instalação, backup nem teste de gameplay neste ciclo.

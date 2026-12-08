# Balm — 21.0.68

## Propriedades vigentes — 07/12/2026

- **Mod:** Balm
- **Arquivo JAR instalado (declarado):** `balm-neoforge-1.21.1-21.0.68.jar`
- **Versão instalada declarada:** `21.0.68` — Release, Minecraft 1.21.1 / NeoForge.
- **Ordem física histórica:** #064.
- **Categoria CurseForge / pasta:** API and Library.
- **Atualização/Status:** 21.0.65 → 21.0.68.
- **Estado no pack:** instalação declarada pelo usuário, sem inspeção local.
- **Estado da pesquisa:** publicações intermediárias identificadas e notas oficiais revisadas; metadata local não relido.
- **Dependências:** KumaAPI 21.0.8 embarcado no JAR histórico; versão JarJar nova não confirmada. Não criar entrada top-level; reconciliar requisitos dos consumidores.
- **Compatibilidade/Riscos:** regressões descritas na auditoria; conciliação interlotes pendente, sem homologação runtime.
- **Fonte:** [CurseForge oficial](https://www.curseforge.com/minecraft/mc-mods/balm/files/all?gameVersionTypeId=6&page=1&pageSize=20&version=1.21.1).
- **Procedência:** declaração do usuário e artefato publicado; sem hash/metadata local novo.

## Auditoria incremental e contrato vigente

21.0.66 (25/09/2026): corrige retenção indevida de memória em BlockEntityOnLoadCallback; 21.0.67 (02/11/2026): acrescenta lootTableId ao BalmLootModifier; ambas já auditadas abaixo. 21.0.68 (04/12/2026): corrige a captura do snapshot anterior à drenagem em BalmFluidStorage#extract, conforme [changelog do autor](https://modrinth.com/mod/balm/version/b9HO7oBA). Testar extração parcial, rollback, commit, reload e loot modifiers. Sem nova mecânica jogável anunciada.

## Histórico documental preservado

> Os registros abaixo são históricos; versões e estados anteriores não substituem os campos vigentes. Sem homologação física da nova versão.

## Registro anterior — Balm

> **Autoridade física atual — 22/09/2026.** `modlist(1).txt` contém **587 entradas top-level incluindo o modloader**; este item ocupa a ordem física **#64**: `balm-neoforge-1.21.1-21.0.65.jar`, mod id `balm`, runtime `21.0.65`, SHA-1 `69e0b3b69dd23c132e85b7e82310f45ae96b263d`.

> **Reauditoria física — 19/09/2026.** JAR top-level reconfirmado na modlist física atual: `balm-neoforge-1.21.1-21.0.65.jar`, versão `21.0.65`. Paridade Notion → GitHub revalidada; URL da própria página Notion removida.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na origem:** Integrado ao Github
- **Autoridade física usada:** `modlist(1).txt` — 586 mods top-level
- **Auditoria de migração Notion → GitHub:** 2026-09-19

## Propriedades do banco

- **Mod:** Balm
- **Arquivo JAR:** balm-neoforge-1.21.1-21.0.65.jar
- **Versão 1.21.1:** 21.0.65
- **Estado no pack:** Integrado ao Github
- **Estado da pesquisa:** Verificado
- **Decisão:** Sem decisão
- **Categoria:** Biblioteca
- **Função:** Camada de abstração multiplataforma para eventos, networking, configurações, registries e superfícies de dados usadas por mods consumidores.
- **Dependências:** Biblioteca estrutural; KumaAPI 21.0.8 está embarcado em META-INF/jarjar dentro do Balm e não é mod top-level.
- **Sobreposição:** Biblioteca técnica; não substitui nem é substituída automaticamente por Architectury, Moonlight ou APIs semelhantes.
- **Compatibilidade/Riscos:** Infrastructure cross-loader/cross-side com networking, config, registries, data/events e JarJar KumaAPI. Riscos: duplicate registration, packet authority, stale holders/attachments e client classloading. Upstream 21.0.66 corrige memory leak em `BlockEntityOnLoadCallback`, tornando block-entity lifecycle um regression gate explícito.
- **Observações:** Runtime físico permanece Balm 21.0.65. Upstream publicou **21.0.66** para NeoForge 1.21.1 em 25/09/2026; ela não está instalada.
- **Procedência:** modlist física atual + CurseForge oficial Balm 21.0.65/21.0.66 + KumaAPI 21.0.8 JarJar do JAR físico. A autoridade instalada permanece 21.0.65.
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/balm
- **Atualização/Status:** ATUALIZAÇÃO UPSTREAM REVALIDADA EM 01/10/2026 — Balm físico permanece 21.0.65. A release **21.0.66** corrige memory leak no `BlockEntityOnLoadCallback` e foi registrada abaixo.
- **Histórico da decisão:** Sem decisão formal. Em 08/09/2026, a auditoria confirmou Balm 21.0.65 e registrou KumaAPI 21.0.8 como biblioteca embarcada em `META-INF/jarjar`, não top-level. Em 09/09/2026, ambos foram revalidados no snapshot físico atual; a necessidade funcional continua dependente dos consumidores reais, sem decisão curatorial inferida.
- **Data da última decisão:** não definida

# Dossiê operacional — padrão Alex's Mobs

> ✅ Versão física confirmada: `balm-neoforge-1.21.1-21.0.65.jar`, mod id `balm`, runtime `21.0.65`. O JAR contém `kuma-api-neoforge-21.0.8+1.21.jar` em `META-INF/jarjar`; KumaAPI é dependência embarcada e **não conta como mod top-level**.

## 1. Papel e autoridade
Balm é uma **camada de abstração multiplataforma** usada por mods para compartilhar código entre loaders. Ela fornece contratos comuns para infraestrutura recorrente, reduzindo código específico de Fabric/NeoForge. Balm não adiciona gameplay próprio e não substitui o provider funcional de cada mod consumidor.

## 2. Superfícies de infraestrutura
A documentação da linha 21.x cobre, entre outras superfícies:
- eventos/interfaces comuns;
- networking;
- configurações;
- registries e registries custom/dynamic;
- capabilities/data attachments quando aplicável à plataforma;
- abstrações de loader e integração com APIs externas.

A ficha trata essas áreas como **API**, não como sistemas de gameplay independentes.

## 3. Networking
Balm pode fornecer camada comum para registro/manuseio de mensagens. Regras operacionais para consumidores:
- servidor continua authority de qualquer state de gameplay;
- payload precisa ser validado antes de mutar estado;
- packet handler não deve ser registrado duas vezes por common + NeoForge bootstrap;
- reconnect/dimension change não deve deixar listeners duplicados.

## 4. Configuração
A abstração de config deve possuir uma única fonte de verdade por consumidor. Não replicar valores em uma config paralela do modpack. Mudanças client-only não podem alterar state server-side sem sync/validação explícitos.

## 5. Registries e dados
Registries custom/dynamic, capabilities e data attachments exigem atenção a lifecycle:
- registrar na fase correta;
- usar IDs estáveis;
- invalidar attachments/capabilities quando owner deixa de existir;
- não cachear holder/registry entry além do lifecycle permitido;
- datapack reload precisa reconstruir referências dinâmicas quando pertinente.

## 6. Eventos
Eventos expostos por Balm abstraem diferenças de loader. Consumidor deve registrar o handler uma vez e preservar semântica da plataforma. O changelog 21.0.65 corrige na camada Fabric um problema de `ChunkTrackingEvent.Start/Stop`; embora o pack use NeoForge, isso confirma que **tracking de chunk é uma superfície real da API** e deve ser tratada com lifecycle correto.

## 7. Dependência embarcada KumaAPI
A modlist mostra `KumaAPI 21.0.8` dentro do JAR Balm. Consequências:
- não criar uma entrada top-level separada;
- não assumir que outro mod pode depender diretamente da cópia interna sem metadata;
- em diagnóstico de classloading, considerar que a classe pode vir do jarjar de Balm.

## 8. Client/server
Balm é infraestrutura cross-side. Cada superfície precisa respeitar side do consumidor:
- networking/config/registries comuns podem existir nos dois lados;
- UI/render de consumidores não devem vazar para dedicated server por meio da abstração;
- data attachment/capability de gameplay deve ser servidor-autoritativo.

## 9. Relação com outras bibliotecas
Architectury, Moonlight e outras abstraction libraries podem coexistir. Não são substitutas automáticas: consumidores compilam contra APIs específicas. Remover Balm por “redundância de biblioteca” pode quebrar dependentes mesmo que outra library ofereça função parecida.

## 10. Riscos
1. Registro duplicado em common + platform layer.
2. Packet sem validação/server authority.
3. Capability/data attachment órfão após death/unload.
4. Registry holder stale após datapack reload.
5. Classloading de código client-only via abstraction layer.
6. Dependência jarjar confundida com top-level.

## 11. Matriz de testes
1. Dedicated server boot com consumidores Balm.
2. Login/relogin e packet registration sem duplicação.
3. Config load/reload e valores server/client coerentes.
4. Chunk tracking/load/unload nos consumidores que usam eventos correspondentes.
5. Datapack reload com registries/dados dinâmicos.
6. Death/respawn/dimension change para attachments/capabilities de consumidores.
7. Ausência de entrada top-level KumaAPI no catálogo.

## 12. Evidência
- modlist física atual: Balm 21.0.65;
- jarjar físico KumaAPI 21.0.8 dentro de Balm;
- CurseForge/documentação oficial Balm 21.x;
- changelog oficial 21.0.65 sobre `ChunkTrackingEvent`.

> 🧱 Exaustividade proporcional: Balm é infraestrutura. A ficha cobre networking, config, registries, dados, eventos, side e dependência embarcada sem atribuir conteúdo jogável à biblioteca.



## 13. Atualização upstream 21.0.66 — não instalada
A autoridade física continua em **Balm 21.0.65**.

A release **21.0.66** corrige um **memory leak em `BlockEntityOnLoadCallback`**.

Impacto: consumidores que registram ou observam block entities por Balm podem manter referências indevidas após unload/reload. O fix é infrastructure-level e precisa ser validado com consumers reais, especialmente em exploração/chunk cycling prolongado.

Gate de promoção 21.0.65→21.0.66: dedicated server; carregar/descarregar repetidamente chunks com block entities de consumers Balm; dimension change; restart; heap/reference observation; garantir callback exatamente uma vez e ausência de stale references/duplicate handlers.

Fonte upstream: CurseForge file ID 8969738, Balm 21.0.66 para NeoForge 1.21.1.

## Auditoria incremental upstream 21.0.67 — 18/11/2026

**Autoridade física preservada:** #064, `balm-neoforge-1.21.1-21.0.65.jar`, runtime 21.0.65. A [listagem NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/balm/files/all?gameVersionTypeId=6&page=1&pageSize=20&version=1.21.1) confirma somente 21.0.66 e 21.0.67 após 21.0.65. A [21.0.66](https://www.curseforge.com/minecraft/mc-mods/balm/files/8969738), 25/09, já documentada acima, corrige vazamento de memória em `BlockEntityOnLoadCallback`.

A [21.0.67](https://www.curseforge.com/minecraft/mc-mods/balm/files/9406246), 02/11/2026, release NeoForge 1.21.1, introduz por backport o suporte ao parâmetro `lootTableId` em `BalmLootModifier`. Trata-se de alteração relevante de API: permite que consumidores que implementem modificadores de loot recebam o identificador da tabela, possibilitando distinguir tabelas no processamento. A semântica concreta do loot continua no consumidor; não há evidência de mudança automática no loot do pack, nem de que versões antigas de consumidores utilizem a nova superfície. Não assumir assinatura exata ou compatibilidade binária sem compilar contra a versão-alvo. Gate: regressão de loot em tabelas vanilla/modded e datapacks, reload de dados, compatibilidade de consumidores existentes, dedicated server, teste de lifecycle de block entities da 21.0.66. KumaAPI embarcado confirmado apenas para o JAR físico histórico, não extrapolado à nova build. Categoria CurseForge: API and Library, pasta preservada.

**Estado:** auditoria documental até 21.0.67 concluída; instalação/homologação pendentes.

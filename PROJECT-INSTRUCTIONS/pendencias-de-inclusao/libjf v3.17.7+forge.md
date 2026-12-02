# LibJF — 3.17.7+forge

> **Sincronização da versão declarada — 01/12/2026.** Registro individual de pesquisa e instalação declarada fora da tabela ordinal auditada. Sem selo, posição inventada ou homologação. Inclusão inicial e certificação estrutural permanecem pendentes. Não há outro dossier individual localizado.

## Propriedades vigentes

- **Mod:** LibJF — JFronny; CurseForge project 482600; Modrinth project WKwQAwke.
- **Arquivo JAR oficial correspondente à instalação declarada:** `libjf-3.17.7-forge.jar`, [CurseForge file 9855414](https://www.curseforge.com/minecraft/mc-mods/libjf/files/9855414).
- **Versão instalada declarada:** 3.17.7+forge (display CurseForge/Modrinth), Release CurseForge de 27/11/2026, Minecraft 1.21.1 / NeoForge. A variante nominal no filename tem hífen; o +forge é parte do display de versão, não indicação de loader Forge clássico. Modrinth version ID kCSwQJ9C.
- **Estado no pack:** atualização declarada pelo usuário (item 18 da lista de updates, não ordinal físico). JAR local, hash, metadata, mod IDs dos módulos e relação top-level/embarcada não inspecionados.
- **Versão anterior instalada:** não recuperada; nenhum dossier anterior ou posição física identificado. Não inventar a origem da atualização.
- **Categoria temática oficial:** API and Library. Categoria registrada como evidência; ainda não aplicada como diretório do catálogo certificado.
- **Ambiente publicado:** cliente e servidor.
- **Licença:** divergência entre catálogos: MIT no CurseForge, LGPL-3.0-or-later no Modrinth. Não escolher licença do binário sem consultar a licença da revisão correspondente.
- **Atualização/Status:** versão-alvo e arquivo oficial identificados; auditoria das publicações pertinentes localizadas consolidada nesta ficha; versão sincronizada na documentação de inclusão pendente. Inclusão ordinal e selo ainda não autorizados.
- **Estado da pesquisa:** changelogs oficiais recuperados analisados, lacunas explícitas. Sem manifesto/hash/source pin da 3.17.7.
- **Dependência/consumidor:** [Respackopts](respackopts%20v4.14.0%2B1.21.1.forge.4.md) lista LibJF como obrigatória; outros consumidores no pack não confirmados. Relação genérica de LibJF lista Fabric API como opcional, não requisito da distribuição NeoForge.

## Função e limites de ownership

Biblioteca modular do autor para seus mods: sistema de configuração (interfaces, comandos, geração de código, presets e validação), manipulação de dados/recursos carregados, serialização, scripts e IO, utilitários HTTP/rede, tradução extensível e inicialização/ASM. A descrição do projeto também cita tags `libjf:overpowered` (invulnerabilidade de entidade equipada exclusivamente com armadura correspondente) e `libjf:shulker_boxes_illegal` (restrição de itens em shulkers). Esses são contratos descritos no projeto, não prova de presença ativa desses módulos/tags no JAR NeoForge atual. Não adicionar tags, alterar scripts ou reproduzir a regra de invulnerabilidade em RPG Skill Tree sem conferir implementação e autoridade de dano.

O source público recuperado no upstream é um snapshot antigo de 2024 (ed442168e5, 15/08/2024), com módulos de configuração, rede, dados, widgets de resource packs, tradução, unsafe/ASM e web. Ele demonstra organização histórica, não a composição binária da 3.17.7. A biblioteca é responsável por suas APIs; os mods consumidores permanecem authorities de seus próprios comportamentos e dados. Não tratar todos os módulos internos como mods independentes.

## Linhagem de publicações compatíveis recuperadas

Sem versão anterior instalada documentada, a tabela cobre versões NeoForge 1.21.1 identificadas nas fontes oficiais consultadas; não afirma que todas foram instaladas. A ficha individual 3.17.2 não foi recuperada, e a listagem CF filtrada obtida é histórica (anterior à atualização de novembro). Datas absolutas das publicações Modrinth não recuperadas permanecem explicitamente desconhecidas.

| Versão nominal | Canal/alvo | Data confirmada | Delta atribuído pelo autor |
|---|---|---|---|
| [3.17.2+forge](https://www.curseforge.com/minecraft/mc-mods/libjf/files/all?page=1&pageSize=20&version=1.21.1) | Beta, NeoForge 1.21.1 | 30/09/2024 (CF) | Existência, alvo e canal confirmados na listagem. Ficha e changelog individual indisponíveis; não atribuir alterações de .3 a .2. |
| [3.17.3+forge](https://modrinth.com/mod/libjf/version/3.17.3%2Bforge) | Beta, NeoForge 1.21.1 | 08/10/2024 (CF) | Port modular, reativação/reimplementação de unsafe, mudanças ASM/transformers, manipulação de dados e widgets, habilitação de config/web, ajuste de mixin e remoção de dependência Fabric API no build; transferência e ajuste de metadata de muscript. |
| [3.17.4+forge](https://modrinth.com/mod/libjf/version/3.17.4%2Bforge) | Beta, NeoForge 1.21.1 | 10/10/2024 (CF) | Correção da publicação de muscript e remapeamento de InterfaceImplTargetPatch.targetInterface no unsafe. |
| [3.17.5+forge](https://modrinth.com/mod/libjf/version/V5JCqigQ) | Release, NeoForge 1.21.1 | Não recuperada | Backport de correção de concorrência; subsistema e implementação específicos não informados. |
| [3.17.6+forge](https://modrinth.com/mod/libjf/version/U2XgYJpS) | Release, NeoForge 1.21.1 | Não recuperada | Workaround de compatibilidade com Supplementaries. |
| [3.17.7+forge](https://www.curseforge.com/minecraft/mc-mods/libjf/files/9855414) | Release, NeoForge 1.21.1 | 27/11/2026 (CF) | Remove libjf-config-network para contornar bug do NeoForge capaz de impedir entrada em servidores. [Modrinth do autor](https://modrinth.com/mod/libjf/version/kCSwQJ9C) confirma a nota. |

O upload CurseForge de novembro é a evidência da distribuição escolhida; não igualar sua data à publicação Modrinth anterior da versão nominal. Não há comparação de hashes. Não foi identificada publicação posterior compatível no catálogo oficial disponível; o filtro completo incluindo alphas não pôde ser recuperado. A listagem 3.17.0/3.17.1 Fabric não representa a variante NeoForge. A lacuna de changelog da 3.17.2 é preservada; não se afirma auditoria binária integral.

## Dependências e compatibilidade

- Respackopts: relação requerida confirmada na página oficial do consumidor; novo JAR declarado 4.14.0+forge Backport.4. Mínimo efetivo do manifesto não inspecionado.
- Supplementaries #536 está registrado no índice como 1.21.1-4.1.4; LibJF 3.17.6 documenta workaround para esse projeto, mas não comprova compatibilidade com toda versão posterior nem relação de dependência obrigatória.
- A remoção de libjf-config-network pode afetar consumidores que dependam especificamente de seus contratos de sincronização; não presumir remoção de todo o networking, HTTP ou sistema de configuração.
- Riscos de regressão: chamadas a módulo ausente, linkage/mixins e ASM, manipulação de dados/recursos, concorrência, networking e login multiplayer.
- Nenhuma incompatibilidade entre versões declaradas foi demonstrada. Não inventar ranges mínimos nem tratar API opcional Fabric como necessária para NeoForge.

## QA pendente

- [ ] Boot de cliente e dedicado com a biblioteca e consumidores declarados.
- [ ] Login/relog em servidor NeoForge, verificar erros de handshake e ausência de classes/módulos.
- [ ] Validar uso de Respackopts, configuração, reload e coexistência com Supplementaries.
- [ ] Verificar interfaces/serviços relevantes, concorrência e tags no artefato.
- [ ] Conferir metadata, SHA, presença top-level e ordem física quando houver evidência adequada.

Nenhum teste runtime ou comparação binária realizado. A versão atual declarada e seu histórico recuperável estão documentados; a certificação integral e o ordinal físico permanecem na fila de inclusão, independentemente da fila de updates.

## Fontes

- [CurseForge — projeto](https://www.curseforge.com/minecraft/mc-mods/libjf), [arquivos](https://www.curseforge.com/minecraft/mc-mods/libjf/files/all), [release vigente](https://www.curseforge.com/minecraft/mc-mods/libjf/files/9855414), [relações](https://www.curseforge.com/minecraft/mc-mods/libjf/relations/dependencies).
- [Modrinth — projeto](https://modrinth.com/mod/libjf), versões individuais na tabela.
- [Upstream oficial](https://git.frohnmeyer-wds.de/JfMods/LibJF) (snapshot histórico, não pin binário da 3.17.7).
- [Índice e controle de inclusão](../modlist/modlist.md).

## Controle de atualização

Item 18: versão instalada declarada 3.17.7+forge sincronizada nesta ficha individual e registrada no índice, sem promover o mod à tabela ordinal. Precedente documental: commit b05e2536461bc0a9c526dc47a38e3b9af62d941c (Integrated Patches). Encerramento da fila de versões distinto da inclusão formal; não repetir a pesquisa sem nova publicação ou evidência.

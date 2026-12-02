# Respackopts — 4.14.0+1.21.1.forge.4 (Backport.4)

> **Sincronização da versão declarada — 01/12/2026.** Registro individual de pesquisa e instalação declarada fora da tabela ordinal auditada. Sem selo, posição inventada ou homologação. Inclusão inicial e certificação estrutural permanecem pendentes. Não há outro dossier individual localizado.

## Propriedades vigentes

- **Mod:** Respackopts — JFronny; CurseForge project 430090; Modrinth project TiF5QWZY.
- **Arquivo JAR oficial correspondente à instalação declarada:** `respackopts-4.14.0-1.21.1.forge.4.jar`, [CurseForge file 9855375](https://www.curseforge.com/minecraft/mc-mods/respackopts/files/9855375).
- **Versão instalada declarada:** 4.14.0+forge Backport.4 (display CurseForge), correspondente à versão nominal Modrinth `4.14.0+1.21.1.forge.4` (version ID zVaOQTh5). Release CurseForge de 27/11/2026, Minecraft 1.21.1 / NeoForge. O nome oficial do JAR usa hífen antes de 1.21.1; não confundir com a variante Fabric 9855351.
- **Estado no pack:** atualização declarada pelo usuário (item 9 da lista de updates, não ordinal físico). JAR local, hash, metadata, mod ID e relação top-level/embarcada não inspecionados.
- **Versão anterior instalada:** não recuperada; nenhum dossier anterior ou posição física identificado. Não inventar a origem da atualização.
- **Categorias temáticas oficiais:** API and Library + Miscellaneous. Categoria registrada como evidência; ainda não aplicada como diretório do catálogo certificado.
- **Ambiente publicado:** cliente e servidor.
- **Licença indicada nos catálogos:** MIT.
- **Atualização/Status:** versão-alvo e arquivo oficial identificados; auditoria das publicações pertinentes localizadas consolidada nesta ficha; versão sincronizada na documentação de inclusão pendente. Inclusão ordinal e selo ainda não autorizados.
- **Estado da pesquisa:** changelogs oficiais das builds identificadas analisados, com lacunas explícitas. Source exato e manifesto do artefato não recuperados.
- **Dependência:** [LibJF](libjf%20v3.17.7%2Bforge.md), obrigatória nas relações CurseForge; versão declarada atual 3.17.7+forge, sem comprovação de mínimo do manifesto ou teste conjunto.

## Função e limites de ownership

O projeto fornece menus configuráveis a resource packs e datapacks preparados para sua API. A página geral do autor descreve seleção condicional e expansão de recursos e integrações gráficas. Um botão de opções aparece para packs que implementam suporte; instalar Respackopts não faz todos os ZIPs adquirirem opções. A documentação geral não estabelece a disponibilidade integral de todos esses recursos no backport reduzido de 1.21.1.

Os packs são responsáveis pelo conteúdo e pelos parâmetros que declaram; Respackopts fornece a infraestrutura para escolher/aplicar opções. LibJF fornece a biblioteca comum. Minecraft/NeoForge continuam responsáveis pelo carregamento de recursos e dados e os providers de gameplay por suas próprias mecânicas. Não atribuir a Respackopts conteúdo RPG, progressão ou alterações de save que não estejam demonstradas. Não assumir suporte a shaders específicos, Cloth Config obrigatório ou integração Fabric na distribuição NeoForge apenas com base na descrição genérica.

## Linhagem de publicações compatíveis recuperadas

Sem versão anterior instalada documentada, a tabela cobre as versões NeoForge 1.21.1 identificadas nas fontes oficiais consultadas; não afirma que todas foram instaladas. As datas absolutas de publicação não expostas nas páginas recuperadas ficam não verificadas; o upload CurseForge de novembro não deve ser confundido com a publicação anterior da mesma versão nominal no Modrinth.

| Versão nominal | Canal/alvo | Data confirmada | Delta atribuído pelo autor |
|---|---|---|---|
| [4.11.2+forge](https://modrinth.com/mod/respackopts/version/4.11.2%2Bforge) | Beta, NeoForge 1.21.1 | Não recuperada | Port inicial para NeoForge, ajustes internos, mixins mais específicos e correções de compilação/imports. |
| [4.11.3+forge](https://www.curseforge.com/minecraft/mc-mods/respackopts/files/5799809) | Beta, NeoForge 1.21.1 | 10/10/2024 (CF) | Parsing permissivo de expressões para packs anteriores à versão 7 do formato do mod; atualização de LibJF e reorganização do adaptador booleano. |
| [4.14.0+1.21.1.forge](https://modrinth.com/mod/respackopts/version/4.14.0%2B1.21.1.forge) | Release, NeoForge 1.21.1 | Não recuperada | Backport de funcionalidade reduzida com correções; notas não individualizam a superfície removida ou corrigida. |
| [4.14.0+1.21.1.forge.1](https://modrinth.com/mod/respackopts/version/O7dfR9NB) | Release, NeoForge 1.21.1 | Não recuperada | Mantém aviso de backport reduzido; delta específico da revisão .1 não enumerado. |
| [4.14.0+1.21.1.forge.2](https://modrinth.com/mod/respackopts/version/uMmekm9p) | Release, NeoForge 1.21.1 | Não recuperada | Corrige compatibilidade com Dynamic Trees. |
| [4.14.0+1.21.1.forge.3](https://modrinth.com/mod/respackopts/version/d6LRqncu) | Release, NeoForge 1.21.1 | Não recuperada | Retroporta mudanças de overlays; autor solicita relato de problemas persistentes. |
| [4.14.0+1.21.1.forge.4](https://modrinth.com/mod/respackopts/version/4.14.0%2B1.21.1.forge.4) | Release, NeoForge 1.21.1 | Não recuperada (Modrinth); 27/11/2026 (CF 9855375) | Modrinth explicita contorno de problema de ordem de carregamento no NeoForge; CF conserva nota genérica de backport reduzido. |

A correção de load order da publicação Modrinth nominal .4 é evidência adicional do autor; não há comparação de hashes que prove identidade binária entre os canais. Não transferir o catálogo de funcionalidades de releases para 1.21.11, 26.x ou Fabric à build atual. A listagem filtrada completa com alphas e o pin source do artefato não foram recuperados; nenhuma versão posterior compatível foi identificada no catálogo oficial disponível. O repositório upstream é o indicado pelo autor, não uma mirror presumida; acesso ao source Respackopts bloqueado nesta consulta.

## Compatibilidade e riscos no pack

- Dynamic Trees está no índice histórico #235 (1.7.2); a .2 menciona compatibilidade com esse provider, mas a combinação local não foi testada.
- A .3 modifica overlays e a .4 a ordem de carga: verificar precedência, ativação e reload dos packs que utilizam a API, sem inferir correção retroativa de qualquer ZIP.
- LibJF deve ser tratada como provider da infraestrutura comum. Ausência do módulo de networking de configuração na 3.17.7 é uma diferença documentada; não presumir impacto funcional específico em menus sem código/teste.
- Riscos de regressão: expressões condicionais e formatos antigos, resolução de recursos, seleção de overlays, integração com recursos de Dynamic Trees e widgets/menu; classloading em cliente/dedicado.
- Não inferir namespace de configuração, nomes de arquivos, valores default, novos registries ou APIs de código sem metadata/source exato.

## QA pendente

- [ ] Boot com Respackopts e LibJF declarados no cliente e no dedicado.
- [ ] Abrir opções de pack com suporte real; persistir seleção, alternar prioridade, testar F3+T e reload.
- [ ] Validar overlays e packs legados, ordem de inicialização NeoForge e Dynamic Trees.
- [ ] Verificar entrada/reentrada multiplayer e configurações relevantes com LibJF 3.17.7.
- [ ] Conferir metadata, SHA, presença top-level e ordem física quando houver evidência adequada.

Nenhum teste runtime ou comparação binária realizado. A versão atual declarada e seu histórico recuperável estão documentados; a certificação integral e o ordinal físico permanecem na fila de inclusão, independentemente da fila de updates.

## Fontes

- [CurseForge — projeto](https://www.curseforge.com/minecraft/mc-mods/respackopts), [arquivos](https://www.curseforge.com/minecraft/mc-mods/respackopts/files/all), [release vigente](https://www.curseforge.com/minecraft/mc-mods/respackopts/files/9855375), [relações](https://www.curseforge.com/minecraft/mc-mods/respackopts/relations/dependencies).
- [Modrinth — projeto](https://modrinth.com/mod/respackopts), versões individuais na tabela.
- [Upstream indicado pelo autor](https://git.frohnmeyer-wds.de/JfMods/Respackopts) (acesso ao source bloqueado).
- [Índice e controle de inclusão](../modlist/modlist.md).

## Controle de atualização

Item 9: versão instalada declarada 4.14.0+forge Backport.4 sincronizada nesta ficha individual e registrada no índice, sem promover o mod à tabela ordinal. Precedente documental: commit b05e2536461bc0a9c526dc47a38e3b9af62d941c (Integrated Patches). Encerramento da fila de versões distinto da inclusão formal; não repetir a pesquisa sem nova publicação ou evidência.

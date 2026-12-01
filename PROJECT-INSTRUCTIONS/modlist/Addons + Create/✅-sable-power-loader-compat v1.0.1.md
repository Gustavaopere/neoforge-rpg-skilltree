# Sable Power Loader Compat — 1.0.1

> **Instalação confirmada por declaração do usuário — 01/12/2026.** Versão 1.0.1 instalada; arquivo oficial corroborado no CurseForge. Selo ✅ atribuído à revisão documental concluída e à versão instalada declarada, conforme autorização expressa do usuário. Sem leitura do JAR local ou ordinal físico. Homologação em jogo pendente.

## Propriedades do registro

- **Mod:** Sable Power Loader Compat — BoxC4T; CurseForge 1645784.
- **Arquivo JAR oficial:** `sablepowerloadercompat-1.0.1.jar` — [file 8962475](https://www.curseforge.com/minecraft/mc-mods/sable-power-loader-compat/files/8962475), Release NeoForge 1.21.1, 24/09/2026; 16,4 KB publicados.
- **Versão instalada declarada:** 1.0.1; mod ID, metadata, SHA e posição física não verificados.
- **Ambiente:** Client & Server.
- **Licença:** All Rights Reserved, conforme CurseForge. Não copiar código/assets sem permissão.
- **Categorias oficiais CurseForge:** Addons + Create (consulta 01/12/2026).
- **Decisão:** Manter, em conjunto com [Create: Power Loader](../Addons%20%2B%20Create%20%2B%20Processing%20%2B%20Server%20Utility%20%2B%20Utility%20%26%20QoL/%E2%9C%85-create-power-loader%20v2.0.5.md).
- **Estado da pesquisa:** identidade, publicação, descrição, categorias e changelog verificados; relações detalhadas indisponíveis na consulta; manifesto/source binário e QA pendentes.
- **Dependências funcionais:** Create: Power Loader e Sable, identificados pelo autor; Create Aeronautics 1.3.2 é a versão de teste declarada, não um mínimo de manifesto confirmado. Índice atual registra Aeronautics 1.3.3 e Sable 2.0.5, não comprovados como combinação homologada.

## 1. Função

Bridge para permitir que os Power Loaders mantenham subníveis Sable carregados. A descrição oficial indica alteração da interface de seleção quando um loader é colocado num subnível, com modos de execução condicionada à presença online de quem o carregou ou contínua. Não se afirma sem inspeção de código a persistência dos modos, eventos de login/logout, alcance dos tickets, comportamento cinético, cobertura integral da física ou ausência de registros próprios. Mantém a estética dos blocos do Power Loader; não é uma segunda solução independente de carregamento de bases fixas.

## 2. Ownership e fronteiras

- Power Loader: blocos, configuração de área e carregamento geral.
- Sable/Aeronautics: subníveis, geometria e simulação.
- Compat: integração entre os dois sistemas, com detalhes internos ainda não certificados.
- O sistema anterior de force-loading foi retirado pelo usuário em 01/12/2026; esta bridge integra o perfil vigente, ainda sem homologação.
- JourneyMap e integrações cartográficas não substituem a simulação física.

O modo contínuo não significa execução quando o Minecraft está fechado. Manter subnível ativo não é garantia de que todo terreno atravessado esteja gerado ou carregado a tempo.

## 3. Release 1.0.1

A nota oficial descreve pequenas alterações de metadata; não comprova novas correções de runtime em relação à versão anterior. Não atribuir correção de issues de alta velocidade do Power Loader à bridge sem teste.

## 4. QA e critérios de substituição

- [ ] Inspecionar manifesto, IDs, dependências e intervalos exatos; confirmar JAR local, hash e posição.
- [ ] Boot integrado/dedicado em Create 6.0.10, Aeronautics 1.3.3, Sable 2.0.5 e Power Loader 2.0.5.
- [ ] Confirmar modos da interface e persistência após restart.
- [ ] Testar aeronave autônoma fora da distância de simulação, sem jogador a bordo, em velocidades variadas.
- [ ] Confirmar simulação de motores, block entities, física e terreno novo; verificar retorno a chunks carregados e unload de chunks antigos.
- [ ] Testar desmontagem, retirada de loader, mudança de modo, save & quit e reabertura sem tickets órfãos.
- [ ] Medir impacto de desempenho; testar em cópia/mundo de QA.
- [ ] Testar a configuração vigente, sem os providers anteriores de force-loading; validar tickets e simulação.

Sem QA executado. Nenhum hook RPG certificado. Não vincular progressão a ticks de subníveis.

## Fontes

- [CurseForge — projeto, categorias e teste declarado](https://www.curseforge.com/minecraft/mc-mods/sable-power-loader-compat)
- [Arquivo 1.0.1 e changelog](https://www.curseforge.com/minecraft/mc-mods/sable-power-loader-compat/files/8962475)
- [Power Loader upstream](https://www.curseforge.com/minecraft/mc-mods/create-power-loader)
- [Sable upstream](https://www.curseforge.com/minecraft/mc-mods/sable)
- [Issue de armazenamento de subníveis](https://github.com/ryanhcode/sable/issues/1098) — relato em outra versão; não prova falha da combinação atual.
- [Índice mestre](../modlist.md)

**Organização documental concluída:** categorias e publicação oficial revalidadas em 01/12/2026; versão instalada confirmada pelo usuário. Metadata, hash, ordinal físico, inspeção binária e QA permanecem pendentes; o selo não homologa runtime.

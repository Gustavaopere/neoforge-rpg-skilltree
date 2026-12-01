# Create: Power Loader — 2.0.5-mc1.21.1

> **Instalação confirmada por declaração do usuário — 01/12/2026.** Versão 2.0.5 instalada; arquivo oficial corroborado no CurseForge. Selo ✅ atribuído à revisão documental concluída e à versão instalada declarada, conforme autorização expressa do usuário. Sem leitura do JAR local ou ordinal físico. Homologação em jogo pendente; este é o único dossier individual.

## Propriedades do registro

- **Mod:** Create: Power Loader — Lysine; CurseForge 936020.
- **Arquivo JAR oficial:** `create_power_loader-2.0.5-mc1.21.1.jar` — [file 8126570](https://www.curseforge.com/minecraft/mc-mods/create-power-loader/files/8126570), Release NeoForge 1.21.1, 22/05/2026.
- **Versão instalada declarada:** 2.0.5; metadata, mod ID, hash e ordem física aguardam inspeção do JAR local.
- **Ambiente:** Client & Server.
- **Licença informada no CurseForge:** MIT; conferir licença do source exato e condições de distribuição antes de reutilizar código/assets.
- **Categorias oficiais CurseForge:** Addons + Create + Processing + Server Utility + Utility & QoL (consulta 01/12/2026).
- **Decisão:** Manter; substituição local declarada para chunk loading por mecânica industrial, sem necessidade de proteção territorial.
- **Estado da pesquisa:** descrição, catálogo, dependências publicadas, changelog e issues revisados; auditoria binária/source pin e QA pendentes.
- **Dependências:** Create obrigatório, versão 6.0.0+ para a linha 2.x segundo a publicação; JEI opcional nas relações oficiais. Índice registra Create 6.0.10 (#116), Aeronautics 1.3.3 (#117), Sable 2.0.5 (#486). A faixa efetiva do manifesto não foi extraída.

## 1. Função e superfície operacional

Adiciona dois blocos de chunk loading: Andesite (1 chunk) e Brass (área configurável de 1×1 a 5×5, até 25 chunks). A publicação descreve uso em bases fixas, trens, contraptions e estações; controles e parâmetros de servidor permitem gerenciar carregamento e descarregamento. Possui cenas Ponder e receitas fornecidas pelo mod. Não exige editar receitas para utilizar o conteúdo padrão. A Wiki detalha uso em solo, trens, estações e contraptions; suas páginas anteriores à linha 2.x não são prova de comportamento exato da build atual.

## 2. Autoridade e compatibilidade

Power Loader é responsável por seus blocos e política de tickets; Create continua responsável por rotação, contraptions e trens. Sable/Aeronautics continuam responsáveis por geometria, persistência e simulação física dos subníveis. O [addon Sable Power Loader Compat](../Addons%20%2B%20Create/%E2%9C%85-sable-power-loader-compat%20v1.0.1.md) é a bridge de simulação a avaliar; manter chunk de terreno carregado não garante que um subnível móvel continue simulado.

A substituição do sistema anterior de force-loading foi realizada pelo usuário em 01/12/2026. Power Loader e a bridge Sable passam a compor o perfil vigente; registrar tickets e seu descarregamento durante o QA. Chunky #093 é pregenerator, não substituto.

## 3. Publicações relevantes para 1.21.1

| Versão | Evidência de alteração |
|---|---|
| 2.0.0 | Linha Create 6; versão antiga Create 0.5.1 não suportada. |
| 2.0.1 | Corrige registro de stress que afetava outros blocos cinéticos. |
| 2.0.2 | Corrige render do núcleo em contraptions. |
| 2.0.3 | Corrige crash de Ponder ligado a tanques. |
| 2.0.4 | Corrige compatibilidade Sable/Create: Simulated. |
| 2.0.5 | Corrige retenção indevida de chunks em contraptions Sable (#78) e compatibilidade com mods que modificam trens (#67). |

Changelog upstream; não se afirma inspeção das builds anteriores nem que foram instaladas.

## 4. Riscos e gates

Issues públicas #80 (alta velocidade), #81 (comportamento Sable), #76 (coordenadas de subníveis/terreno) e #87 (carregamento no startup) são relatos, não falhas reproduzidas na instância. A bridge não comprova correção de todos esses casos. Limitar quantidade/área de loaders; medir TPS/MSPT e tickets em comparação com a baseline, sem prometer ganho. Mundo single-player só processa enquanto servidor integrado executa; sem processamento após fechar o jogo.

- [ ] Confirmar manifest, dependências, mod ID, SHA e posição física do JAR.
- [ ] Boot cliente e servidor; JEI, receitas nativas e Ponder.
- [ ] Fábrica fixa: ativar/desativar, sair da distância de simulação, verificar progresso e unload.
- [ ] Trem autônomo: percurso, estação, mudança de dimensão se aplicável, unload.
- [ ] Contraption convencional: montagem, movimento, desmontagem.
- [ ] Subnível Sable: testes com bridge, sem jogador a bordo, velocidades variadas e terreno novo.
- [ ] Save/restart, shutdown limpo, remoção de loader e ausência de tickets órfãos.
- [ ] Validar o novo conjunto já instalado; comparar métricas com baseline anterior somente se disponível.

## 5. Integração RPG

Não conceder XP por tick de chunk carregado. Se houver quest de engenharia, usar evento confirmado de construção/ativação ou resultado de transporte, deduplicado pelo serviço canônico. Nenhuma API/hook foi certificada para este JAR.

## Fontes

- [CurseForge — projeto e categorias](https://www.curseforge.com/minecraft/mc-mods/create-power-loader)
- [Arquivo oficial](https://www.curseforge.com/minecraft/mc-mods/create-power-loader/files/8126570)
- [Relações](https://www.curseforge.com/minecraft/mc-mods/create-power-loader/relations/dependencies)
- [Source](https://github.com/hlysine/create_power_loader) · [Changelog](https://github.com/hlysine/create_power_loader/blob/main/CHANGELOG.md) · [Wiki](https://github.com/hlysine/create_power_loader/wiki)
- [Issue #80](https://github.com/hlysine/create_power_loader/issues/80) · [#81](https://github.com/hlysine/create_power_loader/issues/81) · [#76](https://github.com/hlysine/create_power_loader/issues/76) · [#87](https://github.com/hlysine/create_power_loader/issues/87)
- [Índice mestre](../modlist.md)

**Organização documental concluída:** categorias e publicação oficial revalidadas em 01/12/2026; versão instalada confirmada pelo usuário. Metadata, hash, ordinal físico, inspeção binária e QA permanecem pendentes; o selo não homologa runtime.

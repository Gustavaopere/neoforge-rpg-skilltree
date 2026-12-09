# Excalibur | Just Enough Items (JEI) Support — 1.6

> **Estado vigente — 08/12/2026:** versão 1.6 declarada instalada pelo usuário, ZIP `Excalibur-Jei-Support-1.6.zip`, [CurseForge 9426936](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9426936), Release de 03/11/2026, inclui Minecraft 1.21.1. Última captura física: 1.4; sem inspeção local, QA ou paridade Notion. As seções históricas abaixo preservam a pesquisa e não substituem esta declaração. A sincronização de versão não concede selo.

- **Banco de origem:** Auditoria Mestre da Modlist — NeoForge 1.21.1
- **Estado no pack na exportação:** Instalado — Dossiê completo
- **Tipo de conteúdo:** Resource Pack, Addon
- **Arquivo declarado instalado:** `Excalibur-Jei-Support-1.6.zip`
- **Versão 1.21.1 declarada:** 1.6
- **Data da exportação:** 2026-09-11
- **Status de auditoria atual:** BLOQUEADO — a fonte canônica integral do Notion não está acessível para o re-fetch 1:1 atual; `✅-` removido até nova validação.

## Autoridade e limite físico na exportação

- O dossiê Notion registra `Excalibur Jei Support 1.4.zip` como fisicamente confirmado por captura da pasta Resource Packs do perfil em 08/09/2026.
- A modlist física atual de 29/09/2026 confirma `jei-1.21.1-neoforge-19.56.0.440.jar`, mod id `jei`, runtime `19.56.0.440`.
- Um guia descritivo anterior ainda cita JEI `19.44.0.406`; essa referência é stale perante a modlist física e não é usada como autoridade de versão nesta exportação.
- O projeto também menciona addons como Just Enough Resources e Just Enough Professions, mas essas menções não são convertidas em presença física por inferência.

## Propriedades do banco

- **Mod:** Excalibur | Just Enough Items (JEI) Support
- **Arquivo ZIP declarado instalado:** `Excalibur-Jei-Support-1.6.zip`
- **Tipo de conteúdo:** Resource Pack, Addon
- **Versão 1.21.1 declarada:** 1.6
- **Estado no pack:** instalado conforme declaração do usuário de 08/12/2026; integrado ao GitHub documentalmente.
- **Estado da pesquisa:** publicações 1.4 Hotfix 1, 1.5 e 1.6 previamente auditadas; 1.5/1.6 revalidadas nas fichas oficiais; sem paridade Notion ou QA.
- **Decisão:** Manter
- **Categoria:** Visual, Compat, QoL
- **Função:** Support pack visual para JEI que redesenha GUIs e elementos do ecossistema JEI na estética Excalibur sem alterar recipes, ingredient indexing ou lookup.
- **Dependências:** Excalibur base + Just Enough Items; índice documental atual registra JEI 19.76.1.484. Nenhuma faixa mínima exata comprovada para os assets 1.6. O projeto também referencia addons JEI, mas somente os fisicamente presentes devem ser tratados como ativos.
- **Sobreposição:** Conflito potencial com Mandala's GUI, dark-mode compats e outros packs que alterem JEI GUI/sprites. Prioridade de resource packs decide a apresentação.
- **Compatibilidade/Riscos:** 1.6 atualiza assets JEI/JER e pack format; a faixa de versões dos providers e o valor exato de pack format não foram inspecionados. O hotfix 1.4 corrigiu diferenças de caminhos de textura; a 1.6 menciona correções para 26.1.2 e outras versões, sem atribuição específica de delta a 1.21.1. Pode colidir com Mandala's GUI e outros GUI packs nos mesmos sprites/elements; addons JEI citados pelo projeto não são presumidos presentes sem confirmação física.
- **Observações:** ZIP atual declarado `Excalibur-Jei-Support-1.6.zip`; `Excalibur Jei Support 1.4.zip` é somente a última evidência física histórica. O pack não altera receitas nem indexação.
- **Procedência:** declaração do usuário 08/12/2026; [CurseForge 9426936](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9426936); captura de 08/09/2026 preservada como histórica.
- **Fonte:** https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support
- **Atualização/Status:** 08/12/2026 — 1.4 → 1.6 declarada instalada; sincronização de versão separada da certificação, que permanece bloqueada.
- **Histórico da decisão:**
- **Data da última decisão:** 2026-09-07

# Dossiê operacional — padrão Alex's Mobs

> Os dados de versão física, decisões de instalação e QA das seções seguintes são registros históricos anteriores à declaração de 08/12/2026. As recomendações de não alterar a versão por ausência de captura não se aplicam à sincronização documental declarada.

> **Resource pack físico confirmado:** `Excalibur Jei Support 1.4.zip`, versão `1.4`, com suporte explícito a Minecraft 1.21.1. O alvo físico atual é JEI `19.56.0.440`.

## 1. Papel e authority
Excalibur | Just Enough Items (JEI) Support redesenha a apresentação do JEI e de superfícies compatíveis para o estilo Excalibur. **JEI** continua authority de ingredient indexing, recipe lookup, categories, transfer helpers e demais funções.

## 2. Cobertura publicada
O upstream descreve o suporte como redesign de **GUIs e elementos** do pacote JEI suportado. O projeto também referencia integrações como Just Enough Resources e Just Enough Professions; esses addons não são considerados presentes sem confirmação física própria.

## 3. Build 1.4 e boundary beta
A release `1.4` é específica para 1.21.1. O changelog oficial informa atualização para a **versão beta do JEI**, portanto a compatibilidade deve ser validada contra o JEI físico `19.56.0.440`.

## 4. Load order e GUI stack
O pack deve ficar acima do Excalibur base. Mandala's GUI e seus compats podem tocar sprites, backgrounds ou widgets equivalentes; nos assets coincidentes, a prioridade de resource pack define o resultado.

## 5. Client e reload
É conteúdo client-side. Resource reload deve atualizar apenas GUI/sprites; recipe registry, ingredient data e funcionalidades de busca do JEI não podem mudar.

## 6. Riscos
1. Drift entre a beta alvo da v1.4 e JEI 19.56.0.440.
2. Outro GUI pack sobrescrever widgets/sprites.
3. Addon JEI não instalado ser confundido como coberto em runtime.
4. GUI scale causar clipping/contraste inadequado.
5. Resource reload manter sprite stale.

## 7. Matriz de testes
- [ ] Abrir ingredient list e recipe view do JEI.
- [ ] Testar várias categories e recipe layouts.
- [ ] Conferir search box, navigation e elementos redesenhados.
- [ ] Testar diferentes GUI scales.
- [ ] Comparar prioridade com Mandala's GUI.
- [ ] Resource reload sem missing sprites.
- [ ] Confirmar que pack on/off não altera recipes ou indexing.

Nenhum teste foi marcado como aprovado.

## 8. Evidências e limite
CurseForge oficial confirma v1.4 para 1.21.1, o redesign das GUIs/elements e a atualização para JEI beta. A ficha não presume presença de addons JEI apenas porque são citados pelo projeto.

> Boundary canônico: **JEI controla receitas e indexação; este support pack controla somente sua apresentação visual**.

## 9. Delta upstream 1.4 → 1.4 Hotfix 1 — não instalado (02/10/2026)

- **Instalado/documentado:** `Excalibur Jei Support 1.4.zip` / versão `1.4`.
- **Upstream atual específico para Minecraft 1.21.1:** `Excalibur Jei Support 1.4_Hotfix1.zip`, publicado em 27/09/2026, CurseForge file ID `8995031`.
- Não há outra release intermediária entre a 1.4 documentada e esse hotfix na lista pública para 1.21.1.
- O changelog do autor descreve o hotfix como resposta às **diferenças de paths de textures entre versões do JEI**.
- Isso é material para este pack porque o risco principal já documentado é justamente drift de paths/sprites entre a build visual e o JEI físico.

### Decisão de instalação

- Registrar o hotfix como upstream disponível, sem alterar a versão instalada.
- **Não renomear** o dossiê para Hotfix 1 sem evidência física de `Excalibur Jei Support 1.4_Hotfix1.zip` no perfil.

Fontes upstream:
- https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/8995031
- https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/all?version=1.21.1

## 10. Bloqueio de certificação Notion → GitHub — 02/10/2026

- A busca atual do workspace e a consulta estruturada da base não recuperaram uma ficha canônica **Excalibur | Just Enough Items (JEI) Support** que possa ser fetched integralmente.
- O dossiê GitHub existente foi preservado, a versão física/documentada 1.4 foi mantida e o hotfix posterior foi registrado separadamente.
- Sem a origem canônica do Notion, a paridade 1:1 exigida pelo protocolo não pode ser demonstrada nesta execução.
- Pelo protocolo fail-closed, este arquivo permanece **SEM `✅-`** até a fonte canônica estar acessível e ser revalidada integralmente.

## Auditoria incremental parcial — 21/11/2026 — Excalibur JEI Support 1.5 e 1.6

**Versão física registrada:** `Excalibur Jei Support 1.4.zip` / **1.4** (#26 do catálogo); **não atualizar ZIP nem basename**. A publicação posterior **1.4 Hotfix 1** (27/09/2026, [CurseForge 8995031](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/8995031)), com correções de caminhos de texturas entre versões JEI, foi auditada na seção 9. Agora foram conferidas individualmente as duas releases seguintes, ambas do projeto correto **Excalibur | Just Enough Items (JEI) Support**, sem confundir com suporte Excalibur para outros mods:

- **1.5 — 28/10/2026, Release:** [CurseForge file 9349419](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9349419), arquivo **`Excalibur Jei Support 1.5.zip`**, incluindo **Minecraft 1.21.1**. Changelog do autor: atualizações da compatibilidade visual com **JEI** e **Just Enough Resources (JER)**, além de **pack format**. A descrição não enumera novos asset paths nem determina faixas de versão de JEI/JER; não presumir compatibilidade total com a versão instalada sem comparação.
- **1.6 — 03/11/2026, Release:** [CurseForge file 9426936](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9426936), arquivo **`Excalibur-Jei-Support-1.6.zip`**, incluindo **Minecraft 1.21.1**. O autor volta a indicar atualização de JEI, addon JER e pack format; menciona hotfix para versões **26.1.2 e outras**, sem discriminar assets correspondentes à linha 1.21.1. Não atribuir conserto específico 26.1.2 a Minecraft 1.21.1. O autor informa, na mesma publicação, que conversou com a equipe do JEI e que o arquivo passou a funcionar nas versões suportadas; isso é **declaração de compatibilidade do autor**, não evidência de teste independente com JEI `19.56.0.440`, JER `1.6.0.17` e os demais ZIPs físicos do pack.

**Impacto de integração:** o perfil documenta JEI **19.56.0.440** e JER **1.6.0.17**, ambos mais antigos que as candidatas recentes descritas nos respectivos dossiers. As releases deste support pack são **somente assets visuais**, não atualizam nem satisfazem dependências Java do JEI/JER. Antes de trocar o ZIP, comparar `assets/`, `pack.mcmeta`, sprites/textures de JEI/JER, prioridade frente a Mandala's GUI e comportamento com os JARs reais; nenhum teste realizado.

**Certificação: BLOQUEADA, status preservado.** Este dossier está intencionalmente **sem prefixo `✅-`** devido à impossibilidade anterior de conferir paridade integral com o documento canônico do Notion. Verificar as publicações 1.5 e 1.6 **não resolve essa pendência histórica** e não autoriza conceder o prefixo. A auditoria dos **changelogs públicos conhecidos** 1.4 → 1.4 Hotfix 1 → 1.5 → 1.6 foi registrada, mas continuam pendentes a comparação de ZIPs, QA e o re-fetch/1:1 da ficha canônica. **Não retirar este RP da lista de pendências de auditoria** enquanto esses bloqueios permanecerem.

## Sincronização documental — 08/12/2026

A cadeia 1.4 → [1.4 Hotfix 1](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/8995031) → [1.5](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9349419) → [1.6](https://www.curseforge.com/minecraft/texture-packs/excalibur-jei-support/files/9426936) já estava documentada. A ficha 1.6 confirma ZIP, versão 1.21.1 e notas de JEI/JER/pack format. A ficha 1.5 foi recuperada no índice de pesquisa oficial; a abertura direta da ficha Hotfix 1 falhou, mantendo a evidência anterior. Nenhuma versão posterior identificada no projeto. Não foi possível recuperar o Notion; sem selo, sem comparação de ZIPs e sem QA. A fila de atualização declarada é distinta da fila de certificação.

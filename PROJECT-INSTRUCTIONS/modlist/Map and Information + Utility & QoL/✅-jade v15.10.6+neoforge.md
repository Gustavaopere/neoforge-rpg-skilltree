# Jade

## Propriedades do registro

- **Mod:** Jade
- **Arquivo JAR:** Jade-1.21.1-NeoForge-15.10.6.jar
- **Versão 1.21.1:** 15.10.6+neoforge
- **Categoria:** QoL
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://github.com/Snownee/Jade/tree/1.21-neoforge
- **Função:** Overlay extensível de contexto para blocos, entidades, fluidos e dados de mods, com providers/plugins que coletam informação e UI client-side que a apresenta sem substituir a authority de gameplay do mod-alvo.
- **Dependências:** NeoForge 1.21.1. Source exato 15.10.6 foi desenvolvido contra NeoForge 21.1.21. Pack usa 21.1.250. Addons físicos incluem Jade Sable Compat 1.3.0 e MineColonies Jade Crops 1.1.1300; Create Aeronautics está presente e recebe compat melhorada na 15.10.6.
- **Compatibilidade/Riscos:** Overlay/plugin framework. Riscos: provider server data stale, codec/registry de fluidos, render-state leakage, addon API drift, target/raycast mismatch e informações duplicadas por plugins. 15.10.6 melhora Create Aeronautics; 15.10.5 corrige blend/depth state após overlay.
- **Sobreposição:** Pode sobrepor visualmente outros overlays WAILA-like, mas JEI/JEED têm função distinta. Addons devem contribuir dados via Jade sem manter segunda truth de bloco/entity state.
- **Observações:** Runtime físico `15.10.6+neoforge` permanece a build correta para Minecraft 1.21.1. Atualizações recentes do projeto são de outras linhas de Minecraft e não substituem esta versão.
- **Procedência:** modlist(1).txt física anexada e reconferida em 25/09/2026 + CurseForge oficial Jade file 8591319 `[NeoForge 1.21.1] 15.10.6`, release de 06/08/2026 + source oficial Snownee/Jade branch 1.21-neoforge e changelog 15.10.5/15.10.6 já auditados. Matriz física atual usa NeoForge 21.1.250.
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 25/09/2026 — Jade 15.10.6+neoforge/JAR físico reconfirmado; fluid registry encoding, Create Aeronautics compatibility, render-state regression, addon/provider authority, lifecycle, riscos e testes preservados; loader físico reconciliado para NeoForge 21.1.250.
- **Data da última decisão:** 2026-08-26

> **Autoridade física atual — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #347: JAR `Jade-1.21.1-NeoForge-15.10.6.jar`, mod id `jade`, runtime `15.10.6+neoforge`, SHA-1 `88ee316e68900080b017f60c12162e2731924cf8`.

<callout icon="🔎" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `Jade-1.21.1-NeoForge-15.10.6.jar`, mod id `jade`, metadata `15.10.6+neoforge`. O source oficial branch `1.21-neoforge` declara `mod_version=15.10.6`; esta ficha é source-pinned.
</callout>
## 1. Papel e authority
Jade é um overlay contextual extensível para blocos, entidades, fluidos e dados fornecidos por mods. Ele apresenta informação; não é owner de energia, inventário, health, crop state, machine progress ou physics state que exibe. O provider real continua authority.
## 2. Arquitetura client/server
O cliente identifica o alvo e renderiza o overlay. Informações que dependem de state não disponível ou não confiável no cliente podem ser fornecidas/sincronizadas pelo servidor. Gameplay state nunca deve ser deduzido apenas do texto/ícone mostrado no HUD.
## 3. Providers e addons
Jade expõe API para addons/providers contribuírem dados. O pack contém **Jade Sable Compat 1.3.0** e **MineColonies Jade Crops 1.1.1300**. Esses addons ampliam o que Jade sabe apresentar; não duplicam o core nem transferem ownership dos sistemas Sable/MineColonies.
## 4. Blocos, entidades e fluidos
O overlay pode exibir nome/estado contextual de targets e extensões modded. A 15.10.6 corrige especificamente fluidos que precisam de registries durante encoding, tornando codec/registry context uma regression boundary real para tanks e fluid providers modded.
## 5. Create Aeronautics — 15.10.6
O changelog exato registra **improved compatibility with Create Aeronautics**. Como Create Aeronautics/Sable estão ativos no pack, mirar blocos/máquinas em structures/sublevels móveis é regression gate concreto. Não generalizar a correção para compatibilidade perfeita de todos os addons Aeronautics.
## 6. Render-state boundary — 15.10.5
A linha imediatamente anterior passou a desabilitar blend e depth test depois que o overlay termina de renderizar, corrigindo leakage de estado gráfico. Esse comportamento permanece relevante na 15.10.6: Jade não deve deixar GUI/world rendering subsequente com state contaminado.
## 7. Target resolution
Raycast/target selection pode ser afetado por portais, ships, reach e camera mods. Jade deve exibir o target realmente resolvido, mas uma UI incorreta não pode modificar o servidor. Em Sable/sublevels, validar coordenadas/transform do bloco físico sob a mira.
## 8. Data freshness
Dados server-sourced precisam corresponder ao target atual. Trocar rapidamente de bloco, fechar container, atravessar dimensão ou descarregar chunk não pode deixar tooltip de state antigo sendo apresentado como atual. Addons precisam invalidar/cachear corretamente.
## 9. Configuração e UX
Jade possui opções client-side para apresentação e habilitação de componentes. Valores locais não são state compartilhado; dois clientes podem mostrar níveis diferentes de informação. Isso não deve mudar gameplay ou permissões do servidor.
## 10. Lifecycle
Validar client boot, join/leave, mudança de dimensão, resource reload, config changes, addon registration, chunk/sublevel unload e troca rápida de targets. Providers que dependem de server data devem reconstruir context após reconnect.
## 11. Multiplayer
Jogadores podem ter configurações visuais distintas. Informações sensíveis ou server-only só devem ser enviadas quando o provider realmente permite. O overlay não é mecanismo de autorização: mostrar um inventory count não concede acesso ao inventory correspondente.
## 12. Riscos técnicos
- server data stale ou associado ao target errado;
- fluid codec sem registry context;
- render state vazando após overlay;
- addon compilado contra API diferente;
- duplicação de linhas/componentes por dois addons;
- raycast incorreto em portal/ship/sublevel;
- client config interpretada como gameplay rule;
- Create Aeronautics compat regressar após update unilateral.
## 13. Matriz de testes obrigatória
- [ ] Cliente + dedicated server iniciam com Jade 15.10.6 e addons físicos.
- [ ] Blocos/entities vanilla e modded exibem target correto.
- [ ] Fluids que exigem registry encoding aparecem sem erro.
- [ ] Tanks/máquinas modded não exibem valores stale após mutation.
- [ ] Jade Sable Compat resolve blocos em craft/sublevel móvel.
- [ ] Create Aeronautics regression 15.10.6 é exercitada no stack atual.
- [ ] MineColonies crops exibem dados sem alterar crop state.
- [ ] Resource reload/config changes não duplicam providers.
- [ ] Overlay não deixa blend/depth corruption em render subsequente.
- [ ] Reconnect/dimension transfer limpa cache do target anterior.
## 14. Evidências e limites
- **Modlist física:** filename/mod id/runtime e addons atuais.
- **Source oficial:** branch `1.21-neoforge`, `mod_version=15.10.6`.
- **CurseForge/changelog:** file 8591319; fluid encoding e Create Aeronautics fix na 15.10.6; render-state fix na 15.10.5.
- **Limite:** conteúdo exibido por cada addon depende de suas APIs/configs; não foi inventada uma lista universal de componentes.
- **Runtime:** nenhum teste acima foi executado nesta catalogação.


## Revalidação de publicação — 08/12/2026

O [catálogo filtrado Minecraft 1.21.1](https://www.curseforge.com/minecraft/mc-mods/jade/files/all?page=1&version=1.21.1) e [arquivo NeoForge 8591319](https://www.curseforge.com/minecraft/mc-mods/jade/files/8591319) continuam identificando 15.10.6 (`Jade-1.21.1-NeoForge-15.10.6.jar`) como a publicação mais recente localizada para este alvo. Metadata histórica 15.10.6+neoforge preservada; nenhuma versão posterior aplicável localizada. Sem mudança de versão, renomeação ou novo QA. A confirmação do usuário mantém o inventário sincronizado.

# JourneyMap Integration

> **Perfil vigente — 01/12/2026:** a integração com claims do provider anterior está inativa após sua remoção declarada pelo usuário. JourneyMap Integration permanece para Waystones e funções próprias. [Relações oficiais](https://www.curseforge.com/minecraft/mc-mods/journeymap-integration/relations/dependencies): JourneyMap obrigatório; integrações com os demais providers opcionais. QA client-side sem o provider de claims pendente.

## Propriedades do registro

- **Mod:** JourneyMap Integration
- **Arquivo JAR:** jmi-neoforge-1.21.1-1.9.jar
- **Versão 1.21.1:** 1.21.1-1.9
- **Categoria:** Compat, QoL
- **Decisão:** Sem decisão
- **Estado da pesquisa:** Verificado
- **Estado no pack:** Integrado ao Github
- **Fonte:** https://www.curseforge.com/minecraft/mc-mods/journeymap-integration/files/6508946
- **Função:** Bridge client-side para JourneyMap que projeta dados de FTB Chunks e Waystones no mapa sem assumir ownership de claims, teams ou waystones.
- **Dependências:** JourneyMap obrigatório. Pack físico: JourneyMap 1.21.1-6.0.8. Integração ativa prevista: Waystones 21.1.45. A integração opcional de claims está inativa no perfil vigente. JMI 1.9 exige JourneyMap 6.0.0.beta45+ para os labels de overlay do FTB Chunks.
- **Compatibilidade/Riscos:** Client-side integration. Riscos: overlays/labels stale após mudança de team color ou unclaim, marker de Waystone órfão após remoção, coordinate/dimension mismatch e API drift do JourneyMap. Não criar segunda autoridade de claims ou teleport.
- **Sobreposição:** Complementa JourneyMap, FTB Chunks e Waystones; não substitui nenhum deles. A informação de claim/waystone exibida no mapa deve refletir o provider original e nunca ser tratada como ledger independente.
- **Observações:** JMI 1.9 continua atual para Minecraft 1.21.1. O core JourneyMap físico está em 6.0.8 e Waystones em 21.1.45; qualquer atualização futura desses providers permanece version gate para esta bridge e exige smoke test dos overlays.
- **Procedência:** modlist(1).txt física anexada e reconferida em 25/09/2026 + CurseForge/Modrinth oficiais JourneyMap Integration 1.9 NeoForge 1.21.1 + changelog 1.9 já auditado. Matriz física reconciliada com JourneyMap 6.0.8, FTB Chunks 2101.1.22 e Waystones 21.1.45.
- **Atualização/Status:** PADRÃO ALEX'S MOBS REVALIDADO EM 25/09/2026 — JourneyMap Integration 1.21.1-1.9/JAR físico reconfirmado; FTB Chunks/Waystones overlays, JourneyMap API boundary, client lifecycle, stale-marker risks e testes preservados; providers físicos reconciliados para JourneyMap 6.0.8 e Waystones 21.1.45.
- **Data da última decisão:** 2026-08-26

> **Autoridade física atual — 25/09/2026.** `modlist(1).txt` contém 587 entradas top-level incluindo o modloader; este item ocupa a ordem física #351: JAR `jmi-neoforge-1.21.1-1.9.jar`, mod id `jmi`, runtime `1.21.1-1.9`, SHA-1 `b49a9afa0685af95baf76931c05ce43979ce744a`.

<callout icon="🗺️" color="blue_bg">
	**ESCOPO CANÔNICO.** Runtime físico: `jmi-neoforge-1.21.1-1.9.jar`, mod id `jmi`, versão `1.21.1-1.9`. Release NeoForge 1.21.1 oficial. É uma bridge client-side para JourneyMap; claims, teams e waystones continuam pertencendo aos seus providers.
</callout>
## 1. Papel e authority
JourneyMap Integration conecta JourneyMap a dados de outros mods. No pack vigente, a integração concreta relevante é **Waystones 21.1.45**; a integração de claims descrita abaixo é capacidade upstream opcional, não conteúdo ativo. JMI controla somente a tradução/apresentação desses dados no mapa.
## 2. Dependência JourneyMap
JourneyMap é requisito obrigatório. O pack usa JourneyMap 6.0.8. A release 1.9 documenta JourneyMap 6.0.0.beta45 como mínimo para o novo render de labels de FTB Chunks, portanto a versão física atual está além desse gate.
## 3. Integração opcional de claims (upstream, inativa no perfil)
JMI pode mostrar claims/territórios do FTB Chunks no mapa. O owner do claim, team membership, permissões e mutation de claim continuam no FTB Chunks/FTB Teams; JMI não deve manter uma segunda verdade persistente.
## 4. Claiming mode e overlays
A 1.9 melhora o modo de claiming e otimiza como labels de overlay são renderizados no cliente. O mesmo changelog corrige overlay color que não atualizava após mudança da cor do time. Esses três pontos são regression gates da build instalada.
## 5. Waystones
Waystones é integração suportada. Marcadores podem representar waystones no JourneyMap, mas teleport, ativação, ownership e permissões continuam no mod Waystones. Um marker visível não prova que o teleport esteja permitido ou que a waystone ainda exista.
## 6. Lifecycle de marcadores
Validar quebra/remoção de waystone, troca de dimensão, reconnect e reload de mapa sem o provider opcional de claims. Dados stale devem desaparecer quando o provider deixa de expô-los.
## 7. Client / server
O projeto classifica a build como client-side. O cliente renderiza overlays/markers a partir de dados disponíveis/sincronizados pelos providers. Nenhuma alteração persistente em claims ou waystones deve ser liquidada por um evento puramente visual de JMI.
## 8. Coordenadas e dimensões
Waypoints/overlays precisam manter dimension e coordenadas corretas. Mods de portal, sublevel ou physics podem produzir contextos visuais especiais; JMI não deve converter coordenadas locais em world coordinates sem suporte explícito.
## 9. Relação com JourneyMap API
A integração depende da API de JourneyMap para overlays/markers. Atualizar JourneyMap isoladamente é version gate: mudança de API pode quebrar render, labels ou lifecycle mesmo sem alterar FTB Chunks/Waystones.
## 10. Riscos técnicos
- overlay de claim stale após unclaim;
- cor de team não atualizar;
- marker de waystone órfão;
- dimensão/coordenada errada;
- duplicate overlay por registro repetido;
- API drift do JourneyMap;
- confundir marker com autoridade de teleport/claim;
- cache client-side sobreviver a reconnect indevidamente.
## 11. Matriz de testes obrigatória
- [ ] Cliente inicia com JMI 1.9 + JourneyMap 6.0.8.
- [ ] Cliente inicializa sem o provider opcional de claims.
- [ ] Nenhum overlay de claims órfão permanece no perfil atual.
- [ ] Alterar cor do team atualiza overlay corretamente.
- [ ] Labels não causam regressão severa de FPS no mapa carregado.
- [ ] Waystone criada/removida atualiza marker sem órfão.
- [ ] Troca de dimensão mantém marker no dimension correto.
- [ ] Reconnect limpa cache incompatível.
- [ ] JMI não altera ownership/permissões dos providers.
- [ ] Update futuro de JourneyMap é bloqueado até smoke test da bridge.
## 12. Evidências e limites
- **Modlist física:** JAR/mod id/version e versions atuais de JourneyMap/FTB Chunks/Waystones.
- **CurseForge/Modrinth oficiais:** release 1.9, ambiente client-side, support matrix e changelog.
- **Limite:** configurações locais de JMI/JourneyMap não foram fornecidas; não se afirma quais overlays estão habilitados na sessão do usuário.
- **Runtime:** nenhum teste acima foi executado nesta catalogação.

## Atualização upstream e gate de manutenção — 11/10/2026

**Estado upstream:** release NeoForge Minecraft 1.21.1 **`1.9.1`** publicada em 10/10/2026, file ID **9121304**, `jmi-neoforge-1.21.1-1.9.1.jar`; último JAR físico documentado segue `jmi-neoforge-1.21.1-1.9.jar` (**1.9**). **Mudanças oficiais:** port da melhoria de performance de FTB Chunks da linha MC 1.20.1 para 1.21 e atualização para a release mais recente de JourneyMap; suporte divulgado a FTB Chunks e Waystones. **Gate:** comparar requisitos exatos de JourneyMap da nova build com 6.0.8 do snapshot, medir rendering/labels e múltiplos claims, color update, waystones, dimension, relog, perda de markers e smoke client. Nenhuma instalação ou teste foi comprovado. **Fonte:** https://www.curseforge.com/minecraft/mc-mods/journeymap-integration/files/9121304

> **Autoridade e limites:** revisão documental baseada no último inventário físico histórico, sem novo dump de JARs/SHA e sem testes in-game nesta execução. Não alterar versão instalada, filename ou modlist sem evidência física atual.

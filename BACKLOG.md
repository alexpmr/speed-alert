# Backlog — PT2VHF Speed Alert

Itens registrados a partir de relatos de testadores e do mantenedor. Não implementar até o pedido de versão nova
(regras do mantenedor em `alexpmr/PT2VHF-Site/CLAUDE.md`).

## Pendentes

### Tirar do app a opção de relatar erro de mapa ou de limite (08/12/2026)

- **Pedido do mantenedor:** remover a opção de informar erro no mapa ou na velocidade. Uma forma viável de receber esses
  relatos será estudada depois; até lá o app não oferece o recurso.
- **Onde está (Android):**
  - botão "Marcar erro" na linha de coordenadas da tela principal (`MainActivity.kt`, `markError()`);
  - seção "Relatos de erro" em Configurações (`SettingsActivity.kt`), que abre `ReportsActivity.kt`;
  - `Reports.kt`, que guarda os relatos no aparelho e publica notas no OpenStreetMap;
  - texto da opção "Mostrar coordenadas GPS e \"Marcar erro\"" em Configurações e o aviso inicial
    (`StartupDisclaimer.kt`), que citam os relatos.
- **iPhone:** a versão iOS não tem o recurso; nada a mudar lá.
- **Textos fora do app que também citam o recurso:** política de privacidade (`docs/PRIVACY_POLICY.md` e
  `docs/privacidade.html`, seção "Relatos de erro"), e-mail de boas-vindas (`docs/play-store/email-boas-vindas-testador.md`)
  e a ficha da Play Store, se mencionar.
- **Critérios de aceite:**
  - a tela principal não mostra "Marcar erro", e as coordenadas continuam funcionando (tocar copia);
  - Configurações não tem mais "Relatos de erro";
  - o app não faz nenhuma chamada à API de notas do OpenStreetMap;
  - relatos já guardados no aparelho são apagados ou ignorados sem erro após a atualização;
  - política de privacidade e textos de ajuda atualizados na mesma versão;
  - testes e build do flavor Play passam no CI.
- **Depois:** definir com o mantenedor como os usuários poderão relatar limites errados (por exemplo, e-mail ou
  formulário no site) antes de criar outra forma no app.

## Concluídos

Nenhum ainda.

## Não serão tratados

Erros de limite ou de via vêm dos dados do OpenStreetMap, de onde sai a base offline. Decisão do mantenedor
(08/12/2026): o app não corrige esses dados; a base acompanha o OSM nas regerações mensais. Os relatos ficam aqui
como registro.

### [Não será tratado] Limite errado na Av. das Nações, em frente à PGR (Brasília) — 80 km/h no app, 60 km/h na via (24/11/2026)

- **Relato:** Leandro Gonçalves (testador, e-mail de 23/11/2026): o limite do trecho da Avenida das Nações em frente à
  Procuradoria-Geral da República foi reduzido para 60 km/h há alguns meses, mas o app ainda mostra 80 km/h.
- **Causa provável:** o `maxspeed` desse trecho no OpenStreetMap ainda está em 80, e a base offline (`data/osm-db.lock`,
  workflow `osm-database.yml`) vem do OSM.
- **Resolver:** conferir o trecho no OSM; corrigir o `maxspeed` para 60 (com fonte) ou, se a correção no OSM não for
  possível a tempo, prever uma lista local de correções aplicada na geração da base. Regerar a base e validar o ponto.

### [Não será tratado] Via não reconhecida no Setor Bancário Sul, pista em frente à matriz da Caixa (Brasília) (24/11/2026)

- **Relato:** Leandro Gonçalves (mesmo e-mail): ao entrar no Setor Bancário Sul, na pista em frente à matriz da Caixa
  Econômica Federal, o app não reconheceu a via.
- **Causa provável:** via ausente na base offline (tipo de via filtrado na geração da base) ou sem `maxspeed` no OSM.
- **Resolver:** localizar a via no OSM, ver se ela entra no filtro da base e se tem limite; ajustar o filtro ou os dados,
  regerar a base e validar o ponto.

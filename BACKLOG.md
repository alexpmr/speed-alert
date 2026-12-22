# Backlog — PT2VHF Speed Alert

Itens registrados a partir de relatos de testadores e do mantenedor. Não implementar até o pedido de versão nova
(regras do mantenedor em `alexpmr/PT2VHF-Site/CLAUDE.md`).

## Pendentes

### Bolha flutuante sobre outros apps (1.0.13) (08/12/2026)

- **Ideia:** um pequeno velocímetro com o limite da via por cima do Waze ou do Google Maps.
- **Pontos a decidir:** permissão de sobrepor outros apps (o usuário libera), posição e tamanho da bolha, toque para
  abrir o app, e se ela aparece só com o monitoramento ativo. Conferir a política do Play para `SYSTEM_ALERT_WINDOW`.
- **Critérios de aceite:** a bolha mostra velocidade e limite atualizados, pode ser movida e desligada em
  Configurações, e some quando o monitoramento para.

### Ligar e desligar com o Bluetooth do carro (1.0.13) (08/12/2026)

- **Ideia:** o monitoramento começa quando o celular conecta a um aparelho Bluetooth escolhido (o som do carro) e para
  quando desconecta.
- **Pontos a decidir:** escolha do aparelho em Configurações, permissão `BLUETOOTH_CONNECT` (Android 12+), limites
  do Android para iniciar serviço de localização em segundo plano.
- **Critérios de aceite:** com a opção ligada, conectar ao aparelho escolhido inicia o monitoramento e desconectar
  para; com a opção desligada, nada muda.

## Na versão 1.0.12 (branch `fix/1.0.10`, aguardando lançamento)

### [Feito] Atualizar ao abrir o app (22/12/2026)

- **Pedido do mantenedor:** atualização automática ao iniciar.
- **Antes:** desde a 1.0.7, o app oferecia baixar em segundo plano, no máximo uma vez a cada 24 h, e depois pedia
  para reiniciar.
- **Agora (versão do Play):** ao abrir, antes de o monitoramento começar, aparece a tela de atualização do próprio
  Play; aceitando, ele baixa, instala e reabre o app. Uma versão já baixada é instalada na abertura, sem perguntar.
- **Segurança:** com o monitoramento ligado, nada toma a tela; vale a regra antiga (segundo plano, reinício só parado).
- **Limites:** o Play exige um toque para aceitar; quem recusa usa o app normalmente e vê o aviso na próxima abertura.
  Só funciona em instalação feita pelo Play. O APK antigo do site e o iPhone não mudaram.
- **Falta conferir em aparelho:** só dá para ver o aviso com a 1.0.12 instalada e uma versão maior publicada.

## Na versão 1.0.11 (mesmo branch; a 1.0.12 inclui tudo)

### [Feito] Nome curto embaixo do ícone: "Speed Alert" (14/12/2026)

- **Pedido do mantenedor:** no aparelho, embaixo do ícone, trocar "PT2VHF Speed Alert" por só "Speed Alert", porque
  o nome longo fica cortado. Só no ícone.
- **O que não muda:** nome na loja (Play e App Store), pacote, ícone, site e textos dentro do app.
- **Android:** `android:label="Speed Alert"` na `SplashActivity` (a atividade do ícone) em `AndroidManifest.xml`; o
  `android:label` do `<application>` continua "PT2VHF Speed Alert" (Configurações > Apps e notificações).
- **iPhone:** `CFBundleDisplayName` = "Speed Alert" em `ios/SpeedAlertIOS/Resources/Info.plist`. No iPhone esse
  nome também aparece nos avisos de permissão e em Ajustes; o `CFBundleName` fica como está.
- **Critérios de aceite:** depois de instalar, a tela inicial mostra "Speed Alert" embaixo do ícone no Android e no
  iPhone; a ficha do Play continua "PT2VHF Speed Alert".

### [Feito] Tirar da tela principal a fonte "OSM" e o bloco (14/12/2026)

- **Pedido do mantenedor:** tirar a informação do OSM e do bloco que aparece abaixo do nome da via.
- **Só visual:** nenhuma funcionalidade muda. Busca do limite, alertas, base offline, download de blocos e áreas
  continuam iguais; só o texto da fonte deixa de aparecer na tela principal.
- **Onde está:**
  - Android: linha `roadSource` da tela principal (`MainActivity.kt`), com o texto montado em `Roads.resolve`
    (`"OSM OFFLINE • " + rótulo da base`, por exemplo "OSM OFFLINE • bloco s16w048", "OSM OFFLINE • Centro-Oeste"
    ou "OSM OFFLINE • OpenStreetMap"; rótulos em `Roads.regionLabel`).
  - iPhone: o mesmo texto como "OSM • DF e entorno" / "OSM • OpenStreetMap" (`OfflineRoads.swift`). Muda junto
    (confirmado pelo mantenedor em 14/12/2026); o crédito do OSM já está nas Configurações do iPhone.
- **Manter:** os avisos de estado que usam a mesma linha ("AGUARDANDO DIREÇÃO GPS", "VIA AMBÍGUA",
  "VIA OU LIMITE NÃO CADASTRADO", "REGIÃO SEM BASE OFFLINE", erros da base). Sem via identificada, a linha continua
  explicando o motivo.
- **Crédito do OpenStreetMap:** a licença ODbL exige atribuição. No Android essa linha é hoje o único crédito dentro
  do app, então incluir "Dados de vias: © OpenStreetMap contributors (ODbL 1.0)" em Configurações, como já existe no
  iPhone.
- **Critérios de aceite:**
  - com via identificada, a tela mostra o nome da via sem "OSM" nem bloco ou região;
  - os avisos de estado continuam aparecendo na mesma posição;
  - Configurações mostra o crédito do OpenStreetMap;
  - testes e build passam no CI.

## Na versão 1.0.10 (mesmo branch; a 1.0.11 inclui tudo)

### [Feito] Tirar do app a opção de relatar erro de mapa ou de limite (08/12/2026)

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

### [Feito] Tirar as estatísticas de instalações do APK do site (08/12/2026)

- A seção "Instalações e países" saiu do site; o app deixou de enviar UUID e versão a `speed_activity.php`.
- O app apaga o UUID antigo na primeira abertura. A checagem de atualizações do APK do site continua.
- `speed_stats.php` e `speed_activity.php` continuam no servidor; apagar é decisão do mantenedor.

### [Feito] Testes da escolha da via (08/12/2026)

- Regras de distância, direção e via ambígua extraídas para `RoadMatcher`, com testes unitários.

### Ao lançar a 1.0.10 no Play (manual, no Play Console)

- Revisar a **Segurança dos dados**: desmarcar "Localização precisa" e "Outro conteúdo gerado pelo usuário"
  (ver `docs/GOOGLE_PLAY.md`).
- Tirar da descrição da ficha a frase sobre marcar limite errado (já removida de `docs/play-store/ficha-pt-BR.md`).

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

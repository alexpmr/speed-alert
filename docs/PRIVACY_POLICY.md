# Política de Privacidade — PT2VHF Speed Alert (Android e iPhone)

Última atualização: 8 de dezembro de 2026 (versão 1.0.10)

Esta política se aplica ao aplicativo **PT2VHF Speed Alert** distribuído pelo Google Play (`com.pt2vhf.speedalert`) e pela Apple, na App Store e no TestFlight (`com.pt2vhf.speedalert.ios`). As diferenças da versão para iPhone estão na seção própria, abaixo.

## Dados que o aplicativo usa
- **Localização precisa (GPS):** usada no próprio aparelho para calcular a velocidade, identificar a via na base offline OpenStreetMap, mostrar o limite e emitir alertas. Ela não é gravada em histórico. Ela nunca sai do aparelho: só são enviados o nome ou os limites da área de mapa baixada, que indicam uma região aproximada, como descrito abaixo.
- **Configurações do aplicativo** (limite manual, tolerância, volume, tipo de alarme etc.): ficam somente no armazenamento privado do aparelho. A exportação de configurações só ocorre quando você escolhe um arquivo pelo seletor do Android.

## Download da base de mapas por blocos
Os limites de velocidade são baixados em blocos de cerca de 110 km × 110 km ao redor de onde você está. Para isso, o aplicativo pede ao servidor de arquivos (atualmente o GitHub, da Microsoft) apenas o nome do bloco, como "s16w048". Isso revela a região aproximada, mas não a posição exata, a velocidade, o trajeto nem qualquer identificador seu ou do aparelho. Como em qualquer acesso à Internet, o servidor recebe o endereço IP da conexão. Você pode limitar os downloads ao Wi-Fi ou baixar regiões inteiras antes de viajar, em Configurações. Fora das regiões com blocos prontos (Centro-Oeste, Sudeste e Sul do Brasil), a versão do Google Play baixa áreas menores, de cerca de 11 km × 11 km, direto do OpenStreetMap, pelo servidor público Overpass (overpass-api.de, com overpass.kumi.systems como reserva). Nesse caso são enviados ao servidor apenas os quatro limites da área (por exemplo, latitudes −15,9 a −15,8 e longitudes −47,9 a −47,8), o que indica a sua região com precisão de cerca de 11 km, mas não a posição exata, a velocidade, o trajeto nem qualquer identificador. O servidor também recebe o endereço IP da conexão.

## Dados que o aplicativo NÃO coleta
Não há contas, anúncios, rastreamento, analytics nem identificadores. Além das áreas de mapa baixadas, o aplicativo não transmite dados.

A partir da versão 1.0.10, o aplicativo não tem mais a função "Marcar erro" nem envia relatos ao OpenStreetMap. Relatos guardados no aparelho por versões anteriores são apagados automaticamente na primeira abertura após a atualização. Notas publicadas antes no OpenStreetMap continuam lá, regidas pela política de privacidade da OpenStreetMap Foundation (https://osmfoundation.org/wiki/Privacy_Policy).

## Funcionamento em segundo plano
Depois que você aceita o aviso inicial, o aplicativo mantém um serviço em primeiro plano, com notificação permanente, para continuar medindo a velocidade e emitindo alertas quando a tela está bloqueada ou outro aplicativo (como um navegador GPS) está visível. Você pode interromper o serviço a qualquer momento pelo botão **Parar** da notificação.

## Permissões
- Localização precisa e aproximada: medir velocidade e posição na via.
- Serviço em primeiro plano (localização): manter os alertas ativos com a tela bloqueada.
- Notificações: mostrar a notificação do serviço.

## Exclusão de dados
Os dados locais são apagados ao desinstalar o aplicativo ou ao limpar os dados nas Configurações do Android. Para pedir a remoção de uma nota publicada no OpenStreetMap por uma versão anterior, siga o procedimento da OpenStreetMap Foundation.

## Versão para iPhone
A versão para iPhone segue esta mesma política, com estas diferenças:
- A base de vias do DF e entorno já vem dentro do aplicativo. Fora dela, as áreas de cerca de 11 km × 11 km são baixadas do OpenStreetMap pelo servidor Overpass, como descrito acima. Os blocos de 110 km do GitHub não são usados.
- Para continuar alertando com outro aplicativo na tela, o iOS mostra o indicador de localização em uso. O monitoramento é interrompido em Configurações → "Interromper monitoramento" ou ao fechar o aplicativo.
- Permissões: localização "Durante o uso" (ou "Sempre", se você escolher) e reprodução de áudio em segundo plano, para os alarmes.
- Os dados locais e as áreas de mapa baixadas são apagados ao remover o aplicativo do iPhone. As áreas de mapa também podem ser apagadas em Configurações → "Apagar mapas baixados".

## Crianças
O aplicativo é destinado a motoristas adultos e não é direcionado a crianças.

## Dados de mapas
Base de vias © colaboradores do OpenStreetMap, licença ODbL 1.0.

## Contato
PT2VHF — https://www.pt2vhf.com

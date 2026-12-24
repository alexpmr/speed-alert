# Graph Report - wt-play  (2026-12-24)

## Corpus Check
- 73 files · ~26,920 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 18 file(s) not represented in the graph (top: .xml 8, (none) 5, .lock 1)

## Summary
- 970 nodes · 1574 edges · 55 communities (38 shown, 17 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 41 edges (avg confidence: 0.83)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `39526a2f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MainActivity
- .onCreate
- OfflineRoads
- build_osm_v3.py
- with
- osm-database.yml
- base
- AppConfig
- steps
- Política de Privacidade — PT2VHF Speed Alert (Android e iPhone)
- SpeedDashboard
- OnlineTiles
- UpdateManager
- Reports
- steps
- AlarmAudio.kt
- steps
- steps
- OnlineTiles.kt
- Roads
- SpeedModel
- AlarmStyle
- play/java/com/pt2vhf/speedalert/StoreUpdates.kt
- SettingsScreen
- SpeedPreferences
- .limits
- with
- TileStore.kt
- AlarmEngine
- disabled
- .onActivityResult
- Updates.kt
- Instalação no iPhone — PT2VHF Speed Alert iOS 1.0.9
- PT2VHF Speed Alert iOS 1.0.9
- Ficha da loja (pt-BR) — PT2VHF Speed Alert 1.0.9
- github/java/com/pt2vhf/speedalert/StoreUpdates.kt
- Assinatura permanente — PT2VHF Speed Alert 1.0
- CLAUDE.md
- UpdateScheduler.kt
- .limits
- bundle
- Backlog — PT2VHF Speed Alert
- play-bundle.yml
- steps
- track
- upload
- Foundation
- env
- PeriodicUpdatesWorker

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 35 edges
2. `SpeedModel` - 31 edges
3. `SpeedDashboard` - 23 edges
4. `OnlineTiles` - 22 edges
5. `SpeedPreferences` - 19 edges
6. `AppConfig` - 19 edges
7. `MonitorService` - 19 edges
8. `with` - 16 edges
9. `SettingsActivity` - 16 edges
10. `Reports` - 16 edges

## Surprising Connections (you probably didn't know these)
- `.body` --calls--> `SpeedDashboard`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedAlertApp.swift → ios/SpeedAlertIOS/Sources/SpeedDashboard.swift
- `SpeedModel` --calls--> `OfflineRoads`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedModel.swift → ios/SpeedAlertIOS/Sources/OfflineRoads.swift
- `PT2VHFSpeedAlertApp` --calls--> `SpeedModel`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedAlertApp.swift → ios/SpeedAlertIOS/Sources/SpeedModel.swift
- `SpeedModel` --calls--> `AlarmEngine`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedModel.swift → ios/SpeedAlertIOS/Sources/AlarmEngine.swift
- `SpeedModel` --calls--> `SpeedPreferences`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedModel.swift → ios/SpeedAlertIOS/Sources/SpeedPreferences.swift

## Import Cycles
- None detected.

## Communities (55 total, 17 thin omitted)

### Community 0 - "MainActivity"
Cohesion: 0.09
Nodes (4): MainActivity, GpsBarsView, Pt2vhfLogoView, SpeedSignView

### Community 1 - ".onCreate"
Cohesion: 0.12
Nodes (6): SettingsActivity, OnItemSelectedListener, OnSeekBarChangeListener, runs-on, timeout-minutes, android

### Community 2 - "OfflineRoads"
Cohesion: 0.11
Nodes (8): CoreLocation, OfflineRoads, Candidate, Source, RoadMatch, OnlineTilesTests, PT2VHFSpeedAlert, XCTest

### Community 3 - "build_osm_v3.py"
Cohesion: 0.06
Nodes (15): name, on, workflow_dispatch, permissions, contents, call(), main(), Collector (+7 more)

### Community 4 - "with"
Cohesion: 0.13
Nodes (15): with, access_token_lifetime, access_token_scopes, create_credentials_file, distribution, gradle-version, if-no-files-found, java-version (+7 more)

### Community 5 - "osm-database.yml"
Cohesion: 0.05
Nodes (44): runs-on, steps, strategy, timeout-minutes, concurrency, cancel-in-progress, group, env (+36 more)

### Community 6 - "base"
Cohesion: 0.05
Nodes (41): config, ASSETCATALOG_COMPILER_APPICON_NAME, CODE_SIGNING_ALLOWED, CURRENT_PROJECT_VERSION, GENERATE_INFOPLIST_FILE, INFOPLIST_FILE, IPHONEOS_DEPLOYMENT_TARGET, MARKETING_VERSION (+33 more)

### Community 7 - "AppConfig"
Cohesion: 0.11
Nodes (3): AppConfig, MonitorService, State

### Community 8 - "steps"
Cohesion: 0.05
Nodes (36): concurrency, cancel-in-progress, group, ANDROID_KEY_ALIAS, ANDROID_KEY_PASSWORD, ANDROID_KEYSTORE_BASE64, ANDROID_KEYSTORE_PASSWORD, GH_TOKEN (+28 more)

### Community 9 - "Política de Privacidade — PT2VHF Speed Alert (Android e iPhone)"
Cohesion: 0.05
Nodes (34): 1. Chave de upload, 2. Gerar o AAB, 3. Play Console — configuração do app, 4. Ficha da loja, 5. Testes, 6. Envio automático às trilhas de teste, 7. Atualizações para os usuários, 8. Cada nova versão (+26 more)

### Community 10 - "SpeedDashboard"
Cohesion: 0.08
Nodes (23): Combine, GpsBars, .body, Look, RadioMark, .body, SpeedDashboard, .allowed (+15 more)

### Community 11 - "OnlineTiles"
Cohesion: 0.15
Nodes (7): OnlineTiles, .directory, Failure, .errorDescription, Point, Response, Way

### Community 12 - "UpdateManager"
Cohesion: 0.23
Nodes (3): UpdateManager, Package, V

### Community 13 - "Reports"
Cohesion: 0.19
Nodes (3): Reports, Report, ReportsActivity

### Community 15 - "steps"
Cohesion: 0.04
Nodes (44): runs-on, steps, timeout-minutes, jobs, ios, name, on, push (+36 more)

### Community 16 - "AlarmAudio.kt"
Cohesion: 0.07
Nodes (6): pcm(), Segment, segments(), EdgeToEdge, SplashActivity, StartupDisclaimer

### Community 17 - "steps"
Cohesion: 0.09
Nodes (21): jobs, qa, name, on, push, workflow_dispatch, permissions, contents (+13 more)

### Community 18 - "steps"
Cohesion: 0.10
Nodes (21): env, runs-on, steps, timeout-minutes, IOS_ADHOC_PROFILE_BASE64, IOS_DISTRIBUTION_P12_BASE64, IOS_DISTRIBUTION_P12_PASSWORD, IOS_TEAM_ID (+13 more)

### Community 19 - "OnlineTiles.kt"
Cohesion: 0.20
Nodes (14): around(), build(), clear(), dir(), ensure(), evict(), files(), key() (+6 more)

### Community 20 - "Roads"
Cohesion: 0.16
Nodes (3): Roads, Db, Result

### Community 21 - "SpeedModel"
Cohesion: 0.11
Nodes (3): .body, .muteButton, SpeedModel

### Community 22 - "AlarmStyle"
Cohesion: 0.14
Nodes (9): AlarmStyle, beeps, continuous, doubleBeep, gentle, .id, .label, siren (+1 more)

### Community 25 - "SpeedPreferences"
Cohesion: 0.24
Nodes (7): SpeedPreferences, .keepAwake, .manualEnabled, .manualLimit, .sound, .tolerance, .volume

### Community 27 - "with"
Cohesion: 0.17
Nodes (12): steps, name, run, uses, with, distribution, gradle-version, if-no-files-found (+4 more)

### Community 28 - "TileStore.kt"
Cohesion: 0.24
Nodes (4): dir(), indexFile(), manifestFile(), set

### Community 29 - "AlarmEngine"
Cohesion: 0.18
Nodes (3): AlarmEngine, PT2VHFSpeedAlertApp, .body

### Community 30 - "disabled"
Cohesion: 0.20
Nodes (9): if, runs-on, steps, jobs, disabled, name, on, workflow_dispatch (+1 more)

### Community 33 - "Instalação no iPhone — PT2VHF Speed Alert iOS 1.0.9"
Cohesion: 0.33
Nodes (5): Instalação no iPhone — PT2VHF Speed Alert iOS 1.0.9, Manual de uso, Opção A — instalar no próprio iPhone pelo Mac (teste de desenvolvimento), Opção B — gerar IPA Ad Hoc assinado pelo GitHub Actions, Opção C — distribuição pública por TestFlight ou App Store

### Community 34 - "PT2VHF Speed Alert iOS 1.0.9"
Cohesion: 0.33
Nodes (5): Build no Mac (opcional), Limitações, PT2VHF Speed Alert iOS 1.0.9, Publicar no TestFlight, depois da aprovação da conta Apple Developer, Testes e build (GitHub Actions)

### Community 35 - "Ficha da loja (pt-BR) — PT2VHF Speed Alert 1.0.9"
Cohesion: 0.40
Nodes (4): Descrição completa (máx. 4000), Descrição curta (máx. 80), Ficha da loja (pt-BR) — PT2VHF Speed Alert 1.0.9, Nome (máx. 30)

### Community 46 - "bundle"
Cohesion: 0.18
Nodes (11): env, outputs, runs-on, timeout-minutes, ANDROID_KEY_ALIAS, ANDROID_KEY_PASSWORD, ANDROID_KEYSTORE_PASSWORD, UPLOAD_CERT_SHA256 (+3 more)

### Community 47 - "Backlog — PT2VHF Speed Alert"
Cohesion: 0.25
Nodes (7): Backlog — PT2VHF Speed Alert, Concluídos, [Não será tratado] Limite errado na Av. das Nações, em frente à PGR (Brasília) — 80 km/h no app, 60 km/h na via (24/11/2026), [Não será tratado] Via não reconhecida no Setor Bancário Sul, pista em frente à matriz da Caixa (Brasília) (24/11/2026), Não serão tratados, Pendentes, Tirar do app a opção de relatar erro de mapa ou de limite (08/12/2026)

### Community 48 - "play-bundle.yml"
Cohesion: 0.25
Nodes (7): concurrency, cancel-in-progress, group, jobs, name, permissions, contents

### Community 49 - "steps"
Cohesion: 0.36
Nodes (8): steps, id, if, name, run, shell, uses, steps

### Community 50 - "track"
Cohesion: 0.25
Nodes (8): track, on, workflow_dispatch, default, description, options, type, inputs

### Community 51 - "upload"
Cohesion: 0.25
Nodes (8): upload, id-token, if, name, needs, permissions, runs-on, timeout-minutes

### Community 52 - "Foundation"
Cohesion: 0.29
Nodes (3): AVFoundation, Foundation, SQLite3

### Community 53 - "env"
Cohesion: 0.33
Nodes (6): ANDROID_KEYSTORE_BASE64, CODE, PLAY_TOKEN, TRACK, VERSION, env

## Knowledge Gaps
- **26 isolated node(s):** `.body`, `.body`, `.allowed`, `.gpsBars`, `.near` (+21 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 392 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **17 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `SpeedDashboard` connect `SpeedDashboard` to `AlarmAudio.kt`, `SpeedModel`, `AlarmEngine`?**
  _High betweenness centrality (0.147) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `SpeedModel` (e.g. with `PT2VHFSpeedAlertApp` and `.speedTile()`) actually correct?**
  _`SpeedModel` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `.body`, `.body`, `.allowed` to the rest of the system?**
  _26 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `MainActivity` be split into smaller, more focused modules?**
  _Cohesion score 0.08686868686868687 - nodes in this community are weakly interconnected._
- **Why does `android` connect `.onCreate` to `steps`, `with`?**
  _High betweenness centrality (0.141) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `SpeedPreferences` (e.g. with `SpeedModel` and `.init()`) actually correct?**
  _`SpeedPreferences` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `.onCreate` be split into smaller, more focused modules?**
  _Cohesion score 0.12063492063492064 - nodes in this community are weakly interconnected._
# Graph Report - PT2VHF Speed Alert  (2026-12-15)

## Corpus Check
- 78 files · ~26,949 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 17 file(s) not represented in the graph (top: .xml 8, (none) 4, .lock 1)

## Summary
- 987 nodes · 1571 edges · 44 communities (31 shown, 13 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 44 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8cc3700d`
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
- steps
- steps
- PT2VHF Speed Alert v1.0.6
- steps
- steps
- AlarmAudio.kt
- play/java/com/pt2vhf/speedalert/StoreUpdates.kt
- SpeedModel
- AlarmStyle
- SpeedPreferences
- .limits
- with
- OnlineTiles.kt
- disabled
- RoadMatcherTest
- Updates.kt
- Instalação no iPhone — PT2VHF Speed Alert iOS 1.0.9
- PT2VHF Speed Alert iOS 1.0.9
- Ficha da loja (pt-BR) — PT2VHF Speed Alert 1.0.9
- github/java/com/pt2vhf/speedalert/StoreUpdates.kt
- Assinatura permanente — PT2VHF Speed Alert 1.0
- CLAUDE.md
- Test
- SettingsScreen
- Pedido de acesso à produção — PT2VHF Speed Alert (rascunho)

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 34 edges
2. `SpeedModel` - 31 edges
3. `SpeedDashboard` - 23 edges
4. `OnlineTiles` - 22 edges
5. `SpeedPreferences` - 19 edges
6. `MonitorService` - 19 edges
7. `AppConfig` - 18 edges
8. `RoadMatcherTest` - 17 edges
9. `SettingsActivity` - 16 edges
10. `AlarmStyle` - 16 edges

## Surprising Connections (you probably didn't know these)
- `[Feito] Nome curto embaixo do ícone: "Speed Alert" (14/12/2026)` --references--> `SplashActivity`  [INFERRED]
  BACKLOG.md → app/src/main/java/com/pt2vhf/speedalert/SplashActivity.kt
- `[Feito] Testes da escolha da via (08/12/2026)` --references--> `RoadMatcher`  [INFERRED]
  BACKLOG.md → app/src/main/java/com/pt2vhf/speedalert/RoadMatcher.kt
- `1.0.10 — limpeza` --references--> `RoadMatcher`  [INFERRED]
  README.md → app/src/main/java/com/pt2vhf/speedalert/RoadMatcher.kt
- `.body` --calls--> `SpeedDashboard`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedAlertApp.swift → ios/SpeedAlertIOS/Sources/SpeedDashboard.swift
- `SpeedModel` --calls--> `OfflineRoads`  [INFERRED]
  ios/SpeedAlertIOS/Sources/SpeedModel.swift → ios/SpeedAlertIOS/Sources/OfflineRoads.swift

## Import Cycles
- None detected.

## Communities (44 total, 13 thin omitted)

### Community 0 - "MainActivity"
Cohesion: 0.09
Nodes (4): MainActivity, GpsBarsView, Pt2vhfLogoView, SpeedSignView

### Community 1 - ".onCreate"
Cohesion: 0.10
Nodes (13): SettingsActivity, OnItemSelectedListener, OnSeekBarChangeListener, runs-on, timeout-minutes, jobs, android, name (+5 more)

### Community 2 - "OfflineRoads"
Cohesion: 0.07
Nodes (13): CoreLocation, Foundation, OfflineRoads, Candidate, Source, RoadMatch, OsmTags, OnlineTilesTests (+5 more)

### Community 3 - "build_osm_v3.py"
Cohesion: 0.06
Nodes (14): name, on, workflow_dispatch, permissions, contents, prepare_offline.sh script, Collector, limit() (+6 more)

### Community 4 - "with"
Cohesion: 0.04
Nodes (48): env, runs-on, steps, timeout-minutes, concurrency, cancel-in-progress, group, ANDROID_KEY_ALIAS (+40 more)

### Community 5 - "osm-database.yml"
Cohesion: 0.05
Nodes (44): runs-on, steps, strategy, timeout-minutes, concurrency, cancel-in-progress, group, env (+36 more)

### Community 6 - "base"
Cohesion: 0.05
Nodes (41): config, ASSETCATALOG_COMPILER_APPICON_NAME, CODE_SIGNING_ALLOWED, CURRENT_PROJECT_VERSION, GENERATE_INFOPLIST_FILE, INFOPLIST_FILE, IPHONEOS_DEPLOYMENT_TARGET, MARKETING_VERSION (+33 more)

### Community 7 - "AppConfig"
Cohesion: 0.07
Nodes (4): UpdateScheduler, AppConfig, MonitorService, State

### Community 8 - "steps"
Cohesion: 0.07
Nodes (29): concurrency, cancel-in-progress, group, ANDROID_KEY_ALIAS, ANDROID_KEY_PASSWORD, ANDROID_KEYSTORE_BASE64, ANDROID_KEYSTORE_PASSWORD, GH_TOKEN (+21 more)

### Community 9 - "Política de Privacidade — PT2VHF Speed Alert (Android e iPhone)"
Cohesion: 0.08
Nodes (22): 1. Chave de upload (uma vez, no seu Windows), 2. Gerar o AAB, 3. Play Console — configuração do app, 4. Ficha da loja, 5. Testes, 6. Upload automático (opcional), 7. Atualizações para os usuários, 8. Cada nova versão (+14 more)

### Community 10 - "SpeedDashboard"
Cohesion: 0.08
Nodes (23): Combine, GpsBars, .body, Look, RadioMark, .body, SpeedDashboard, .allowed (+15 more)

### Community 11 - "OnlineTiles"
Cohesion: 0.14
Nodes (7): OnlineTiles, .directory, Failure, .errorDescription, Point, Response, Way

### Community 12 - "UpdateManager"
Cohesion: 0.12
Nodes (4): UpdateManager, Package, V, SettingsBackup

### Community 14 - "steps"
Cohesion: 0.09
Nodes (21): ASC_ISSUER_ID, ASC_KEY_ID, ASC_KEY_P8_BASE64, IOS_TEAM_ID, jobs, testflight, name, on (+13 more)

### Community 15 - "steps"
Cohesion: 0.09
Nodes (22): runs-on, steps, timeout-minutes, jobs, ios, name, on, push (+14 more)

### Community 16 - "PT2VHF Speed Alert v1.0.6"
Cohesion: 0.06
Nodes (35): RoadMatcher, Candidate, Hit, Pick, Ambiguous, Best, None, Ao lançar a 1.0.10 no Play (manual, no Play Console) (+27 more)

### Community 17 - "steps"
Cohesion: 0.09
Nodes (21): jobs, qa, name, on, push, workflow_dispatch, permissions, contents (+13 more)

### Community 18 - "steps"
Cohesion: 0.10
Nodes (21): env, runs-on, steps, timeout-minutes, IOS_ADHOC_PROFILE_BASE64, IOS_DISTRIBUTION_P12_BASE64, IOS_DISTRIBUTION_P12_PASSWORD, IOS_TEAM_ID (+13 more)

### Community 19 - "AlarmAudio.kt"
Cohesion: 0.07
Nodes (5): pcm(), Segment, segments(), EdgeToEdge, SplashActivity

### Community 21 - "SpeedModel"
Cohesion: 0.11
Nodes (3): .body, .muteButton, SpeedModel

### Community 22 - "AlarmStyle"
Cohesion: 0.10
Nodes (11): AVFoundation, AlarmEngine, AlarmStyle, beeps, continuous, doubleBeep, gentle, .id (+3 more)

### Community 25 - "SpeedPreferences"
Cohesion: 0.24
Nodes (7): SpeedPreferences, .keepAwake, .manualEnabled, .manualLimit, .sound, .tolerance, .volume

### Community 26 - ".limits"
Cohesion: 0.15
Nodes (4): OsmTags, RoadText, OsmTagsTest, RoadTextTest

### Community 27 - "with"
Cohesion: 0.17
Nodes (12): steps, name, run, uses, with, distribution, gradle-version, if-no-files-found (+4 more)

### Community 28 - "OnlineTiles.kt"
Cohesion: 0.06
Nodes (23): PeriodicUpdatesWorker, around(), build(), clear(), dir(), ensure(), evict(), files() (+15 more)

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

### Community 45 - "SettingsScreen"
Cohesion: 0.25
Nodes (4): SettingsScreen, .version, PT2VHFSpeedAlertApp, .body

### Community 46 - "Pedido de acesso à produção — PT2VHF Speed Alert (rascunho)"
Cohesion: 0.33
Nodes (5): Conferir antes de enviar, Etapa 1 — Sobre seu teste fechado, Etapa 2 — Sobre o app, Etapa 3 — Preparação para produção, Pedido de acesso à produção — PT2VHF Speed Alert (rascunho)

## Knowledge Gaps
- **28 isolated node(s):** `Ambiguous`, `None`, `.body`, `.body`, `.allowed` (+23 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 399 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **13 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `android` connect `.onCreate` to `with`?**
  _High betweenness centrality (0.149) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `SpeedModel` (e.g. with `PT2VHFSpeedAlertApp` and `.speedTile()`) actually correct?**
  _`SpeedModel` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Ambiguous`, `None`, `.body` to the rest of the system?**
  _28 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `MainActivity` be split into smaller, more focused modules?**
  _Cohesion score 0.09071117561683599 - nodes in this community are weakly interconnected._
- **Why does `SpeedDashboard` connect `SpeedDashboard` to `SpeedModel`, `AlarmAudio.kt`, `SettingsScreen`?**
  _High betweenness centrality (0.145) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `SpeedPreferences` (e.g. with `SpeedModel` and `.init()`) actually correct?**
  _`SpeedPreferences` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `.onCreate` be split into smaller, more focused modules?**
  _Cohesion score 0.09615384615384616 - nodes in this community are weakly interconnected._
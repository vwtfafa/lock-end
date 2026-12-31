# Changelog

All notable changes to this project will be documented in this file.

## [4.2.1] - 2026-12-31

Dependency refresh on the 4.2 line; no gameplay or configuration changes.

### Changed
- Paper API compile target moves from `26.4.1.build.93-beta` to
  `26.4.1.build.94-beta`.
- Optional Fabric Mod Menu moves from `22.0.0-rc.3` to the stable `22.0.0`
  release, which targets Minecraft 26.4/26.4.1.
- NeoForge moves from `26.4.1.7-beta` to `26.4.1.8-beta`.
- README, MODRINTH and AGENTS version references are updated to match.

### Verified
- Full local `gradlew build` passes. GitHub Actions Code Quality Checks pass
  for the dependency refresh, including the pinned Paper 26.3 Build 273 and
  Folia 26.3 Build 30 console smokes and the Fabric and NeoForge dev-server
  boot smokes (FastStats activation logged on both mods). Player-driven and
  in-game paths remain on the existing 26.3 verification baseline.

## [4.2.0] - 2026-12-28

### Changed
- Re-enable the FastStats client context for Fabric and NeoForge, including
  singleplayer, to test the managed lifecycle and client-side telemetry again.
  Error tracking is now scoped to Lock-End frames, so uncaught exceptions from
  other mods are no longer reported under the Lock-End project.
- Paper API and the local Paper server target Minecraft 26.4.1 (Paper API
  build 93-beta); Fabric targets Minecraft 26.4.1 with Loom 1.20.2, Fabric API
  0.170.1+26.4.1 and Mod Menu 22.0.0-rc.3. NeoForge moves to the published
  26.4.1.7-beta with ModDevGradle 2.0.152. FastStats moves to 0.33.1: the mod
  adapters use the published `+mc26.4` Fabric/NeoForge artifacts, whose
  declared Minecraft ranges cover 26.4.1, and NeoForge bundles the SDK via
  JarJar again. Folia stays on its published 26.3 Build 30; no Folia 26.4
  build exists. Fabric mod metadata declares Minecraft 26.4.1; NeoForge
  declares neoforge `[26.4.1.0-beta,)` and minecraft `[26.4.1]`.
- NeoForge 26.4 only accepts a `PermissionProviderCheck` as a Brigadier command
  requirement, and that check cannot see the issuing player. The `/endlock`
  branches stay visible in the tree and the named `lockend.*` nodes are
  enforced when a branch runs, so node grants keep working; unauthorized use
  reports the standard permission message.
- CI server smokes moved to Paper 26.3 Build 273 and Folia 26.3 Build 30
  (STABLE); the local `runFolia` task uses the same Folia build and now pins
  `minecraftVersion("26.3")` explicitly instead of inheriting from
  `runServer`. Checkstyle is now 14.6.0, and the SpotBugs Gradle plugin pin
  (6.5.15) matches the version buildSrc already resolved. The console smoke
  (`status`, `history status`, `stats`) passes on Paper 26.4 Build 61, Paper
  26.3 Build 273 and Folia 26.3 Build 30.
- CI Fabric and NeoForge dev-server smokes now require the FastStats
  activation line instead of accepting the old 26.3 SDK blocker, and the 26.4
  release configuration ships the Fabric artifact again.
- Verified the 26.4.1 target before the Build 93 refresh with a full
  `gradlew build`, a Paper 26.4.1 Build 88 startup smoke, and Fabric/NeoForge
  dev-server boot smokes on 26.4.1 that both logged the FastStats activation
  line. The Build 93 dependency refresh (NeoForge 26.4.1.7-beta, ModDevGradle
  2.0.152 and Checkstyle 14.6.0) passes a full local `gradlew build` and a
  NeoForge 26.4.1.7-beta dev-server boot smoke that logged the EndLock init and
  FastStats activation lines; the GitHub Actions code-quality build verifies
  the refresh. Player-driven and in-game paths remain on the existing 26.3
  verification baseline.
- GitHub release notes are generated from this file: the workflow publishes the
  matching `## [<version>]` section instead of a commit-subject list, and older
  sections stay in the repository. The `26.4` branch is a beta release branch
  that publishes the Paper/Folia plugin, the Fabric and NeoForge mods and the
  datapack, and it releases on demand instead of on every push.

## [4.1.0] - 

### Added
- Fabric and NeoForge expose the shared 4.x `LockEndApi` through
  `LockEndFabricMod.getApi()` and `LockEndNeoForgeMod.getApi()` (cleared on
  server stop); see `docs/api/shared-api.md`.
- NeoForge named permission nodes under mod id `lockend`
  (`admin`, `reload`, `toggle`, `history`, `undo`) via PermissionAPI, with
  admin/op default resolvers and console-allowed command predicates.
- Optional Fabric [Mod Menu](https://modrinth.com/mod/modmenu) support:
  metadata links, icon, and a lightweight info screen (settings stay in
  `config/lock-end.json` / `/endlock`; Mod Menu is not required).
- NeoForge Mods-list Config button via `IConfigScreenFactory` opens the same
  style of info screen; logo shown in the mods list (works with Catalogue).
- Fabric/NeoForge bundled plain-text translations for the same eight
  languages as Paper (`de`, `en`, `es`, `fr`, `it`, `ja`, `ru`, `zh`) via
  `lock-end-core` language packs; configure with `language` in
  `config/lock-end.json`. Resolution: sparse
  `lock-end-messages.json` overrides → language pack → English defaults →
  key.
- Focused unit tests for `UndoTracker`, `JsonStatsStore`, and
  `JsonMessageOverrides`, plus mod language key parity.

### Changed
- Shared mod JSON persistence and settings (`JsonFileIO`, lock/schedule/
  history/stats/message stores, `ModEndLockConfig`) and the shared
  `SharedLockEndApiProvider` / `LockReasonSanitizer` now live in
  `lock-end-core` so Fabric and NeoForge no longer duplicate them.
- Both mod evacuation services implement the shared
  `PlayerEvacuationHandler` contract; Paper's `EvacuationService` now
  implements the same contract.
- Paper undo state uses the shared `UndoTracker` (survives history rebuild
  on reload without copying through `LockHistoryCommand`).
- Paper grace period uses the shared wall-clock `GracePeriod` (aligned with
  Fabric/NeoForge; duration `0` stays inactive).
- Paper history runtime uses shared `HistoryBuffer` / `HistoryRotation` /
  `HistoryFilter` / `HistoryExport` with a YAML `HistoryPersistence`
  adapter; on-disk `history.yml` schema 2 stays unchanged.
- First-boot `lock-end-messages.json` is seeded as `{}` so bundled language
  packs are not frozen to a full English override file. Existing files from
  earlier builds that hold the full English table are ignored for entries
  that equal the English default, so the configured `language` takes effect.
- Documented that End gateway blocking (`end.block-end-gateway`) and hard
  respawn redirect out of the End are Paper-only; Fabric uses arrival-bounce
  plus tick scan, NeoForge uses `EntityTravelToDimensionEvent` pre-travel
  veto.
- Shared `reason-usage` default text now documents
  `/endlock reason set <reason>|clear`.
- README verification notes call out the remaining Folia player-path
  and datapack in-game backlog; NeoForge is documented as singleplayer-
  verified (client also joined a Paper 26.3 server).
- Agent docs and local Folia `runFolia` pin aligned with Gradle 9.9.3,
  JUnit 6.1.3, Checkstyle 14.4.0, SpotBugs 4.10.5, Folia 26.3 Build 6, and
  the 3.1 contract docs (retired `ROADMAP-3.1.md` links).
- Gradle wrapper bumped to 9.9.3.
- Fabric Loom `1.19.6`, Fabric API `0.166.2+26.3`, Mod Menu `21.0.1`,
  NeoForge `26.3.0.103`, and FastStats `0.33.0` (same MC 26.3 line).
- NeoForge ModDevGradle updated to `2.0.149` and the SpotBugs Gradle plugin
  to `6.5.15`.
- Paper API and CI smoke pin moved to Paper 26.3 Build 263
  (`26.3.build.263-stable`).
- 3.1 API contract / integration guide / api-consumer README now name Folia
  26.3 Build 6 (ALPHA) for CI console smoke and local `runFolia`; player
  paths remain unverified.
- Paper default denial sound is `minecraft:block.anvil.land`; enum-style
  names still resolve through the sound registry / key-path translation
  without `Sound.valueOf`.
- Paper `/endlock reason` matches mods: `reason set <reason>` and
  `reason clear` (restores the bundled `Maintenance` default).
- Docs and the api-consumer example point at monorepo artifact paths,
  Paper API 263, Folia Build 6, and the dual 3.1 / 4.x API surfaces.

### Fixed
- Fabric and NeoForge configure FastStats 0.33.0 only on dedicated servers
  (`EnvType.SERVER` / `Dist.DEDICATED_SERVER`), so physical clients no longer
  submit metrics or error reports; the managed lifecycle still avoids reusing
  a terminated executor after leaving an integrated world (issue #40).
- Paper scheduled lock/unlock logging keeps the action that was applied:
  a nested target-met discard no longer resets `scheduledAction` to
  `unlock` before the due-execution log, so a completed lock is no longer
  reported as an unlock.
- Fabric and NeoForge distributable jars no longer shade a second Gson or
  SLF4J copy (core marks both `compileOnly`; shadow excludes them) so
  Minecraft/loader-provided classes are used and ClassCastException /
  LinkageError from duplicate classloaders is avoided.
- Shared `JsonLockStateRepository.save` creates the config parent directory
  before writing, matching the schedule and message JSON stores.
- Datapack `set_spawn` rejects non-overworld placement so evacuation can
  find the anchor, and `evacuate_player` no longer chat-spams every tick
  when the spawn marker is missing.
- Fabric evacuation uses the same bypass check as the End guard
  (`lock-end:whitelist.bypass` / world bypass), and NeoForge registers
  `lockend.whitelist.bypass` for non-op entry and evacuation exclude-bypass.
- Fabric and NeoForge allow non-player entities into the End during an
  active grace period (Paper `EndAccessGate` parity).
- Fabric and NeoForge automatic evacuation no longer warn or count down
  when `evacuation.enabled` is false, and wait out an active grace period
  before starting warnings (Paper parity).
- Paper discards a pending lock/unlock schedule as soon as the End is
  already in the scheduled target state (aligned with shared
  `LockScheduler` on Fabric/NeoForge).
- Paper defers automatic evacuation warnings until an active grace period
  ends, so residents are not teleported out while grace still allows End
  access.
- Paper continues persistence, history, grace, evacuation, and the legacy
  Bukkit state-change event when a shared `LockStateChangeListener` throws
  after the runtime lock state has already flipped.
- Fabric and NeoForge continue the remaining lock-state change or shutdown
  work when saving the lock state fails, while logging the persistence error.
- Fabric's late-arrival safety scan now records blocked attempts in statistics
  and audit logging, marking the origin as unknown when it cannot be inferred.
- Fabric and NeoForge complete persistence, history, undo, grace, and
  evacuation when a shared `LockStateChangeListener` throws after the state
  flip (Paper parity).
- NeoForge command gates resolve the player that actually issued the command
  through the original command source, so `execute as` can no longer lend a
  substituted admin's EndLock grant to a lower-privileged executor; non-player
  sources still require the vanilla admin permission.
- The Fabric and NeoForge shared API publishes lock-reason changes through
  volatile fields, so asynchronous API readers see reloads and reason commands.
- Shared message loading treats the pre-4.1 `reason-usage` text as a generated
  default, and the nine remaining English entries in the de/es/fr/it/ja/ru/zh
  mod language packs are translated.
- Paper resolves legacy enum-style sound names against registered key paths, so
  names such as `ENTITY_ENDER_DRAGON_GROWL` (registered as
  `entity.ender_dragon.growl`) no longer resolve to a silent key.

## [4.0.0] - 2026-11-08

Lock-End 4.0 is the multiplatform release: Lock-End grows from a Paper-only
plugin into a monorepo with shared modules and per-platform adapters.

Fabric and NeoForge reach Paper parity for history/operations and
player-facing behavior (see the checklist status and verification notes
below); the pre-4.0 feature-parity roadmap doc was retired with this
release. In-game checks with real players on both mods remain noted in
### Verified.

### Fixed
- Fabric and NeoForge now cancel a pending lock/unlock timer and clear its
  persisted schedule as soon as the End already reaches the scheduled state.

### Added
- FastStats metrics and context-aware error tracking enabled by default for
  Paper/Folia, Fabric and NeoForge with the project's public token;
  `LOCKEND_FASTSTATS_TOKEN` can override it. Paper/Folia retains bStats in
  parallel for the first releases.
- Gradle multi-module layout: shared, platform-independent `lock-end-api`
  (data structures, change listeners, API contracts) and `lock-end-core`
  (lock state management, change dispatch, strict schedule helpers, platform
  contracts). The Paper plugin is connected to both; the existing 3.1 API
  surface, `examples/api-consumer`, and all Paper behaviors remain unchanged
  (`docs/api/shared-api.md`).
- **Fabric mod** (`platforms/fabric`): server-side Lock-End for Fabric Loader
  with Fabric API on Minecraft 26.3 (official Mojang mappings, `environment: *`
  so singleplayer works). Arrival-bounce guard plus a tick-scan End guard,
  `/endlock lock|unlock|status` commands, JSON state persistence in the config
  directory; shared API and core are merged into the distributable
  `lock-end-fabric-<version>.jar`.
- **NeoForge mod** (`platforms/neoforge`): independent adapter for NeoForge
  26.3.0.101 (ModDevGradle 2). Dimension transit into the locked End is vetoed
  pre-travel via the cancellable `EntityTravelToDimensionEvent`; `/endlock
  lock|unlock|status` commands; JSON state persistence. Mod id is `lockend`
  (FML strict ids do not allow hyphens; Fabric and Paper keep `lock-end`).
- Fabric and NeoForge now share player-name, UUID, and dimension bypass
  configuration with permission bypasses, and their distributable jars bundle
  only Lock-End shared modules (not Minecraft/loader classes).
- `/endlock reason set <reason>` and `/endlock reason clear` on Fabric and
  NeoForge: update the lock reason at runtime, persist it to
  `config/lock-end.json`, and restore the built-in default on clear (Paper
  parity for the `reason` command step).
- Scheduled lock/unlock actions on Fabric and NeoForge (Paper-parity
  section 2 of the multiplatform feature plan): `/endlock unlockin <days|
  duration>`, `/endlock unlockat <date> <time>`, `/endlock lockin <minutes|
  duration>`, `/endlock lockat <date> <time>` plus `/endlock schedule
  status|clear`, `cancel`, `pause`, and `resume`. The schedule persists in
  `config/lock-end.schedule.json` and restores safely on boot: a future
  target resumes counting, a lapsed target is cleared (never executed after
  a restart), and an unsupported action name never coerces to `unlock`.
  Countdown announcements (admins; Paper defaults: 10 s interval inside a
  300 s window) and the one-shot preview (broadcast, off by default) are
  configured in `lock-end.json` and republished on `/endlock reload`; both
  skip when the current state already matches the scheduled target state.
  Fabric gates `unlockin`/`unlockat`/`lockin`/`lockat` behind the new
  `lock-end:toggle` node like Paper's `endlock.toggle`; NeoForge uses the
  vanilla admin level.
- `/endlock reload` on Fabric and NeoForge rereads `config/lock-end.json`
  live and republishes the settings to the lock state and guards; corrupt
  files are backed up as `lock-end.json.corrupt`, rebuilt with defaults, and
  the recovery is reported in the command feedback.
- New mod settings mirroring Paper's `end` scope: `endWorlds` adds guarded
  End dimensions next to `minecraft:the_end` (full `namespace:path` key or
  bare path), and `blockEntities` (default `true`) blocks non-player
  entities from entering the guarded End (arrival bounce on Fabric,
  pre-travel veto on NeoForge; entities never bypass).
- Mod commands now use per-subcommand permission gates like Paper: Fabric
  exposes the `lock-end:admin` and `lock-end:reload` nodes (operator-level
  fallback, status public); NeoForge gates the same commands on the vanilla
  admin level because its permission system has no arbitrary named nodes.
- Shared core split for the mod guards: `EndDimensionScope` decides guarded
  dimensions and entry attempts with the Paper `EndAccessGate` semantics
  (leaving and inner-End travel are never blocks), documented for the
  datapack-style key matching.
- **Vanilla datapack** (`datapack`): deliberately limited implementation for
  servers without a mod loader. Op-controlled `lockend:lock|unlock|status|
  set_spawn` functions, `evacuate`/`evacuate_player` guard wired to the
  `minecraft:tick` tag, lock state in the persistent `lockend_state`
  scoreboard (survives restarts, including stranded-player eviction).
  Dimension filtering uses a `minecraft:location_check` predicate because
  MC 26.3 selectors have no dimension option. Shipped with a structural
  `PackValidator` (`validatePack` build task: pack.mcmeta, function tags,
  references, reachability) and a reproducible
  `lock-end-datapack-<version>.zip` distribution; limitations documented in
  `datapack/README.md`.
- CI: the quality workflow validates the datapack and builds the shared API
  javadoc, dedicated boot smoke jobs run the Fabric and NeoForge dev servers
  (only for pushes to the master/beta branches), the release workflow ships
  one artifact per platform, and every quality run uploads the release
  artifacts plus the API javadoc as workflow artifacts.
- Shared `lock-end-core` primitives used by both mods: bounded `HistoryBuffer`
  with retention and rotation, operational statistics counters
  (`LockStatistics`), `UndoTracker`, `AuditLogWriter` with per-player attempt
  rate limiting, `ModMessages` (plain-text message keys mirroring Paper's
  names), `GracePeriod`, and the `SoundKeys` sound-value normalizer.
- Fabric and NeoForge mods now persist operational history in
  `config/lock-end.history.json` (schemaVersion 2, same field names as the
  Paper export) with `history.maxEntries`/`history.retentionDays`, and
  statistics counters in `config/lock-end.stats.json`, both debounced to
  roughly once per second and flushed on shutdown.
- `/endlock history` on both mods with the Paper positional surface:
  `[page] [json|csv|player|action [value] [filterValue]]`, paginated view,
  per-player/action filters and JSON/CSV export files; plus `/endlock stats`
  (lock/unlock/blocked/evacuated counts) and `/endlock undo` (restores the
  state from before the last supported change).
- `/endlock evacuate preview|execute` on both mods mirroring the Paper
  plugin: side-effect-free per-requester preview bound for 30 seconds,
  drift re-check on execute, outcome entries
  (MOVED/SKIPPED_OFFLINE/SKIPPED_LEFT_END/SKIPPED_BYPASS/FAILED) recorded as
  EVACUATE history rows.
- Configurable audit logging on both mods: `logging` section
  (enabled/logFile/logAttempts/rateLimitSeconds) writes the Paper line
  formats under `config/logs/`; blocked attempts are reported as `ARRIVAL`
  (Fabric arrival bounce) or `PRE_TRAVEL` (NeoForge pre-travel veto) and
  always count toward the statistics, while the audit line is rate-limited
  per player.
- Player-facing sections in each mod's `lock-end.json`, mirroring Paper's
  config: `broadcast` (enabled/useActionbar/notifyAll), `soundEffects`
  (enabled/sound/volume/pitch), `gracePeriod` (enabled/duration),
  `evacuation` (enabled/warningSeconds/targetWorld/excludeBypass), and
  `joinNotifications` (locked-End notice on join), plus message overrides in
  a seeded-once `config/lock-end-messages.json` controlling every
  player-facing line on each mod.
- Automatic evacuation on the mods now mirrors the Paper plugin: a warning
  countdown before the move, a configurable destination world ("minecraft:"
  style key, blank = overworld), and bypass-player exclusion, with the
  previously documented always-evacuate guard behavior preserved as the mod
  default (`evacuation.enabled: true`; the Fabric arrival scan keeps a
  residents-at-lock snapshot so only later arrivals are bounced when it is
  disabled).
- Grace periods on both mods: locking starts the window when enabled, End
  entries are announced instead of blocked while it runs (and the Fabric
  tick scan defers), and unlocking cancels it; denial sounds play the
  configured registry-validated sound, falling back to `block.anvil.land`.

### Changed
- Scheduled lock/unlock executions on both mods now flow through the same
  central state-change path as manual commands, so they record audit lines,
  history entries and statistics identically, and their announcements use
  the message keys instead of hardcoded text.
- `/endlock reload` on both mods also republishes the message overrides,
  statistics recording, attempt rate limiter, denial sound, history sizing
  and audit log from the re-read config.
- Updated build tooling and dependencies: Gradle wrapper 9.9.0 (current
  stable), Checkstyle 14.4.0 (existing ruleset passes unchanged), SpotBugs
  4.10.5, Gson 2.15.0 (Fabric/NeoForge tests and the datapack validator),
  and Fabric API 0.165.2+26.3 (latest published for Minecraft 26.3 at
  release time; shadow, run-paper, Loom, ModDevGradle, foojay-resolver,
  JUnit, the SpotBugs plugin, bStats, PlaceholderAPI, FastStats, the
  NeoForge version, the Fabric loader version, and the pinned Paper API
  were already at their latest matching versions).
- Bumped the project version to 4.0.0.
- The release pipeline reads the version from `gradle.properties`
  (`lockEndVersion`) and replaced the old root `build.gradle.kts` source.

### Docs
- README documents the full platform matrix (Paper/Folia, Fabric, NeoForge,
  Forge, datapack) with one artifact per platform.
- Retired the migration plan document `feature/multiplatform-core.md`; the
  surviving architecture record lives in `AGENTS.md`, and the remaining
  open follow-ups are listed there.
- Release template and Modrinth page describe the per-platform artifacts and
  their installation paths.

### Verified
- Fabric: in-game by the user on MC 26.3 singleplayer (Fabric API
  0.165.0+26.3): mod loads, commands work, End access is bounced; a
  dedicated-server CI smoke runs for main-line pushes.
- NeoForge: dev-dedicated-server smoke (`:platforms:neoforge:runServer`,
  `Done`, clean shutdown, state persisted); in-game verification pending.
- Datapack: the built zip loads on an MC 26.3 dev server without any
  datapack/function error; in-game vanilla verification is still pending.
- Forge: compatibility confirmed (Forge 26.3-66.1.3 exists), the adapter is
  deliberately deferred.

## [3.1.0] - 2026-11-01

### Added
- Read-only public plugin API in `org.vwtfafa.lockEnd.api`, distributed with the release jar:
  - `EndLockApi` service registered via the Bukkit `ServicesManager`: `isLocked()` (current runtime lock state) and `getLockReason()` (effective lock reason as plain text, MiniMessage tags and legacy `§` codes stripped, built-in "Maintenance" fallback, never `null`).
  - `EndLockStateChangeEvent`: non-cancellable, synchronous event fired exactly once per actual runtime state transition (including when a later side effect fails; never when the target state is already active), with `previousLocked`, `newLocked`, `action` (`LOCK`, `UNLOCK`, `UNDO`, `SCHEDULED_LOCK`, `SCHEDULED_UNLOCK`; open set), `actorName`, and `actorUuid`. If both a side effect and event dispatch fail, the side-effect exception propagates and the event exception is suppressed.
- Consumer example plugin under `examples/api-consumer` (standalone build, compiles against the released jar as `compileOnly`).
- Integration guide for plugin developers: `docs/3.1-integration-guide.md` (dependency setup, service lookup, event observing, Paper/Folia thread rules, worked example).

### Fixed
- Made the API lock-reason sanitizer remove recognized MiniMessage and valid legacy formatting codes without deleting ordinary angle-bracket text.
- Ensured the state-change event is dispatched after every runtime state transition, including when a subsequent side effect throws.
- Isolated optional API references in the consumer example so it can load without EndLock installed.

### Docs
- Clarified global Folia event dispatch, the partial-failure event contract, optional dependency classloading, and the unsupported EndLock hot-reload case.

### Verified
- Service lifecycle, event dispatch, and the console/undo/scheduled paths were live tested on Paper 26.3 and Folia 26.3 Build 5 (ALPHA) via the consumer prototype.
- Documented limitation: player-driven paths on Folia still need manual verification with a live player.

## [3.0.2] - 2026-10-26

### Changed
- Bumped the project version to 3.0.2.

### Removed
- Removed the optional FastStats integration; the existing bStats integration remains unchanged.

## [3.0.1] - 2026-10-21

### Changed
- Bumped the project version to 3.0.1, the Paper API compile/test target to Paper 26.3 Build #209 (STABLE), and the SpotBugs Gradle plugin to 6.5.13; the CI smoke test is pinned to the same Paper build.
- Updated the Gradle wrapper to 9.8.2.
- Moved the pinned Folia smoke-test target to Folia 26.3 Build 5 (ALPHA); the local `runFolia` task and CI use the same build.
- Relicensed the project under the MIT License and bundled the third-party notices (including bStats) into the plugin jar.
- Updated the README and Modrinth documentation for version 3.0.1 and Paper 26.3 Build #209.
- Bundled language files now use MiniMessage instead of legacy section codes. Custom files may still use classic `§` codes, which are translated automatically for compatibility.
- History rows are composed as Adventure components instead of raw strings that were reparsed, so stored values cannot inject formatting.
- Update notifications now use the localized `update-available` and `update-download` messages with click and hover events instead of hard-coded English text.
- Removed the legacy `sanitize` escaping path. User-provided reasons and history filters are inserted as literal component placeholders, so MiniMessage tags are displayed as typed instead of gaining backslashes.

### Fixed
- Respawns are now evaluated by the End access gate. Blocked respawns are redirected to a safe non-End world, using the recorded death world as the source when available.
- Teleports between worlds inside the guarded End are treated as internal travel instead of being cancelled, while `end.block-end-gateway` continues to block End gateways.
- Reloading keeps active grace periods and pending evacuations alive, re-arms evacuation when the End is locked, and triggers it when a player joins inside the locked End.
- Unknown `scheduled-unlock.action` values are rejected and fail closed instead of silently becoming an unlock; invalid actions no longer delete disabled schedule settings.
- Re-arming a schedule cancels the previous action's preview task, so a stale unlock preview cannot announce the wrong action.
- History writes are batched to one debounced write per second, with synchronous flushes on reload and shutdown. History reads use stable snapshots, and audit rows are composed from localized language keys instead of hard-coded English labels.
- Status, toggle, test, lock, unlock, and undo feedback render styled components instead of leaking raw section-sign color codes.
- Enum-style sound names are resolved through the sound registry, raw key paths stay intact, and a deterministic fallback is used when no registry is available.
- Placeholder schedule lookups snapshot the target time once, avoiding NPEs and mismatched values when a schedule is cleared concurrently.
- The config validator applies the real runtime defaults, rejects non-numeric and non-integral values, and only enforces ranges that the runtime enforces.
- The `lock`/`unlock` command subtree now requires `endlock.admin` consistently with its executor checks; `lockin`/`unlockin`/`lockat`/`unlockat` remain available with `endlock.toggle`.
- The update checker reuses and closes its HTTP client, avoids overlapping checks, and no longer leaks a client per reload.
- The async logger field is volatile so command threads observe the current instance after a reload.
- Malformed evacuation target world keys are logged and fall back to a normal world instead of throwing during planning; the validator reports them.
- Release notes use the correct `%lockend_*%` placeholders, no longer claim a LuckPerms integration, and escape `&` and `\` in changelog substitutions.

### Compatibility status
- Folia remains supported as of 3.0.0: the plugin declares `folia-supported: true` and was re-verified on Folia 26.3 Build 5 (ALPHA) with a console smoke test. PaperMC still marks the Folia 26.3 builds as ALPHA, and player-driven paths were not exercised with a live player.

## [3.0.0] - 2026-10-15

### Added
- Declared Folia support (`folia-supported: true`) after a console smoke test on Folia 26.3 alpha build 3 (boot, plugin load, and command paths) passed.
- Added `/endlock evacuate preview` and a separate `/endlock evacuate execute` confirmation. Previews are requester-bound, expire after 30 seconds, and must be repeated if the eligible players or destination changes.
- Recorded actual per-player End evacuation outcomes, including moved, failed, offline, left-End, and bypass-skipped cases; actor and subject UUIDs are stored where applicable.
- Added `/endlock history status` to inspect whether persistence is available, failed, or read-only.
- Added a schema-versioned history store with UTC timestamps, actor/subject identifiers, state transitions, legacy migration, and temporary-file/atomic-replacement writes.
- Preserved malformed and newer-schema history files and reported read/write failures instead of silently replacing history.
- Documented that the rotating, retention-bounded history is not an immutable or complete long-term audit.
- Added focused tests for history migration, UTC round trips, corrupt/future schema preservation, and evacuation message coverage.
- Added `remaining-unlocked` and `remaining-permanent` message keys so the `%lockend_remaining%` PlaceholderAPI value is localized; a parity test now keeps all eight language files on the same key set.

### Changed
- Log entries are now written through NIO (`Files.writeString`) with explicit UTF-8 encoding instead of reopening a `FileWriter` per line with the platform default charset.
- The PlaceholderAPI hook now overrides `onRequest(OfflinePlayer, …)` instead of the legacy player-only `onPlaceholderRequest`, so the placeholders also resolve for offline players.
- Notification, countdown, and update notices are gated by `endlock.admin` only: the redundant `isOp()` short-circuits were removed, so permission plugins can now negate the permission for operators (it still defaults to op).
- PlaceholderAPI is detected via `isPluginEnabled`, dead null guards on online-player iterations were removed, `Stream#toList()` replaced `Collectors.toList()`, and per-call date formatters were hoisted to constants.
- Adopted Paper's JSpecify nullness annotations: every plugin package is `@NullMarked`, replacing the remaining JetBrains `@NotNull` annotations.
- Bumped the project version to 3.0.0 and the Paper API compile/test target to Paper 26.3 Build #190 (STABLE); the CI smoke test is pinned to the same build.
- The code-quality workflow now also smoke-tests the plugin on the pinned Folia 26.3 alpha build 3 (headless boot, plugin load, and command responses, including a check that no raw placeholders leak into the output).
- Routed timed work through Paper's global/async schedulers and player-specific work through entity schedulers.
- The schedule status line is now rendered through the message service with literal-safe placeholders instead of raw string replacement.
- Updated the SpotBugs Gradle plugin to 6.5.12.
- Updated the Gradle wrapper to 9.8.1.
- Local Folia testing is available via the pinned `runFolia` Gradle task (Folia 26.3 alpha build 3, working directory `run/folia/`).
- README and MODRINTH descriptions now match the current behavior: whitelists cover player names, UUIDs, and worlds, and custom language files are documented under `plugins/EndLock/lang/`.

### Removed
- Removed the unused `history.header` message key from all eight language files; the config validator no longer requires it. History output has used the paginated `history-header-page` key since 2.0.0.

### Fixed
- Loading a language file no longer fails silently: errors while reading the bundled language file or the English fallback are logged as warnings with their cause.
- The update checker now parses the GitHub releases payload as JSON (Gson, provided by the Paper API) instead of a hand-written regular expression, with tests for missing or malformed fields.
- The update checker now uses the JDK `HttpClient` with explicit UTF-8 decoding, request timeouts, and an HTTP status check instead of `URLConnection` (which decoded with the platform default charset).
- Fixed the release workflow so release tags point at the pushed commit: new tags are created with `--target` and existing tags are moved on every release, as documented. The `v3.0.0-beta` tag that was created at the default branch is corrected by the next run.
- The `/endlock stats` header now replaces `%blockedcount%`; a new test checks that every placeholder used by the `stats-header` messages is supplied. The French stats line no longer labels the blocked count as "Déverrouillages".
- Release notes are now generated against the most recent stable release instead of the nearest tag, so beta notes list every change since v2.1.0 (merge commits are omitted). The v3.0.0-beta notes were regenerated accordingly.
- The release template now lists Folia support in the requirements, the compatibility table, and the installation steps.

### Compatibility status
- Folia is supported: the plugin declares `folia-supported: true` and was verified against Folia 26.3 alpha build 3 with a console smoke test. The server boots, the plugin loads, and command paths such as `/endlock status`, `/endlock lock`, `/endlock stats`, `/endlock schedule status`, `/endlock history status`, and `/endlock undo` respond without errors. PaperMC still marks the Folia 26.3 builds as ALPHA, and player-driven paths were not exercised with a live player.

## [2.1.0] - 2026-10-02

### Fixed
- Very large history page numbers no longer overflow during pagination; decimal values outside the `int` range safely resolve to an empty page.
- Locale-sensitive lowercasing no longer breaks history filters, placeholder identifiers, export extensions, or per-world bypass permissions.
- Async evacuation completions are ignored after plugin shutdown, and scheduler shutdown races are handled safely.
- Natural `/endlock lock in ...` and `/endlock unlock in ...` aliases are available to users with `endlock.toggle` alone.

### Changed
- Updated the Paper API target to Paper 26.3 Build #142 (BETA); the local test server uses the latest Paper 26.3 build.
- Updated the Gradle wrapper to 9.8.0.

## [2.0.2] - 2026-09-18

### Fixed
- Persisted scheduled lock/unlock targets now keep their mode and absolute datetime after reloads instead of silently losing the schedule type.
- Undo now clears the previous state only after a successful state transition, avoiding accidental state resets.
- Blocked-teleport logging records the actual source world instead of the player's current world.
- Paused schedules remain paused after a server restart instead of being armed automatically.
- Oversized or overflowing `lock in` / `unlock in` durations are rejected with the normal localized error response.
- Direct `lock` and `unlock` command visibility now matches their required `endlock.admin` permission.
- Corrected generated release command permissions and date/time syntax in the GitHub release template.
- Updated the `endlock.admin` permission description to cover all administrative commands.
- Evacuation now snapshots online players before asynchronous teleports to avoid iteration side effects.
- Evacuation targets support namespaced world keys while retaining legacy plain world names.
- Command, history, undo, and validation responses now use Adventure Components with literal-safe placeholders.
- Release metadata and docs are aligned to the 2.0.2 beta release for the Paper 26.3 RC-3 line.

## [2.0.1] - 2026-09-09

### Changed
- Updated the Paper API dependency to `26.3-rc-3.build.1-alpha`.
- Bumped `api-version` to `26.3` and the local test server to Paper `26.3-rc-3`.
- Updated README and Modrinth documentation to Paper 26.3.

### Fixed
- Evacuation stats and messages are now applied on the main thread instead of the `teleportAsync` callback thread.
- Null or blank `language` and `scheduled-unlock.action` config values fall back to defaults instead of crashing enable/reload.
- Null or blank `evacuation.target-world` falls back to the default world search; validator reports empty target when evacuation is enabled.
- `lock in` / `unlock in` now require `endlock.toggle` as documented (direct `lock` / `unlock` still require `endlock.admin`); fixed mismatched duration argument names that broke both natural aliases.
- Corrected `test` command permission docs to `endlock.admin` in README and Modrinth.
- History export with filter is reachable via Brigadier: `history [page] [json|csv] [player|action <value>]` including format + filter + value.
- Negative `grace-period.duration` is clamped instead of crashing the scheduler.
- Invalid or past `scheduled-unlock` config values are logged and disabled on boot instead of firing a surprise lock/unlock; persisted overdue targets still execute.
- Blank `/endlock reason` is rejected with usage instead of persisting an empty reason.
- History export reports `history-export-failed` on I/O errors (new key in all 8 languages) and uses millis + counter filenames to avoid collisions.
- Reload preserves undo state and cancels pending evacuation and grace-period tasks.

## [2.0.0] - 2026-08-23
### Maintenance
- Replaced deprecated Paper metadata access with `getPluginMeta()`.
- Replaced deprecated `URL(String)` construction with URI-based URL creation.
- Fixed update checks for `-SNAPSHOT` versions.
- Removed redundant `TabCompleter` declaration and unused non-metrics fields.
- Made `/endlock reload` refresh logging, MiniMessage, PlaceholderAPI, countdown, and update-checker settings.
### Added
- `/endlock` (with aliases `/lock`, `/el`) is now registered as a native Brigadier command via Paper's lifecycle API.
- New localized message keys in all 8 languages: `usage`, `test-disabled`, `scheduled-unlock-set-days`, `scheduled-unlock-set-at`.
- Added missing `already-locked` / `already-unlocked` keys to the ES, FR, IT, JA, RU, and ZH language files.
- Scheduled locking with `/endlock lockin <minutes>` and `/endlock lockat <yyyy-MM-dd> <HH:mm>`.
- Schedule inspection and clearing with `/endlock schedule status` and `/endlock schedule clear`.
- UUID-, world-, and world-permission-based bypass rules for End access.
- Optional warning and evacuation of players already inside the End when locking.
- Added PlaceholderAPI values for status, reason, remaining seconds, target time, blocked count, and schedule action.
- Structured lock history with pagination and JSON/CSV export.
- Filter lock history by player or action: `/endlock history [page] [json|csv] [player|action <value>]`
- History exports now use timestamped filenames to prevent overwrites.
- Verified and documented that Folia is not currently supported; Paper 26.2 remains the target platform.
- Completed localized message keys for scheduling, evacuation, and audit history in all supported languages.
- English messages for EndLock functionality including notifications and commands
- Enhanced MiniMessage formatting for broadcast messages and join notification
- Centralized lock state transitions with consistent persistence, broadcasts, history, undo behavior, and scheduler cleanup
- Configurable End world scope, End return blocking, and End gateway blocking
- Countdown task for scheduled unlocks, plus `/endlock cancel` and `/endlock reason <reason>`
- Persistent bounded lock history in `plugins/EndLock/history.yml`
### Performance
- Blocked-attempt stats are kept in memory and persisted on lock/disable instead of saving the whole config on every denied access.
- End evacuation teleports players asynchronously (`teleportAsync`).
- Hot-path config values (End scope, gateway blocking, logging/stats toggles) are cached and refreshed on enable/reload.
- Remaining schedule time is computed via `ZonedDateTime`, so DST transitions no longer shift effective durations.
### Changed
- Portal and teleport denial share a single event listener (`PlayerPortalEvent` extends `PlayerTeleportEvent`).
- Main class split into focused services: `MessageService`, `ScheduleManager`, and `EvacuationService`.
- Remaining German log messages and comments translated to English.
- Update gradle wrapper to version 9.7.1 and improve startup scripts for consistency
- Update version to 2.0.0-SNAPSHOT
- Refactor: extract duplicate logging code into writeToLogFile method
- Translated bStats startup log message from German to English
- Reload and shutdown now cancel scheduled, preview, countdown, and grace-period tasks cleanly
- Preview notifications honor `preview-notifications.enabled`
- Pinned the Paper API dependency to `26.2.build.112-stable` for reproducible builds.
- Synchronized command, permission, configuration, and language documentation.
- Sound effects use the Adventure sound API (`Key` based): configured names are validated, enum style constants like `BLOCK_ANVIL_LAND` map to `minecraft:block.anvil.land`, and invalid values warn once instead of failing silently.
- bStats charts report the live lock state; `MetricsManager` works on `LockEnd` directly and uses the `PLUGIN_ID` constant.
- The grace period now starts centrally in the lock state transition, so scheduled locks behave exactly like manual ones.
- Access attempts during an active grace period are no longer counted or logged as blocked attempts.
- New localized message key `grace-period-active` added in all 8 languages.
- README, MODRINTH.md and config.yml document only existing options again.
- Tab completion only offers subcommands the sender may execute; status and stats remain public.
- Migrated the build scripts to the Kotlin DSL (`build.gradle.kts` / `settings.gradle.kts`) with identical task behavior; the release workflow extracts the version from `build.gradle.kts` now.

### Added
- JUnit 5 unit tests for update version comparison, schedule time parsing and duration formatting, whitelist bypass resolution (names, UUIDs, worlds, permissions), and history filters.
- Language files live in a `lang` folder: bundled files ship under `lang/`, custom files belong in `plugins/EndLock/lang/`; legacy files sitting in the plugin root are migrated there automatically on load (nothing is deleted; if the move fails the legacy location keeps working).
- Bundled English messages act as defaults for missing keys, so partial or outdated custom language files no longer blank out messages.
- Natural duration aliases for scheduled locks: `/endlock lock in 5m` and `unlock in 7d` behave like `lockin`/`unlockin`, and both accept unit suffixes (`90m`, `2h`, `7d`, case-insensitive) that schedule the exact point in time. Bare numbers keep their legacy meaning (minutes/days).
- Non-player entities are blocked from entering the End too (`end.block-entities`, default on). A single handler covers portals, gateways and plugin teleports via `EntityTeleportEvent` inheritance, and gateway travel honors `block-end-gateway` for entities like it does for players.
- Config migration via `config-version` (currently 2): legacy configs are upgraded automatically on enable and reload - obsolete keys (`end.block-return`, `actionbar`, `join-notifications.show-remaining`, `whitelists.entities`, `metrics`) are removed, missing options are merged from the bundled defaults, and every user value survives.
- History rotation: `history.max-entries` (default 1000) replaces the hardcoded 100-entry cap and `history.retention-days` (default 30, <=0 keeps forever) drops entries older than the window; both apply after reload and are validated by `/endlock validateconfig`.
- `/endlock stats` now also lists unlocks and evacuated players; new placeholders `%lockend_unlock_count%` and `%lockend_evacuated%`.
- Unit tests covering the full End access rule matrix (locked/unlocked/bypass/gateway/world scope/grace period, players and entities), config migration, history rotation and schedule date edge cases.

### Removed
- Unused `PermissionCache` class.
- Redundant try/catch around Adventure's `sendActionBar`.
- `commands` section from `plugin.yml` (commands register programmatically via Brigadier).
- Bundled `adventure-api` dependency; Adventure is provided by `paper-api`.
- Dead config options: `end.block-return` (its guard could never take effect), `actionbar.use-alt-char` / `actionbar.alt-char`, and `join-notifications.show-remaining`.
- Unused entity whitelist (`whitelists.entities`) including `WhitelistChecker#canBypass(Entity)`.
- The `metrics.enabled` option: bStats opt-out is handled globally via the bStats plugin config (`plugins/bStats/config.json`) instead of a duplicate switch in EndLock's config.
- The misleading literal `endlock.bypass.world.*` entry from plugin.yml; per-world bypass permissions are granted dynamically as `endlock.bypass.world.<worldname>`.

### Fixed
- Update checker: `update-checker.notify-ops` (console) and `update-checker.notify-chat` (in-game) are now independent channels; disabling chat no longer suppresses all notifications.
- Default lock reason is now resolved from `lock-reasons.default` with fallback to the top-level `lock-reason` key (previously read a non-existent key).
- Bundled language files are loaded as UTF-8, fixing mojibake for JA/ZH/RU on platforms with a non-UTF-8 default charset.
- Preview notifications are parsed through the MiniMessage/legacy pipeline instead of being sent as raw strings.
- Grace period restarts cleanly when re-locking during an active grace period and is cancelled on manual unlock.
- Unknown subcommands now show usage instead of silently toggling the lock state.
- Rate-limit map entries are cleared on player quit, preventing unbounded memory growth.
- Update release configuration for v2.0 branch
- Undo now restores the previous state through the normal state-transition path
- Update checking, MiniMessage fallback, and configured log paths are more robust
- Portal and teleport denial logic is shared and runs at high priority for consistent handling
- Configuration validation now checks schedule modes and dates, numeric ranges, supported languages, and required message keys.
- Scheduled unlocks persist an absolute target time and no longer reset after restarts or reloads.
- Long unlock and preview schedules use wall-clock rechecks instead of one large tick delay.
- Command permissions are enforced per subcommand, keeping public status and test commands accessible through all aliases.
- Grace period no longer unlocks the End permanently when it runs out: the lock stays in place and only its enforcement is delayed (attempts are allowed with a localized hint while active).
- `/endlock pause` cancels both lock and unlock preview notifications; the lock preview previously kept firing while the schedule was paused.
- Executed scheduled actions stop their countdown task and pending previews instead of leaving an idle repeating timer behind.
- `/endlock test` enforces `endlock.admin` as documented in plugin.yml instead of being callable by every player.
- `/endlock unlockat` rejects datetimes in the past, matching the existing validation of `/endlock lockat`.
- Unknown language codes fall back to English instead of German.
- The `%lockend_remaining%` PlaceholderAPI value renders as `yyyy-MM-dd HH:mm` instead of a raw ISO timestamp.
- MiniMessage tags in user-provided input (lock reasons, history filter values, actor names) are escaped via `MiniMessage#escapeTags` so they render literally instead of injecting formatting.
- Pending scheduled actions survive manual toggles: a scheduled lock still executes after a manual unlock instead of silently dying until reload or restart, and pause/resume no longer depends on the current lock state.
- `/endlock unlockin` validates positive day counts like `/endlock lockin` does for minutes, and both commands catch their own invalid input instead of leaking an exception into the executor.
- bStats charts report fresh values after `/endlock reload` instead of re-reading a stale config object captured at startup.
- Custom namespaced sound keys keep their underscores (`mymod:epic_sound_blast`); only enum style constants like `BLOCK_ANVIL_LAND` are translated to dotted keys.
- Impossible dates in scheduled commands are rejected with a strict resolver instead of being silently rounded: `/endlock lockat 2026-02-30 12:00` previously planned February 28th without any warning.
- Stats now record every real state change: scheduled locks/unlocks and undo count towards the lock/unlock totals (the old `recordStats` flag suppressed them).
- Evacuation warning and teleport respect the `end.worlds` scope; players in unscoped End worlds are no longer evacuated although entering there is allowed.
- `/endlock reason` no longer re-creates the removed legacy `lock-reason` key after a migration cleaned it up.
- bStats charts read only volatile state from the async submission thread instead of touching the main-thread-bound configuration (removes a rare ConcurrentModificationException risk) and use locale-safe uppercase for language codes.
- The config validator requires the newer grace period and stats message keys.
- Parsed message templates are cached per language key (invalidated on reload); hot paths such as broadcasts, countdowns, denial hints and previews parse once and reuse the rendered component for every recipient. Placeholder values are inserted as literal components, making MiniMessage injection impossible by construction.
- `/endlock` is now a native Brigadier command tree: permissions are enforced per node so clients only see executable subcommands, arguments carry server-side suggestions, and `lock in <duration>` / `unlock in <duration>` are modeled natively. Unknown subcommands show Brigadier's built-in error instead of the custom usage line.
- Bundled language files are resolved under `lang/messages_<code>.yml` inside the jar again, fixing fresh installs that showed raw message keys instead of localized text.
- `EvacuationService` is now instantiated on enable; previously the field stayed null and every lock/unlock crashed with a NullPointerException (pre-existing bug).

## [1.6.1] - 2026-08-18
### Fixed
- Improved AsyncLogger shutdown and processing loop
- Ensured delay is never negative in PreviewNotificationManager
- Added early return when logFile is null in logAction and logAttempt to prevent NPE

## [1.6.0] - 2026-08-17
### Added
- Dependabot configuration for automatic Gradle and GitHub Actions updates
- Code quality workflow (Checkstyle, SpotBugs, Tests) running on PR/Push
- Checkstyle and SpotBugs plugins with default configurations
- Preview notifications feature fully integrated (scheduled unlock/lock previews)
- Sound effect configuration reload on `/reload`
- AsyncLogger properly restarted on config reload to avoid resource leaks
- Updated Gradle wrapper to 9.7
- Updated Java target version to 25 (while maintaining compatibility)
- **Lock reasons**: Customizable reason displayed when blocking (e.g., "Maintenance", "Event in progress") - can be configured in `config.yml` and used in broadcast messages
- **Grace period**: Temporary unlock after locking to allow players to exit safely - configurable duration in seconds
- **Player/entity whitelists**: Whitelisted players/entities can bypass the lock - configured in `config.yml` with `/whitelist add` command
- **Preview notifications**: Warn players X seconds before automatic lock/unlock - configurable in `config.yml`
- **Sound effects**: Play custom sounds when attempting to access locked End - configurable in `config.yml`
- **Attempt rate limiting**: Prevent log spam from rapid attempts - configurable in `config.yml`
- **Detailed attempt logging**: Log player name, source world, method used (portal/command/teleport) - fully configurable in `config.yml`
- **Countdown timers**: Visible countdown before scheduled lock/unlock - visible in chat during scheduled events
- **Pause/resume schedules**: Temporarily override scheduled events with `/endlock pause` and `/endlock resume` (permission: `endlock.admin`)
- **Lock history**: View recent lock/unlock actions with `/endlock history` (permission: `endlock.history`) - shows last 10 entries with timestamps
- **Undo last action**: Quickly reverse the most recent lock/unlock command with `/endlock undo` (permission: `endlock.undo`) - reverses last recorded action
- **Configuration validator**: Check `config.yml` for errors with `/endlock validateconfig` (permission: `endlock.validate`) - validates YAML syntax and required settings
- **Cached permission lookups**: Optimize permission and configuration checks - uses PermissionCache for faster lookups
- **Asynchronous logging**: Move file I/O off main thread to prevent lag - async logger prevents server performance impact
- **Mobile-friendly alias**: `/el` as short alias for `/endlock`
### Fixed
- NullPointerException in LockReasonManager.getReasons() when lock-reasons section missing
- Case-sensitive player name comparison in WhitelistChecker (now case-insensitive)
- GracePeriodTask active flag made volatile for correct visibility between threads
- AsyncLogger thread leak on reload (previous instances now shut down)
- Missing preview notification scheduling for scheduled lock/unlock events
### Changed
- GracePeriodTask logic unchanged (still unlocks after lock; behavior confirmed as intended)
- Updated build.gradle to include gradlePluginPortal() for plugin resolution
- Updated checkstyle config to minimal rule set
- Updated SpotBugs version to 6.5.10 (compatible with Gradle 9+)
- Updated `config.yml` with new v1.6 options (preview-notifications, sound-effects, lock-reasons, grace-period, whitelists, logging.rate-limit-seconds, scheduled-unlock.countdown)
- Updated `messages_en.yml` and `messages_de.yml` with new message keys
- Updated `plugin.yml` with new commands and permissions
- Consolidated all subcommands (history, undo, validateconfig) to be accessible only via `/endlock`, `/lock`, and `/el` aliases to avoid command conflicts with other plugins

## [1.5.0] - 2026-08-14
### Added
- Reload command: `/endlock reload` (and `/lock reload`) to reload configuration without restart.
- Permission `endlock.reload` (default: op) for the reload command.
- Tab completion for the `reload` subcommand.
- Default language set to English (`en`).
- All log messages and comments translated to English for consistency.
- Helper method `miniMsg(String)` for MiniMessage usage.
- Scheduled unlock now uses exact delay until the configured time (supports both days and datetime).
### Changed
- Updated `plugin.yml` usage strings to include `reload` in the command aliases.
- Updated `messages_en.yml` and `messages_de.yml` with `reload-success` key.

## [1.4.0] - 2026-07-04
### Added
- Optional join notifications for players joining while the End is locked
- Scheduled unlock support with `/endlock unlockin <days>` and `/endlock unlockat <yyyy-MM-dd> <HH:mm>`
- `/endlock stats` for basic lock and block counters
- Clickable update notification links in chat for admins
- Better GitHub release templates and cleaner release pages
- PlaceholderAPI and MiniMessage preparation for upcoming integration support
### Changed
- Bumped plugin version to `1.4.0`
- Release workflow now builds cleaner stable and beta release pages
- Beta releases keep a single experiment tag (`v1.4.0-beta`) that is updated on every beta push
- Operator update notifications are now English, clickable, and link directly to the GitHub release page
### Configuration
New config options in `config.yml`:
```yaml
broadcast:
  enabled: true
  use-actionbar: true
  notify-all: true

logging:
  enabled: true
  log-file: "EndLock.log"
  log-attempts: true

test-command:
  enabled: true
```
### CI/CD & Automation
- **GitHub Actions Workflows** configured for automated releases:
  - `release.yml`: Stable releases on push to `main`
    - Automatically builds JAR with Gradle
    - Creates GitHub Release with tag `v1.3`
    - **Cleans up all beta tags** (`v1.3-beta.*`) when stable release is created
    - Sets as "Latest Release" on GitHub
  - `beta-release.yml`: Pre-releases on push to `beta` branch
    - Creates pre-releases with tags `v1.3-beta.1`, `v1.3-beta.2`, etc.
    - Useful for testing before stable release
    - Both workflows automatically upload the plugin JAR
### Notes
- Build the release JAR with `./gradlew shadowJar` and upload the resulting
  `build/libs/lock-end-1.3.jar` to GitHub Releases or Modrinth.
- **Backward Compatibility**: Toggle command (no arguments) still works as before.
- All new features are opt-in via `config.yml`
- **Automated Releases**: Just push to `main` or `beta` branch – GitHub Actions handles the rest!

## [1.3] - 2026-06-16
### Added
- **Tab Completion**: Full tab completion support for `/endlock` and `/lock` commands.
  - Available options: `status`, `lock`, `unlock`, `test`
  - Works with both command aliases
- **Explicit Subcommands**: New dedicated subcommands for lock/unlock operations.
  - `/endlock lock` – Explicitly lock the End
  - `/endlock unlock` – Explicitly unlock the End
  - `/endlock status` – Check current lock status (no permission required)
  - `/endlock test` – Test if portal blocking works (Ops only, configurable)
- **Broadcast System**: Automatic alerts when End is locked/unlocked
  - Configurable in `config.yml` (`broadcast.enabled`, `broadcast.use-actionbar`, `broadcast.notify-all`)
  - Can send actionbar messages instead of chat
  - Can notify all players or only Ops
- **Logging & History**: Track all lock/unlock events and access attempts
  - Log file created in `plugins/EndLock/logs/EndLock.log`
  - Records who locked/unlocked and when (timestamp format: `yyyy-MM-dd HH:mm:ss`)
  - Optional: log all attempted portal/teleport access to locked End
  - Configurable in `config.yml` (`logging.enabled`, `logging.log-file`, `logging.log-attempts`)
### Changed
- **Paper 26.2 Support**: Updated to Paper 26.2 (was 26.1.2)
  - `paper-api` dependency updated to `26.2.build.+`
  - `api-version` in `plugin.yml` set to `26.2`
  - Server runtime updated to `26.2`
  - Command syntax in `plugin.yml` updated to reflect new subcommand options
  - README requirements updated to Paper 26.2
  - Improved command feedback (e.g., "End is already locked!" when trying to lock twice)
### Configuration
New config options in `config.yml`:
```yaml
broadcast:
  enabled: true
  use-actionbar: true
  notify-all: true

logging:
  enabled: true
  log-file: "EndLock.log"
  log-attempts: true

test-command:
  enabled: true
```

## [1.2] - 2026-06-15
### Added
- bStats integration (shaded) with plugin id 32010 to collect anonymous metrics.
- Update checker that queries the GitHub Releases API and notifies online Ops.
- `shadowJar` configured to shade bStats into the plugin package.
- New configuration options in `config.yml` for `update-checker` and `metrics`.
### Changed
- Project version bumped to `1.2`.
### Notes
- Build the release JAR with `./gradlew shadowJar` and upload the resulting
  `build/libs/lock-end-1.2.jar` to GitHub Releases or Modrinth.

## [1.1] - previous
- Initial public release baseline (prior changelog entries omitted).

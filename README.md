# EndLock

EndLock controls access to the End dimension. The 4.x monorepo includes a
Paper/Folia plugin, Fabric and NeoForge mods, and a limited vanilla datapack.

[![FastStats servers](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Dservers)](https://faststats.dev/project/lock-end)
[![FastStats downloads](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Ddownloads)](https://faststats.dev/project/lock-end)
[![FastStats online players](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Donline_players)](https://faststats.dev/project/lock-end)

## Platforms

| Platform | Target | Artifact | Status |
|---|---|---|---|
| Paper | Minecraft 26.4 (Paper API build 61-alpha) | `lock-end-<version>.jar` | ALPHA target; console-verified |
| Folia | Minecraft 26.3 (Build 30 STABLE) | `lock-end-<version>.jar` | Console-verified; no 26.4 build published |
| Fabric | Minecraft 26.4 | `lock-end-fabric-<version>.jar` | Compile-verified; not shipped in the 4.2.0 beta (FastStats 26.3 SDK blocks the boot) |
| NeoForge | Minecraft 26.4 (NeoForge 26.4.0.16-beta) | `lock-end-neoforge-<version>.jar` | Boot-verified on the 26.4 beta; FastStats paused until a 26.4 SDK ships |
| Vanilla datapack | Vanilla | `lock-end-datapack-<version>.zip` | Limited feature set; in-game verification pending |

Forge is not currently supported. The datapack cannot prevent travel before it
happens; use a mod or plugin for stronger enforcement. See the
[datapack notes](datapack/README.md) for the vanilla limitations.

### Platform limitations (End entry / respawn)

| Capability | Paper / Folia | Fabric | NeoForge |
|---|---|---|---|
| End gateway blocking (`end.block-end-gateway`) | Yes | No (Paper-only) | No (Paper-only) |
| Hard respawn redirect out of the End | Yes | No (Paper-only) | No (Paper-only) |
| Entry enforcement | Pre-cancel events | Arrival-bounce + tick scan (no pre-cancel API) | `EntityTravelToDimensionEvent` pre-travel veto |

Shared 4.x API access: Paper via Bukkit `ServicesManager`; Fabric via
`LockEndFabricMod.getApi()`; NeoForge via `LockEndNeoForgeMod.getApi()`
(see [docs/api/shared-api.md](docs/api/shared-api.md)).

### Verification backlog

Remaining in-game / live checks (do not treat as already verified):

- Folia player-driven paths (travel, respawn, evacuation, join/grace, player
  commands) with a live player
- Datapack in-game vanilla verification

## Features

- Lock or unlock the End, with persistent state across restarts.
- Block player travel through portals and common teleport paths.
- Schedule locks and unlocks; pause, resume, or cancel schedules.
- Set a lock reason and optionally warn or evacuate players already in the End.
- Paper/Folia adds history, undo, permissions, placeholders, and the public
  read-only plugin API.
- Fabric and NeoForge expose the shared `LockEndApi`; NeoForge also registers
  named permission nodes (`lockend.admin|reload|toggle|history|undo`).
- Fabric optionally integrates with [Mod Menu](https://modrinth.com/mod/modmenu)
  (links, icon, info screen). NeoForge registers a Mods-list Config button
  for the same info screen. Neither edits `config/lock-end.json` in-game;
  use `/endlock` / the JSON file. Mod Menu and Catalogue are not required.

Platform commands and capabilities vary. `/endlock lock`, `/endlock unlock`,
and `/endlock status` are available on the Paper plugin and both mods. The
datapack provides the lock/unlock/status subset through functions.

## Install

Download the artifact for your platform from
[GitHub Releases](https://github.com/vwtfafa/lock-end/releases) or
[Modrinth](https://modrinth.com/plugin/lock-end). Install it as a plugin, mod,
or datapack using the standard location for that platform, then restart or
reload the world/server.

Paper, Fabric and NeoForge target the Minecraft 26.4 release and Java 25;
Folia remains on Minecraft 26.3. The Paper plugin keeps API version 26.3 as its
minimum for the verified Folia baseline. See the platform notes above for
current verification status. Fabric is compile-verified on 26.4 but does not
boot there yet: FastStats has no 26.4 mod SDK, and the bundled 26.3 SDK is
rejected by Fabric Loader on 26.4. Fabric's in-game and singleplayer
verification was on 26.3. NeoForge runs on the 26.4 beta with the same FastStats
SDK only on the compile classpath, so metrics and error tracking stay paused
there until upstream publishes a 26.4 artifact; its in-game verification was on
26.3. The client-optional label means clients do not need the mod to join a
multiplayer server. Multiplayer End locking is enforced server-side.

## Metrics

FastStats metrics and context-aware error reports are enabled on Paper/Folia,
Fabric, and NeoForge. The Fabric and NeoForge adapters configure FastStats on
both client and dedicated-server runtimes, including singleplayer. Set
`LOCKEND_FASTSTATS_TOKEN` in the server environment to override the bundled
public project token. Reports may include platform details and error messages
or stack traces. Paper/Folia also retains bStats for the initial releases;
bStats can be disabled in its global configuration.

## Build from source

The repository includes a Gradle wrapper:

```bash
./gradlew build
```

The build produces platform artifacts in the corresponding module's
`build/libs/` directory.

## Links

- [Shared 4.x API](docs/api/shared-api.md)
- [3.1 API contract](docs/3.1-api-contract.md)
- [3.1 integration guide](docs/3.1-integration-guide.md)
- [Releases](https://github.com/vwtfafa/lock-end/releases)
- [Issues and support](https://github.com/vwtfafa/lock-end/issues)
- [License](LICENSE) (MIT)

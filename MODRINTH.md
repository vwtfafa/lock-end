# EndLock

Lock and unlock access to the End dimension. EndLock 4.x supports Paper/Folia,
Fabric, NeoForge, and a limited vanilla datapack.

[![FastStats servers](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Dservers)](https://faststats.dev/project/lock-end)
[![FastStats downloads](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Ddownloads)](https://faststats.dev/project/lock-end)
[![FastStats online players](https://img.shields.io/endpoint?url=https%3A%2F%2Ffaststats.dev%2Fapi%2Fshields%2Flock-end%3Fmetric%3Donline_players)](https://faststats.dev/project/lock-end)

[![GitHub repository](https://img.shields.io/badge/GitHub-source-black?logo=github)](https://github.com/vwtfafa/lock-end)

## Platforms

| Platform | Target | Artifact | Status |
|---|---|---|---|
| Paper | Minecraft 26.4 (Paper API build 61-alpha) | `lock-end-<version>.jar` | ALPHA target; console-verified |
| Folia | Minecraft 26.3 (Build 30 STABLE) | `lock-end-<version>.jar` | Console-verified; no 26.4 build published |
| Fabric | Minecraft 26.4 | `lock-end-fabric-<version>.jar` | Compile-verified; not shipped in the 4.2.0 beta (FastStats 26.3 SDK blocks the boot) |
| NeoForge | Minecraft 26.4 (NeoForge 26.4.0.16-beta) | `lock-end-neoforge-<version>.jar` | Boot-verified on the 26.4 beta; FastStats paused until a 26.4 SDK ships |
| Vanilla datapack | Vanilla | `lock-end-datapack-<version>.zip` | Limited feature set |

Forge is not currently supported. The datapack cannot block travel before it
happens; use a plugin or mod for stronger enforcement.

## Features

- Lock/unlock the End and check its status.
- Block player travel into the End through common paths.
- Schedule locks and unlocks on the plugin and mod platforms.
- Paper/Folia also offers evacuation, history, undo, permissions, placeholders,
  and a public read-only plugin API.

Commands and options differ by platform. See the
[GitHub README](https://github.com/vwtfafa/lock-end#platforms) and
[datapack notes](https://github.com/vwtfafa/lock-end/blob/beta/datapack/README.md)
for details.

## Install

Download the artifact for your platform from the
[latest GitHub release](https://github.com/vwtfafa/lock-end/releases) or this
Modrinth page. Install it in the platform's plugin, mod, or datapack location,
then restart or reload the world/server.

Paper, Fabric and NeoForge target the Minecraft 26.4 release and Java 25;
Folia remains on Minecraft 26.3. The Paper plugin keeps API version 26.3 as its
minimum for the verified Folia baseline. Fabric is compile-verified on 26.4 but
does not boot there yet: FastStats has no 26.4 mod SDK, and the bundled 26.3 SDK
is rejected by Fabric Loader on 26.4. Fabric's in-game and singleplayer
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
public token. Reports may include platform details and error messages or stack
traces. Paper/Folia retains bStats for the initial releases; bStats can be
disabled in its global configuration.

## Links

- [Source and issues](https://github.com/vwtfafa/lock-end)
- [Changelog](https://github.com/vwtfafa/lock-end/blob/beta/CHANGELOG.md)
- [License](https://github.com/vwtfafa/lock-end/blob/beta/LICENSE)

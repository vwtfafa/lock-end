## 🔒 Lock-End @TITLE@

@WARNING@

**Requirements:** Paper or Folia @PAPER@+, Java @JAVA@ — plus Fabric (Loader 0.20.1+, Fabric API) or NeoForge 26.3.0.119+ mods, or a vanilla server for the datapack

### 📋 Changes since @BASE_LABEL@

@CHANGELOG@

### 📜 Commands

| Command | Description | Permission |
| ------- | ----------- | ---------- |
| `/endlock` | Toggle the End lock | `endlock.toggle` |
| `/endlock lock` | Lock the End | `endlock.admin` |
| `/endlock unlock` | Unlock the End | `endlock.admin` |
| `/endlock unlockin <time>` | Schedule unlock (e.g. 7d, 12h) | `endlock.toggle` |
| `/endlock unlockat <date> <time>` | Schedule unlock (e.g. `2026-07-01 18:00`) | `endlock.toggle` |
| `/endlock lockin <minutes>` | Schedule a future lock | `endlock.toggle` |
| `/endlock lockat <date> <time>` | Schedule a future lock at specific time | `endlock.toggle` |
| `/endlock lock in <duration>` / `unlock in <duration>` | Admin schedule aliases (e.g. `5m`, `7d`) | `endlock.admin` |
| `/endlock status` | Show current lock status | — |
| `/endlock stats` | Show plugin statistics | — |
| `/endlock test` | Test if portal blocking works | `endlock.admin` |
| `/endlock schedule status` | Show active scheduled action | `endlock.admin` |
| `/endlock schedule clear` | Clear the active schedule | `endlock.admin` |
| `/endlock reason <text>` | Set a lock reason (broadcast with announcements) | `endlock.admin` |
| `/endlock cancel` | Cancel the pending scheduled action | `endlock.admin` |
| `/endlock evacuate preview` / `execute` | Preview or eject players currently in the End | `endlock.admin` |
| `/endlock history` | View recent lock/unlock history | `endlock.history` |
| `/endlock history <page> [player\|action <value>]` | Filter history by player or action | `endlock.history` |
| `/endlock history [json\|csv] ...` | Export history as JSON or CSV download | `endlock.history` |
| `/endlock undo` | Undo the last lock/unlock action | `endlock.undo` |
| `/endlock validateconfig` | Validate configuration file | `endlock.validate` |
| `/endlock reload` | Reload configuration without restart | `endlock.reload` |
| `/endlock pause` | Pause scheduled timers | `endlock.admin` |
| `/endlock resume` | Resume paused scheduled timers | `endlock.admin` |
| `/lock` | Alias for `/endlock` | `endlock.toggle` |
| `/el` | Short alias for `/endlock` (mobile-friendly) | `endlock.toggle` |

All three platforms expose the same `/endlock` command tree; the vanilla
datapack instead provides the in-game functions `/function
lockend:lock|unlock|status|evacuate` plus `/function lockend:set_spawn`.

### 🔌 Integrations

- **PlaceholderAPI** — `%lockend_status%`, `%lockend_remaining%`, `%lockend_remaining_seconds%`, `%lockend_unlock_at%`, `%lockend_target_time%`, `%lockend_lock_reason%`, `%lockend_reason%`, `%lockend_blocked_count%`, `%lockend_unlock_count%`, `%lockend_unlocks%`, `%lockend_evacuated%`, `%lockend_schedule_action%`, `%lockend_schedule_active%`
- **MiniMessage** — Full RGB & gradient message support

### 🧱 Compatibility

| Platform | Version | Support |
| -------- | ------- | ------- |
| **Paper** | @PAPER@+ | ✅ Recommended production baseline |
| **Purpur** | @PAPER@+ | ✅ Works |
| **Folia** | @PAPER@+ | ✅ Supported (console-verified; CI pins Folia 26.3 Build 30) |
| **Fabric** | Loader 0.20.1+, Minecraft 26.4, Fabric API 0.169.2+26.4 | ⚠️ Compile-verified on 26.4; in-game verified on 26.3 only (FastStats has no 26.4 SDK yet) |
| **NeoForge** | 26.3.0.119+ | ✅ Supported |
| **Vanilla datapack** | Minecraft 26.3 | ⚠️ Limited subset |

### 📦 Installation

1. Download the artifact for your platform below:
   - **Paper / Folia / Purpur:** `lock-end-@VERSION@.jar` → `plugins/` folder
   - **Fabric:** `lock-end-fabric-@VERSION@.jar` → `mods/` folder (with Fabric API)
   - **NeoForge:** `lock-end-neoforge-@VERSION@.jar` → `mods/` folder
   - **Vanilla datapack:** `lock-end-datapack-@VERSION@.zip` → `<world>/datapacks/` (limited subset — run `/function lockend:set_spawn` once as an operator)
2. Restart the server (Java @JAVA@).
3. Edit `plugins/EndLock/config.yml` (Paper/Folia) or `config/lock-end.json` (Fabric/NeoForge) if needed.

### 📚 Documentation

- [README](https://github.com/vwtfafa/lock-end/blob/@BRANCH@/README.md) – Full docs & examples
- [Modrinth](https://modrinth.com/plugin/lock-end) – Download on Modrinth

---

*Built from commit @GITHUB_SHA@ on @BUILD_DATE@*
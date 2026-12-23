# Changelog

All notable changes to this project will be documented in this file.

The format is based on Keep a Changelog, and this project adheres to Semantic Versioning.

## [2.3.1] - 2026-12-23
### Fixed
- **City chests can no longer give out the same loot twice.** Clicking a chest again while it was still loading could show it full a second time, and a chest left open while a city's loot came back could put the old loot over the new.
- **A chest you place in a city that is still waiting for approval stays yours.** Before, it turned into a loot chest for everyone once the city was approved.
- **A city found while the database is briefly away is picked up later.** Before, it was skipped until the next restart.
- **Approving or deleting a city while its blocks are being saved now sticks.**

### Changed
- **Supports Minecraft 26.4.1.**

## [2.3.0] - 2026-12-13
### Added
- **One download for every Minecraft version.** The same jar now runs on 1.21.1 and every newer version, so there is no `-mc26` or `-mc263` jar to pick any more. Servers on those old downloads update to it by themselves.
- **Supports Minecraft 26.4.** Brittle ice in a protected city no longer cracks or breaks, icicles hanging in it stay put, and menu text keeps its line breaks on the 26.4 game. Ancient City chests can now hold the new chiseled soulshale, as in vanilla.
- **`/ancient setup`**, a short tour through the main settings. It opens as a menu on Minecraft 1.21.6 and newer, and runs in chat on older versions. Every answer counts straight away and is saved in `config.yml` with its comments. Staff with the new `bac.setup` permission get a reminder about it when they join, which `setup.reminder` in `config.yml` turns off.

### Changed
- **Smaller download** (5.8 MB down to 2.3 MB): the plugin now uses the SQLite and MySQL database drivers your server already has.
- **The connection to a MySQL database is now encrypted** whenever the MySQL server offers it, so the password and data no longer travel in plain text. A new `database.mysql.ssl` setting can require it (`always`) or switch it off (`off`, only for a MySQL server on the same machine). It is added to your `config.yml` by itself.
- **The chat line for a newly found city and `/ancient list` now count "buildings"** instead of "pieces", the same word the menu and `/ancient info` use.
- **Dispensers just outside a protected city can no longer place, pour or light anything inside it** (covered by `protection.block-place`). This gap existed on every version.
- **Teleporting to a city no longer lands you on pointed dripstone, icicles or brittle ice.**
- **The setup window is wider**, so each answer's explanation reads in two lines instead of four.

## [2.2.0] - 2026-09-24
### Added
- **A separate download for Minecraft 26.3.** Servers on 26.3 should use the jar ending in `-mc263`.
- **Protection now also stops buckets, fire, pistons and mobs.** Before, only breaking, placing and explosions were stopped, so a city could still be flooded, burned, pulled apart with pistons or changed by mobs such as endermen.
- **Update settings in `config.yml`.** A new `update` section sets how the update checker behaves, including `mode: off`.
- **New settings are added to your `config.yml` by themselves** when you update. Your own settings are kept, and the old file is saved as `config.yml.bak`.
- **Deleting a city now asks first.** `/ancient delete <number>` now tells you what will be lost and needs confirmation. In the menu, the delete button needs a shift-click.

### Fixed
- **City chests on the edge of a building now give every player their own loot.** Cities you already have are corrected by themselves at startup.
- **Items can no longer be duplicated out of a city chest.** Three methods are closed. Whatever chest is still open is saved at shutdown.
- **A database hiccup no longer replaces the loot staff set up for a chest.** It used to roll new loot over the edited loot.
- **Two players opening a brand-new chest at the same moment now find the same loot.**
- **MySQL works.** One table broke MySQL entirely.
- **Big chest contents save on MySQL.** A chest full of shulker boxes could be too large to save, so the chest went back to how it was before.
- **Snapshots saved before 2.0 restore again.** Snapshots from before the plugin-rename could not be read, so those cities could not be restored.
- **Restoring a city no longer freezes the server.** It now works through the city a chunk at a time. Saving a snapshot also uses far less memory.
- **Saving and restoring the same city at once is refused** with a message, instead of both running and mixing up the result.
- **Opening the chest that starts a loot refresh no longer waits for the city to be restored** (with `snapshot.auto-reset-on-refresh` on). The restore now runs next to it.
- **Teleporting to a city puts you inside it, on solid ground.** `/ancient tp` and the Teleport button dropped you above the city, inside solid deepslate. On Folia they did not work at all.
- **Banning a player who is not online no longer freezes the server.** Names are now only looked up among players who have joined before.
- **Time spent in a city is no longer lost on restart,** and teleporting in or out of a city now counts.
- **The "Approving city" message above the hotbar always goes away,** even when approving fails.
- **A city that could not be saved because the database was briefly away is found again** the next time a player goes near it, instead of after a restart.
- **Deleting a city also deletes its snapshot,** and the city is found again when players go near it again, instead of only after a restart.
- **Update downloads pick the right jar.** Every release carries all three downloads, and the update checker took whichever came first, which could be the one for a different Minecraft version.
- **Stopping the server during an update check no longer prints errors.**
- **Spectators opening a city chest no longer use up their loot** for when they play normally.
- **`/ancient check` names the right permission** (`bac.bypass.protection`, not the old name).
- **Hoppers next to city chests cost less.** Every hopper move on the server used to do a slow check first.
- **Tab completion lists `open`** and only suggests what matches what you typed.
- **When the database cannot be opened, `/ancient` says so,** instead of claiming the plugin is still starting.
- **Long ban reasons save on MySQL.** Reasons over 255 characters are cut short instead of failing.

### Changed
- **Plainer wording** in chat, the menu, `config.yml` and the documentation.
- **A smaller download,** about 1 MB less, thanks to some code cleanup.
- **Up-to-date built-in libraries,** including the SQLite and MySQL database drivers.

### Note
- **Snapshots saved by this version cannot be read by older versions.** If you ever go back to an older version, save your snapshots again after downgrading.

## [2.1.0] - 2026-07-20
### Changed
- **Usage metrics moved from bStats to FastStats.** The same settings and feature counts, still no player data. The server-wide opt-out is now `plugins/faststats/config.properties`; `metrics.enabled: false` in config.yml is unchanged. City count is now reported as a plain number rather than a pre-bucketed range.

### Added
- **Opt-in error reporting.** New `metrics.error-reporting` in config.yml, **off by default**, sends error reports from Better Ancient Cities so bugs get fixed without anyone reporting them. It is separate from `metrics.enabled` because an error report can include folder names.

## [2.0.0] - 2026-07-11
### Changed
- **The plugin is now Better Ancient Cities.** Same free plugin, new name, part of the ESMP rebrand. The project now lives at https://github.com/ESMP-FUN/BetterAncientCities.
- Main command is `/ancient` (aliases `/bac`, legacy `/acp`, `/ancientcity`). Permissions moved from `acp.*` to `bac.*`; old grants keep working as legacy aliases.
- Internal packages moved to `com.esmpfun.betterancientcities`.

### Added
- Your `plugins/AncientCityPro/` folder is copied across on first start, and the old folder is kept as a backup.

## [1.1.1] - 2026-07-10
### Added
- **Anonymous usage metrics (bStats).** Settings and feature counts only, no player data. Opt out via `metrics.enabled: false` in config.yml or globally in `plugins/bStats/config.yml`.
- **World exclusion.** New `discovery.excluded-worlds` list in config.yml keeps ACP from registering Ancient Cities in named worlds, handy when a second overworld has cities you want to leave vanilla. Cities registered before a world was excluded keep working; remove them with `/ancient delete <id>`.

### Changed
- Updated the bundled PluginPulse updater to v0.8.0 (configurable source order, authenticated private-repo updates, Jenkins update source).

## [1.1.0] - 2026-07-05
### Added
- **Built-in update checking.** BetterAncientCities now checks GitHub Releases for new versions and notifies admins. The new `/ancient update` command adds `check`, `download` (fetch a new build, verify its checksum, back up the current jar, and stage it in the server's update folder to install on the next restart), `restore` (roll back), and `status`. Default `notify` (announce only), set `update.mode` to `download` or `auto-stage` in config.yml to enable installs. Powered by [PluginPulse](https://github.com/darkstarworks/PluginPulse).

## [1.0.2] - 2026-06-30
### Fixed
- **Approving a city gave no feedback until its snapshot finished, so the `[approve]` link could be clicked several times, each starting another approval.** Approving now responds instantly (chat link, `/ancient approve`, or the GUI button): a confirmation line, an animated busy indicator on the action bar while the snapshot is captured, then a result line. Repeat clicks while an approval is already running are ignored ("already approving #N..."), so a slow capture can no longer pile up duplicate approvals.

## [1.0.1] - 2026-06-30
### Changed
- **The discovery message now matches `/ancient list` and works straight from chat.** A newly-discovered city is announced as a `/ancient list`-style line: clickable green coordinates teleport you to the city, and a yellow **[approve]** (or **[menu]** once active) lets you approve/open it without typing, click the coords, look it over, click approve. Bold text was removed from both the alert and `/ancient list`; the colours stay, at normal weight.

## [1.0.0] - 2026-06-30
### Added
- **Initial release.** Turns naturally-generated Ancient Cities into renewable, multiplayer-ready content. Standalone, no dependency on TrialChamberPro or any other plugin.
- **Auto-discovery**, cities register themselves as their chunks load (plus a startup sweep over already-loaded chunks), using the server's own generated-structure data for exact bounds and precise chest provenance. Discovered cities are **pending** until an operator approves them (`discovery.require-approval`, default on); flip it off to make them active on contact.
- **Per-player chest loot**, every player who opens a city container gets their own private copy (Lootr-style), so the second player in never finds gutted chests. Containers are never modified; a shared template is rolled once and operators can sneak-open a container to edit it.
- **Per-city refresh cycle**, the first player to loot a city starts its refresh window (`loot.refresh-hours`, default 12); when it elapses, that city's loot is fresh again. Each city runs its own timer, so cities refresh staggered rather than all at once.
- **Griefing protection**, bounds-based, per structure piece (expanded by `protection.piece-padding`): the structure is protected from breaking, placing, and explosions regardless of block type, while the natural Deep-Dark terrain between the ruins stays mineable.
- **Snapshots**, capture a city's structure and restore it on demand, reverting griefing and sculk spread to a pristine state. A baseline is captured automatically on approval; an optional `snapshot.auto-reset-on-refresh` ties a restore to the loot cycle.
- **Admin GUI** (`/ancient menu`), browse cities, teleport, approve, capture/reset snapshots, see live occupancy, view per-player stats, inspect exactly what each player looted (with a visual diff against the original), and ban/unban, no YAML editing required.
- **Per-player stats & loot bans**, containers looted, time in city, deaths, and denied griefing attempts, tracked per player per city; bar a player from looting a specific city.
- **`/acp` command suite**, `menu`, `list`, `info`, `approve`, `delete`, `tp`, `open`, `check`, `snapshot`, `reset`, `ban`/`unban`/`bans`, `resetloot`, `reload`. `/ancient check` reports whether a block is protected independently of your operator bypass.
- **SQLite (default) or MySQL** storage with connection pooling; the MySQL driver is bundled.
- **Paper / Folia / Purpur**, Java 21+. A separate `-mc26` jar targets Minecraft 26.x.

[2.2.0]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v2.1.0...v2.2.0
[1.0.2]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v1.0.0...v1.0.1

# Changelog

All notable changes to Better Ancient Cities are documented in this file.
The format follows [Common Changelog](https://common-changelog.org/) (with an Unreleased section) and [Semantic Versioning](https://semver.org/).

## [Unreleased]

## [2.3.1] - 2026-12-23

### Added
- Support Minecraft 26.4.1.

### Fixed
- Stop city chests from giving out the same loot twice while they load or while a city's loot comes back.
- Keep a chest you place in a city that is still waiting for approval as your own.
- Pick up a city found while the database is briefly away without waiting for a restart.
- Remember approving or deleting a city while its blocks are being saved.

## [2.3.0] - 2026-12-13

### Changed
- Cut the download from 5.8 MB to 2.3 MB by using the SQLite and MySQL database drivers your server already has.
- Encrypt the MySQL connection whenever the MySQL server offers it, with a new `database.mysql.ssl` setting.
- Count "buildings" instead of "pieces" in the chat line for a new city and in `/ancient list`.
- Widen the setup window so each explanation reads in two lines.

### Added
- Ship one jar for Minecraft 1.21.1 and every newer version, which servers on the old `-mc26` and `-mc263` jars update to by themselves.
- Support Minecraft 26.4, protecting brittle ice and icicles in cities and adding chiseled soulshale to city chests.
- Add `/ancient setup`, a short tour of the main settings, with a join reminder for staff that `setup.reminder` turns off.

### Fixed
- Stop dispensers just outside a protected city from placing, pouring, or lighting anything inside it.
- Avoid pointed dripstone, icicles, and brittle ice when teleporting to a city.

## [2.2.0] - 2026-09-24

*Snapshots saved by this version cannot be read by older versions, so save them again if you ever go back.*

### Changed
- Ask for confirmation before deleting a city, and need a shift-click on the delete button in the menu.
- Add new settings to your `config.yml` by themselves when you update, and keep the old file as `config.yml.bak`.
- Use plainer wording in chat, the menu, `config.yml`, and the documentation.
- Cut the download by about 1 MB.

### Added
- Add a separate `-mc263` download for Minecraft 26.3.
- Protect cities against buckets, fire, pistons, and mobs such as endermen.
- Add an `update` section to `config.yml` that sets how the update checker behaves.

### Fixed
- Give every player their own loot from chests on the edge of a building, and correct existing cities at startup.
- Close three ways to duplicate items out of a city chest.
- Keep loot set up by staff through a database hiccup, and show two players opening a new chest the same loot.
- Make MySQL storage work, including very full chests and long ban reasons.
- Restore snapshots from before 2.0, and save and restore cities without freezing the server.
- Teleport inside the city on solid ground, on Folia too.
- Stop banning an offline player from freezing the server, and keep time spent in a city through restarts.
- Find a city again after it was deleted or could not be saved, without a restart.
- Download the jar made for your Minecraft version when updating.
- Stop spectators from using up their loot, and make hoppers beside city chests cost less.
- Correct the permission in `/ancient check`, tab completion, and the message shown when the database cannot be opened.

## [2.1.0] - 2026-07-20

### Changed
- Move usage metrics from bStats to FastStats, still without player data, with the server-wide opt-out in `plugins/faststats/config.properties`.

### Added
- Add optional error reports (`metrics.error-reporting`), off by default.

## [2.0.0] - 2026-07-11

*The plugin is now called Better Ancient Cities.*

### Changed
- **Breaking:** Rename the plugin, its main command to `/ancient`, and its permissions to `bac.*`, while old commands and permission grants keep working.

### Added
- Copy your `plugins/AncientCityPro/` folder across on first start and keep the old folder as a backup.

## [1.1.1] - 2026-07-10

### Changed
- Let the updater use a source order you choose, private repositories, and Jenkins.

### Added
- Collect anonymous usage metrics without player data, which `metrics.enabled: false` turns off.
- Add `discovery.excluded-worlds` to leave Ancient Cities in chosen worlds alone.

## [1.1.0] - 2026-07-05

### Added
- Check for new versions and tell admins, with `/ancient update` to check, download, restore, and see the status.
- Install updates on the next restart when `update.mode` is set to `download` or `auto-stage`.

## [1.0.2] - 2026-06-30

### Fixed
- Answer at once when a city is approved, show progress above the hotbar, and ignore repeated clicks while it runs.

## [1.0.1] - 2026-06-30

### Changed
- Announce new cities in the style of `/ancient list`, with coordinates to teleport and a button to approve or open the menu.

## [1.0.0] - 2026-06-30

*First release.*

### Added
- Find naturally generated Ancient Cities by themselves as players explore, and wait for an operator to approve them.
- Give every player their own copy of each chest's loot, and let operators edit it.
- Bring a city's loot back after a set time, 12 hours by default, on its own timer for each city.
- Protect city buildings from breaking, placing, and explosions while the terrain between them stays mineable.
- Save a copy of each city and restore it on demand or with each loot refresh.
- Manage cities, snapshots, looted items, and player bans in `/ancient menu`.
- Track containers looted, time spent, deaths, and stopped griefing per player and city.
- Store data in SQLite or MySQL, and run on Paper, Folia, and Purpur.

[2.2.0]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v2.1.0...v2.2.0
[1.0.2]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/ESMP-FUN/BetterAncientCities/compare/v1.0.0...v1.0.1

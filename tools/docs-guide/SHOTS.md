# Docs pictures: shot list

Every picture in `docs/.gitbook/assets/`, in the order they are taken. Each
one depends only on the shots above it. `install.sh` builds the server,
`crops.py` cuts the full grabs into the pictures the pages use.

## The setup

* **Server.** `test-servers/profiles/bac-docs-26.3`, made by `install.sh`:
  Paper 26.3-258, offline mode, port 25599, only the Better Ancient Cities jar
  from `build/libs`, seed `emerald-smp`, peaceful, console commands not echoed
  to ops. Gamerules set once from the console: `advance_time false`,
  `advance_weather false`, `log_admin_commands false`,
  `show_advancement_messages false`, then `time set noon`, `weather clear`.
* **The city.** `locate structure minecraft:ancient_city` gives the city at
  1568, -1120. It is found as #1 (corners 1459 -52 -1229 to 1677 -22 -1012,
  102 buildings). Chests used: 1568 -44 -1124 (rolls one golden apple, only in
  the player data list) and the ice box at 1552 -50 -1092 (the loot shots).
* **Plugin settings.** All defaults. The tour in the pictures keeps every
  default (question 1 off, the rest on, every 12 hours).
* **Player.** The hidden test client as `BSTester` (offline account): an
  operator in creative for the staff shots, deopped and in survival for the
  player shots. Night vision from the console
  (`effect give BSTester minecraft:night_vision infinite 0 true`).
* **Client.** Minecraft 26.3 on Xephyr `:5` at 1280x800, GUI scale 2, FOV 70,
  render distance 2, max FPS 15, sound off. Chat cleared before each chat shot
  (F3+D). Driven with `drive.py` here.
* **The setup reminder** only shows to an operator who never opened the tour. To
  retake shot 1, stop the server and delete
  `plugins/BetterAncientCities/setup-state.yml` first.

## Positions

| What | Console command |
| --- | --- |
| Facing the first chest | `tp BSTester 1568.5 -44 -1127.5 facing 1568.5 -44.9 -1123.5` |
| Facing the ice box | `tp BSTester 1550.5 -50 -1091.5 facing 1552.5 -50.9 -1091.5` |
| Looking at the floor by the ice box | `tp BSTester 1550.5 -50 -1091.5 facing 1550.5 -51.62 -1088.5` |
| The griefed room (F1) | `tp BSTester 1568.5 -44 -1128.5 facing 1568.5 -45.2 -1123.5` |
| Above the city's frame (spectator, F1) | `tp BSTester 1568.5 -32 -1146.5 facing 1568.5 -40 -1120.5` |

`tp ... facing` aims from the feet, so the target's height is given 1.62
blocks lower than the point to look at.

## Shots

| # | Grab | Picture | Page | What it shows | Needs |
| --- | --- | --- | --- | --- | --- |
| 1 | 01-join | setup-reminder.png | installation | [BAC] Want to set up ... [Start the setup] | First join, operator, tour never opened |
| 2 | 02-step1 | tour-reset-on-refresh.png | quick-start | Question 1 of 10, Currently Off | `/ancient setup` |
| 3 | 03-step2 | tour-approval.png | quick-start | Question 2 | Turn off |
| 4 | 04-step3 | tour-refresh.png | quick-start | Question 3, five choices | Turn on |
| 5 | 07-step6 | tour-protection.png | quick-start, store page | Question 6 | Every 12 hours, Turn on, Turn on |
| 6 | 12-finish | tour-finish.png | quick-start | Setup complete | Turn on x5 |
| 7 | 13-discovered | discovery-message.png | first-city, store pages | Discovered Ancient City #1 [pending] | Done, F3+D, `tp BSTester 1568 120 -1120` |
| 8 | 14-list | command-list.png | first-city | `/ancient list` | F3+D |
| 9 | 15-info | command-info.png | first-city | `/ancient info 1` | F3+D |
| 10 | 16-approve | command-approve.png | first-city | `/ancient approve 1` | F3+D, wait 8 seconds |
| 11 | 18-chest | player-chest.png | what-players-see | The first chest in its room | Night vision, deop, survival, facing the first chest, F3+D |
| 12 | 19-loot | player-loot.png | what-players-see, store page | Ancient City Loot | Facing the ice box, `use` |
| 13 | 21-protected | player-protected.png | what-players-see | This Ancient City is protected. | Shift-click four stacks out, Escape, diamond pickaxe, looking at the floor, `attack 2.5` |
| 14 | 22-banned | player-banned.png | what-players-see | You are not allowed to loot this Ancient City. | Console `ancient ban 1 BSTester Emptied every chest`, facing the ice box, `use` |
| 15 | 23-menu-list | menu-cities.png | staff-menu | City list, city tooltip | Op, creative, `clear`, `/ancient menu`, hover the city |
| 16 | 24-menu-city | menu-city.png | staff-menu | City #1, details tooltip | Click the city, hover the lodestone |
| 17 | 25-menu-restore | menu-restore.png | snapshots-and-resets | Restore from snapshot tooltip | Hover the compass |
| 18 | 26-menu-players | menu-players.png | player-data | Player tooltip | Player data, hover the head |
| 19 | 27-menu-player-chests | menu-player-chests.png | player-data | Ice box tooltip, 23 slots left | Click the head, hover the first chest |
| 20 | 28-menu-compare | menu-compare.png | player-data, store page | Red panes, Taken tooltip | Click it, hover the first red pane |
| 21 | 29-menu-chests | menu-chests.png | per-player-loot | City chest list, tooltip | Escape, `/ancient open 1`, Chests, hover the first |
| 22 | 30-menu-chest-loot | menu-chest-loot.png | per-player-loot | Loot at 1552, -50, -1092 | Click it |
| 23 | 31-template | loot-template.png | per-player-loot | Loot for everyone (editing) and the chat note | Escape, facing the ice box, `sneakuse` |
| 24 | 32-check | command-check.png | protection | `/ancient check` | Escape, looking at the floor, F3+D |
| 25 | 33-bans | command-bans.png | player-data | `/ancient bans 1` | F3+D |
| 26 | 34-snapshot | command-snapshot.png | snapshots-and-resets | City #1 saved | F3+D, grab after 8 seconds |
| 27 | 35-griefed | griefed.png | snapshots-and-resets | Hole, dirt and cobblestone in the first chest's room | The griefed room, console `fill`/`setblock` (see below), F1 |
| 28 | 36-reset-chat | command-reset.png | snapshots-and-resets | City #1 restored | F1, F3+D, `/ancient reset 1` |
| 29 | 37-restored | restored.png | snapshots-and-resets | The same room put back | F1 |
| 30 | 38-hero | hero-city.png | docs README, store page | The frame in the city's middle | Spectator, above the frame, F1 |
| 31 | 39-menu-refresh | menu-refresh.png | per-player-loot | Refresh loot now tooltip | F1, creative, `/ancient open 1`, hover the clock |
| 32 | 40-refreshed | command-refreshed.png | per-player-loot | Loot in city #1 refreshed | Click the clock, Escape |

The griefing for shot 27, from the console:
`fill 1567 -45 -1126 1569 -45 -1126 minecraft:air`,
`setblock 1566 -44 -1125 minecraft:dirt`,
`setblock 1570 -44 -1125 minecraft:cobblestone`,
`setblock 1570 -43 -1125 minecraft:cobblestone`.

Afterwards: `ancient unban 1 BSTester`, then
`python3 tools/docs-guide/crops.py <grab folder>` and
`oxipng -o 4 --strip safe docs/.gitbook/assets/*.png`.

# Protection

An approved city's buildings are protected from griefing. This page says what
counts as the city, what is stopped, and how to check a block.

## What is protected

Protection goes by position, not by block type. Ancient Cities are mostly plain
deepslate, so a list of protected blocks would miss most of the city. Instead,
every block inside one of the city's buildings, and up to 3 blocks around it, is
protected whatever it is made of. The plain rock between the buildings can still
be mined.

Inside that area:

* Players can't break blocks.
* Players can't place blocks or pour water and lava (tour: "Stop players placing
  blocks"). The same setting stops a dispenser just outside the city from
  placing, pouring or lighting anything inside it.
* Fire can't be lit, can't spread and can't burn anything.
* Pistons can't push or pull blocks.
* Mobs can't change blocks (endermen picking up blocks, for example), and arrows,
  tridents or other things shot by players or mobs can't break blocks.
* On Minecraft 26.4 and newer, brittle ice doesn't crack or break when someone
  walks on it, and icicles hanging in a building don't fall.
* Creepers, TNT and other explosions leave the buildings alone (tour: "Stop
  explosions").

Each time a player is stopped, "This Ancient City is protected." shows above
their hotbar (tour: "Tell players why"), and it counts as a blocked griefing
attempt in [Player data](player-data.md).

Sculk spreading from the city's own catalysts is not stopped, as it is part of
how the city lives. A [restore](snapshots-and-resets.md) takes it back.

## Step 1 - Check a block

Operators skip the protection, so breaking a block as an operator proves
nothing. Look at a block instead and run:

```
/ancient check
```

<figure><img src="../.gitbook/assets/command-check.png" alt="Chat: /ancient check - snow at 1550, -50, -1089. Inside a city #1 (active). Part of a city building (or within 3 blocks of one) yes. Protected right now YES. You have bac.bypass.protection, so you can still break it."><figcaption></figcaption></figure>

* **Inside a city** says which city the block is in, and whether it is active.
* **Part of a city building** says whether the block is in the protected area.
* **Protected right now** is the answer, ignoring your own bypass.

The yellow line at the end explains anything that gets in the way: a city still
waiting for approval, protection switched off in `config.yml`, or, as here, your
own bypass.

## Step 2 - Let staff build

`bac.bypass.protection` lets someone build in a protected city, for repairs or
decoration. Operators have it. To give it to a builder group without making them
operators, with LuckPerms:

```
/lp group builder permission set bac.bypass.protection true
```

{% hint style="success" %}
**Only testing on your own?** Take the bypass away from yourself for a moment,
try to break a block, then give it back:

```
/lp user <your name> permission set bac.bypass.protection false
/lp user <your name> permission unset bac.bypass.protection
```
{% endhint %}

Next: [Snapshots and resets](snapshots-and-resets.md).

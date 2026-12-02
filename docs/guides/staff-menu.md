# The staff menu

Everything the commands do is also in one menu. Open it with:

```
/ancient menu
```

You need `bac.admin`, which operators have.

## The list of cities

<figure><img src="../.gitbook/assets/menu-cities.png" alt="The Ancient Cities menu with one city, its tooltip showing World world, Center 1568, -37, -1120, Buildings 102, Status active, Click to manage"><figcaption></figcaption></figure>

Every city the plugin knows is one block here: green for active, orange for
waiting for approval. Hover over it for where it is; click it to manage it. With
more than 45 cities, the arrows at the bottom turn the page.

## One city

Clicking a city opens its own screen. Hovering over the top-left block shows its
details:

<figure><img src="../.gitbook/assets/menu-city.png" alt="The City #1 screen with its details: from 1459, -52, -1229 to 1677, -22, -1012, Buildings 102, Status active, Players inside now 1, Snapshot saved"><figcaption></figcaption></figure>

The buttons in the middle row, from left to right:

| Button | What it does | More on |
| --- | --- | --- |
| **Teleport here** (ender pearl) | Takes you to a safe spot in the middle of the city. | |
| **Approve city** (green dye) | Only on a pending city. Switches it on. | [Your first Ancient City](../getting-started/first-city.md) |
| **Player data** (head) | What each player looted, how long they spent here, deaths, loot bans. | [Player data and loot bans](player-data.md) |
| **Chests** (chest) | The loot in each of the city's chests. | [Chest loot and refreshes](per-player-loot.md) |
| **Refresh loot now** (clock) | Every player finds full chests again. | [Chest loot and refreshes](per-player-loot.md) |
| **Save snapshot** (spyglass) | Saves the city's blocks as they are now. | [Snapshots and resets](snapshots-and-resets.md) |
| **Restore from snapshot** (compass) | Puts the saved blocks back. | [Snapshots and resets](snapshots-and-resets.md) |

**Delete city** (red block, bottom right) forgets the city with its saved
chests, player data, loot bans and snapshot. It needs a shift-click, so it can't
happen by accident. A deleted city is found again the next time someone goes
near it, as a new pending city.

{% hint style="info" %}
`/ancient open 1` jumps straight to city #1's screen. The **[menu]** button in
`/ancient list` does the same.
{% endhint %}

Next: [Chest loot and refreshes](per-player-loot.md).

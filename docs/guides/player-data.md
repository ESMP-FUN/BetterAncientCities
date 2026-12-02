# Player data and loot bans

For each city, the plugin keeps track of who looted what, how long they spent
there, how often they died and how often protection stopped them. This page
shows where to find it, and what to do about a player who abuses a city.

## Step 1 - Open a city's players

In `/ancient menu`, open the city and click **Player data**. Each player who
looted, visited or tried to grief the city has a head here. Hover over one:

<figure><img src="../.gitbook/assets/menu-players.png" alt="City #1 players. BSTester: Chests looted 2, Time in city 0m, Deaths 0, Blocked griefing attempts 3, Banned from looting yes, and the three click hints"><figcaption></figcaption></figure>

* **Chests looted.** How many of the city's chests they have opened.
* **Time in city.** Added up each time they leave the city or the server.
* **Deaths** inside the city.
* **Blocked griefing attempts.** How often protection stopped them breaking,
  placing or pouring something.
* **Banned from looting**, see Step 3.

## Step 2 - See what a player took

Click the player's head. Every chest they opened in this city is listed, with how
many filled slots they left in it:

<figure><img src="../.gitbook/assets/menu-player-chests.png" alt="City #1 player loot: Chest at 1552, -50, -1092, Filled slots left 23, Click to see what they took"><figcaption></figcaption></figure>

Click a chest to compare their copy with the loot for everyone:

<figure><img src="../.gitbook/assets/menu-compare.png" alt="BSTester's copy of the chest: red panes where items were taken, and the tooltip Taken, Originally 2x Packed Ice"><figcaption></figcaption></figure>

* **A red pane** is a slot they emptied. Hover over it to see what was there.
* **A glowing item** is a slot they took part of, or swapped for something else.
* **A plain item** was not touched.

The paper in the bottom row is a reminder of these three.

## Step 3 - Deal with a player

Back on the list of players, the head takes three kinds of click:

* **Shift-click:** let them loot the city fresh. Their copies in this city are
  cleared, so every chest is full for them again. Handy after a lost
  inventory or a bug.
* **Right-click:** ban them from looting this city, or lift the ban. A banned
  player can still walk through the city, but every chest says
  "You are not allowed to loot this Ancient City."

The same with commands, where a ban can also carry a reason:

```
/ancient resetloot 1 Steve
/ancient ban 1 Steve Emptied every chest
/ancient unban 1 Steve
/ancient bans 1
```

<figure><img src="../.gitbook/assets/command-bans.png" alt="Chat: Banned from looting city #1 (1): BSTester - Emptied every chest"><figcaption></figcaption></figure>

A ban counts for one city only. To keep someone out of every city, ban them in
each one.

Next: [Protection](protection.md).

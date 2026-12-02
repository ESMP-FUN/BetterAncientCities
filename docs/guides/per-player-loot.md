# Chest loot and refreshes

Every city chest has one set of **loot for everyone**, and each player gets
their own copy of it. This page shows where that loot comes from, how to look at
it and change it, and how it comes back.

## Where the loot comes from

The first time anyone opens a city chest, the plugin rolls Minecraft's normal
loot for it once and keeps that as the chest's loot for everyone. Every player's
copy starts from it, and every refresh brings back the same items. The real
chest in the world keeps its own loot table and is never emptied.

## Step 1 - Look at a city's chests

In `/ancient menu`, open the city and click **Chests**:

<figure><img src="../.gitbook/assets/menu-chests.png" alt="City #1 chests, one chest listed: Chest at 1552, -50, -1092, Filled slots 27, Click to see the loot"><figcaption></figcaption></figure>

A chest shows up here once any player has opened it. Click one to see its loot
for everyone:

<figure><img src="../.gitbook/assets/menu-chest-loot.png" alt="Loot at 1552, -50, -1092: snowballs, suspicious stew, packed ice and golden carrots"><figcaption></figcaption></figure>

This screen only shows the loot; it can't be changed from here.

## Step 2 - Change the loot for everyone

Stand at the chest, **sneak, and open it** (you need `bac.admin`). Instead of
your own copy you get the loot for everyone, ready to edit:

<figure><img src="../.gitbook/assets/loot-template.png" alt="The window Loot for everyone (editing), and the chat note: You are editing what every player finds in this chest. Changes apply to players who have not opened it yet."><figcaption></figcaption></figure>

Add, take out or swap items like in any chest. When you close it, the change is
saved. Players who already opened this chest keep their own copy until the next
refresh; everyone else finds the new loot.

{% hint style="info" %}
Sneaking only opens the edit window for staff. A normal player who sneaks just
gets their own copy.
{% endhint %}

## Step 3 - Let the loot come back by itself

Each city has its own clock, set by "How often chests fill up again" in the tour
(`loot.refresh-hours` in `config.yml`):

1. The first player to loot a city starts its clock.
2. Until the clock runs out, every player keeps their own copy.
3. After that, the next player to open a chest in the city refreshes it: every
   copy is cleared and the clock starts again.

Because each clock starts when that city is first looted, cities refresh at
different times instead of all at once. With **Never** (`0`), chests never fill
up again by themselves.

## Step 4 - Refresh a city by hand

On the city's screen, click **Refresh loot now**:

<figure><img src="../.gitbook/assets/menu-refresh.png" alt="City #1 screen with the tooltip: Refresh loot now. Every player finds full chests again the next time they open one."><figcaption></figcaption></figure>

<figure><img src="../.gitbook/assets/command-refreshed.png" alt="Chat line: Loot in city #1 refreshed. (2 saved chests cleared)"><figcaption></figcaption></figure>

Every player's copies in that city are cleared straight away. The city's clock
keeps running as it was. To give only one player a fresh start, see
[Player data and loot bans](player-data.md).

{% hint style="warning" %}
A refresh clears whatever players left in their copies. City chests are not
storage, which is worth telling your players.
{% endhint %}

Next: [Player data and loot bans](player-data.md).

# Snapshots and resets

A snapshot is a saved copy of every block in a city's buildings, including the
empty space inside them. Restoring it puts all of those blocks back, which
undoes griefing and the sculk that spread since.

## Step 1 - Save a snapshot

Approving a city already saves one (tour: "Save a city when it is approved").
To save the city as it is now, for example after repairing it by hand, run:

```
/ancient snapshot 1
```

<figure><img src="../.gitbook/assets/command-snapshot.png" alt="Chat line: City #1 saved (644522 blocks)."><figcaption></figcaption></figure>

A new snapshot replaces the old one. Saving works through the city a few chunks
at a time, so even a big city does not freeze the server; it takes a few
seconds. The file goes into `plugins/BetterAncientCities/snapshots/`, about 1 to
2 MB per city.

## Step 2 - Put the city back

Here somebody has dug a hole into a room and left dirt and cobblestone behind:

<figure><img src="../.gitbook/assets/griefed.png" alt="A small room in the city with a hole in the floor, a dirt block and a cobblestone pillar"><figcaption></figcaption></figure>

Run:

```
/ancient reset 1
```

<figure><img src="../.gitbook/assets/command-reset.png" alt="Chat line: City #1 restored (644522 blocks)."><figcaption></figcaption></figure>

and the room is as it was saved:

<figure><img src="../.gitbook/assets/restored.png" alt="The same room with its floor whole and the dirt and cobblestone gone"><figcaption></figcaption></figure>

The menu does the same with **Save snapshot** and **Restore from snapshot** on
the city's screen:

<figure><img src="../.gitbook/assets/menu-restore.png" alt="City #1 screen with the tooltip: Restore from snapshot. Puts the city's blocks back as saved, undoing griefing and sculk spread. Players standing in changed spots can end up inside blocks."><figcaption></figcaption></figure>

{% hint style="warning" %}
A player standing where a block comes back can end up inside it. Restore a city
when nobody is exploring it, or warn players first. The city screen's tooltip
shows how many players are inside right now.
{% endhint %}

## Step 3 - Put it back with every refresh (optional)

The first tour question, "Put the city back when its loot refreshes", restores
the city by itself each time its chests fill up again. It keeps cities tidy
without staff, at the cost of the warning above, which is why it starts off. It
only works for cities that have a snapshot.

{% hint style="info" %}
Restoring only puts back blocks. It does not change anyone's chest copies; that
is what a [loot refresh](per-player-loot.md) does.
{% endhint %}

Next: [Finding more cities](city-discovery.md).

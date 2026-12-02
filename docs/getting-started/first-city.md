# Your first Ancient City

The plugin finds Ancient Cities by itself as players explore. This page follows
Emerald SMP's first city from being found to being switched on.

## Step 1 - Go near a city

Any player walking near a city is enough. To find one yourself, run:

```
/locate structure ancient_city
```

and fly there. As soon as the city's area loads, everyone with
`bac.discovery.notify` (operators, by default) gets this line:

<figure><img src="../.gitbook/assets/discovery-message.png" alt="Chat line: [BetterAncientCities] Discovered Ancient City #1 [pending] world [1459 -52 -1229] 102 buildings [approve]"><figcaption></figcaption></figure>

* **#1** is the city's number. Commands use it.
* **[pending]** means it is found, but not switched on yet (Emerald SMP chose
  "Approve new cities first" in the tour).
* **The green coordinates** teleport you to a safe spot in the city.
* **102 buildings** is how many parts Minecraft built the city from. Each one is
  protected with a little margin around it.
* **[approve]** switches the city on.

## Step 2 - Look at it first

`/ancient list` shows every city the plugin knows:

<figure><img src="../.gitbook/assets/command-list.png" alt="Chat: Ancient Cities (1), #1 [pending] world [1459 -52 -1229] 102 buildings [menu]"><figcaption></figcaption></figure>

`/ancient info 1` shows one city in full:

<figure><img src="../.gitbook/assets/command-info.png" alt="Chat: Ancient City #1, World world, From 1459, -52, -1229 to 1677, -22, -1012, Buildings 102, Status waiting for approval, Snapshot none"><figcaption></figcaption></figure>

The two corners say how far the city reaches. **Snapshot: none** means no copy of
its blocks is saved yet; approving the city saves one.

## Step 3 - Approve it

Click **[approve]** in the first chat line, or run:

```
/ancient approve 1
```

<figure><img src="../.gitbook/assets/command-approve.png" alt="Chat: Approving city #1 and saving its snapshot. This can take a few seconds. City #1 is now active. (snapshot saved, 644522 blocks)"><figcaption></figcaption></figure>

The city is now live:

* **Every player gets their own chests.** The second player to arrive still
  finds them full.
* **The city's buildings are protected.**
* **Its blocks are saved**, so you can put the city back later.

{% hint style="warning" %}
Until a city is approved, its chests are ordinary chests. A chest that somebody
empties while the city is pending stays empty for everyone after approval.
Approve new cities soon, or answer "Approve new cities first" with **Turn off**
in the tour once you trust the plugin on your world.
{% endhint %}

{% hint style="success" %}
**Only testing on your own?** Operators skip the protection, so as an operator
you can still break blocks in an approved city. The
[Protection](../guides/protection.md) page shows how to check it properly.
{% endhint %}

Next: [What players see](../guides/what-players-see.md).

# Run the setup tour

The tour asks about the plugin's main settings one at a time, in plain words,
and every answer works straight away. Ten questions, about two minutes.

## Step 1 - Open the tour

In game, as an operator, click **[Start the setup]** in the chat line, or run:

```
/ancient setup
```

On Minecraft 1.21.6 and newer the tour opens as a window. On older versions the
same questions come up in chat, with buttons to click.

## Step 2 - Read one question

Every question looks like this:

<figure><img src="../.gitbook/assets/tour-reset-on-refresh.png" alt="Question 1 of 10, Put the city back when its loot refreshes, Currently Off, with Turn on, Turn off, Skip, Pause and Stop"><figcaption></figcaption></figure>

* **The top line** says where you are, here question 1 of 10.
* **The yellow line** is the question, with what it does underneath.
* **Currently** shows the setting as it is now.
* **Turn on** and **Turn off** save your answer and go to the next question.
* **Skip** goes on and leaves the setting as it is. **Back** goes to the
  question before.
* **Pause** closes the tour; `/ancient setup continue` carries on from the same
  question later. **Stop** ends it. Answers given so far stay saved either way.

The first question is the one setting that starts off. It puts a city's blocks
back each time its chests fill up, which undoes griefing by itself, but a player
standing in a changed spot can end up inside a block. Emerald SMP leaves it
**off** for now and puts cities back by hand instead
([Snapshots and resets](../guides/snapshots-and-resets.md)).

## Step 3 - Approve new cities first

<figure><img src="../.gitbook/assets/tour-approval.png" alt="Question 2 of 10, Approve new cities first, Currently On"><figcaption></figcaption></figure>

* **On:** a newly found city waits until staff switch it on. Until then players
  loot it as in vanilla and nothing is protected. Good for checking a city first.
* **Off:** every new city works the moment it is found.

Emerald SMP keeps it **on**, so the next page can show the approval.

## Step 4 - Choose how often chests fill up

Some questions have a row of choices instead of on and off:

<figure><img src="../.gitbook/assets/tour-refresh.png" alt="Question 3 of 10, How often chests fill up again, with Every 6 hours, Every 12 hours, Once a day, Every 2 days and Never"><figcaption></figcaption></figure>

Each city has its own clock. It starts when the first player loots the city;
when it runs out, the next player to open a chest there fills the whole city up
again for everyone. Emerald SMP picks **Every 12 hours**, the default.

{% hint style="warning" %}
Anything a player leaves in a city chest is gone after a refresh. City chests
are not storage.
{% endhint %}

## Step 5 - Loot and finding cities

Questions 4 and 5 are the two main switches:

* **Own chest loot for every player.** On: each player gets their own copy of
  every city chest. Off: city chests work like normal chests.
* **Find new cities by themselves.** On: cities are found as players explore
  near them. Off: only the cities found so far are used.

Emerald SMP turns both **on**.

## Step 6 - Protection

<figure><img src="../.gitbook/assets/tour-protection.png" alt="Question 6 of 10, Protect city buildings, Currently On"><figcaption></figcaption></figure>

With protection on, the city's buildings cannot be broken, burned, flooded,
pushed by pistons or changed by mobs. The plain rock between the buildings can
still be mined. The next three questions fine-tune it:

* **Stop players placing blocks**, including pouring water and lava.
* **Stop explosions** from creepers, TNT and the rest.
* **Tell players why**, with "This Ancient City is protected." above the
  hotbar.

Emerald SMP turns all four **on**.

## Step 7 - Save a city when it is approved

The last question saves a copy of a city's blocks (a snapshot) the moment you
approve it, so you can always put the city back later. Emerald SMP keeps it
**on**.

## Step 8 - Finish

<figure><img src="../.gitbook/assets/tour-finish.png" alt="Setup complete: That's everything. Your answers are saved in config.yml."><figcaption></figcaption></figure>

Your answers are already saved in `config.yml`, with its comments left in place.
Run `/ancient setup` again at any time to change them.

{% hint style="info" %}
**Can't use the tour?** Every question is also a line in `config.yml`. Change
it there and type `/ancient reload`. The [config.yml](../configuration/config.yml.md)
page lists them all.
{% endhint %}

Next: [Your first Ancient City](first-city.md).

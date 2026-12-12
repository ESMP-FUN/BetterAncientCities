# Install it

Put the plugin on your server and check that it started. This takes about five
minutes.

## Before you start

You need:

* **Paper**, or a fork such as Purpur or Folia, on Minecraft 1.21.1 or newer.
* **Java 21** or newer. Minecraft 26.x servers already run on Java 25.

{% hint style="info" %}
Spigot and CraftBukkit will not work. Better Ancient Cities uses features only
Paper has.
{% endhint %}

## Step 1 - Download the plugin

Get `BetterAncientCities-<version>.jar` from
[GitHub Releases](https://github.com/ESMP-FUN/BetterAncientCities/releases).
The same jar works on every Minecraft version from 1.21.1 on, so there is
nothing to pick.

{% hint style="info" %}
Releases also list copies ending in `-mc26` and `-mc263`. They are the same jar,
there only so servers still on those old downloads can update themselves. You
don't need them.
{% endhint %}

## Step 2 - Install it

1. Stop your server with `/stop`.
2. Move the jar into your server's `plugins/` folder.
3. Start your server.
4. Look for these lines in the console:

```
[BetterAncientCities] Using the support for Minecraft 1.21 to 26.3.
[BetterAncientCities] /ancient setup opens as a menu.
[BetterAncientCities] Database ready (sqlite)
[BetterAncientCities] Loaded 0 Ancient Cities
[BetterAncientCities] Better Ancient Cities is ready.
```

On Minecraft 26.4 the first line says `Using the support for Minecraft 26.4.`
instead.

The plugin made a `plugins/BetterAncientCities/` folder with `config.yml` (the
settings) and `database.db` (cities and player data) in it. Saved city blocks go
into a `snapshots/` folder there later.

{% hint style="success" %}
Seeing errors instead? The [Troubleshooting](../troubleshooting.md) page has the
usual causes.
{% endhint %}

## Step 3 - Join the server

Join as an operator. A short line in chat offers the setup:

<figure><img src="../.gitbook/assets/setup-reminder.png" alt="Chat line: [BAC] Want to set up Better Ancient Cities? [Start the setup]"><figcaption></figcaption></figure>

The line comes back at most once a week, three times in all, and stops for good
once you open the setup. Everything already works with the default settings, so
the setup is a choice, not a must.

{% hint style="info" %}
**Coming from AncientCityPro?** That was the plugin's old name. On the first
start your `plugins/AncientCityPro/` folder is copied across, and the old folder
stays as a backup.
{% endhint %}

## Updating later

1. Stop your server.
2. Back up the `plugins/BetterAncientCities/` folder. It holds your cities,
   player data and snapshots.
3. Replace the old jar with the new one.
4. Start your server.

New settings are added to your `config.yml` by themselves. Your own settings are
kept, and the old file is saved as `config.yml.bak`. `/ancient update` can also
fetch the new version for you; see [Commands](../reference/commands.md).

Next: [Run the setup tour](quick-start.md).

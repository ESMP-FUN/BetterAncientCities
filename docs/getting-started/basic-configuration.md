# Settings the tour doesn't ask about

The tour covers the settings most servers change. The rest live only in
`plugins/BetterAncientCities/config.yml`, and most servers never touch them.
After editing the file, type `/ancient reload`; the few that need a restart say
so below.

## Using MySQL instead of the built-in database

The plugin keeps its data in one file, `database.db`, with nothing to install.
That is right for almost every server. If you already run a MySQL or MariaDB
server and want the data there:

```yaml
database:
  type: mysql
  mysql:
    host: localhost
    port: 3306
    database: ancientcities
    username: minecraft
    password: "PASTE-YOUR-PASSWORD-HERE"
    pool-size: 10
    ssl: if-possible
```

* **database** is the name of a database that already exists on your MySQL
  server. The plugin makes its own tables in it.
* **ssl** says whether the connection is encrypted, so nobody in between can read
  the password or the data. `if-possible` (the default) encrypts whenever your
  MySQL server offers it, and most do. `always` refuses to connect without it.
  `off` never encrypts; only use it for a MySQL server on the same machine.

The MySQL driver is built in. **Restart the server** after changing this section.
Your cities are not copied across from `database.db`, so switch before you have
cities you care about.

## Protection margin

```yaml
protection:
  piece-padding: 3
```

How many blocks around each building are protected too. It covers the
decoration Minecraft places just outside a building's walls. `3` protects three
blocks out from every wall, floor and roof; `0` protects only the buildings
themselves.

{% hint style="warning" %}
A snapshot covers the area that was protected when it was saved. After changing
`piece-padding`, save a new snapshot of each city with `/ancient snapshot <number>`.
{% endhint %}

## How a city's area is measured

```yaml
discovery:
  clamp-to-structure-y: true
  startup-sweep: true
  excluded-worlds: []
```

* **clamp-to-structure-y** keeps each city's area to the height of its
  buildings. Leave it on; off takes in more of the rock above and below.
* **startup-sweep** also checks the areas already loaded when the server starts.
* **excluded-worlds** is explained on [Finding more cities](../guides/city-discovery.md).

## Biggest city that may be saved

```yaml
snapshot:
  max-cells: 3000000
```

The largest city, in blocks, that a snapshot may hold. A real Ancient City uses
about 650,000, so the default only guards against a broken one using up memory.

## The setup reminder

```yaml
setup:
  reminder: true
```

`false` stops the chat line that offers the setup when staff join.

## Updates

```yaml
update:
  mode: notify
  check-interval-hours: 6
  require-hash: true
```

* **mode:** `off` never checks. `check-only` checks quietly; see the result with
  `/ancient update status`. `notify` (the default) also tells staff in chat, with
  a button to fetch the update; it installs on the next restart. `auto-stage`
  fetches new versions by itself, ready for the next restart.
* **require-hash** only installs a download that comes with a checksum to verify
  it. Leave it on.

**Restart the server** after changing this section.

## Usage statistics

```yaml
metrics:
  enabled: true
  error-reporting: false
```

Anonymous numbers through FastStats: the database type, the discovery settings,
how many cities a server has. No player data. `error-reporting` also sends a
report when something goes wrong in the plugin; it is off unless you turn it on,
because a report can include folder names. **Restart the server** after changing
this section.

Next: [Commands](../reference/commands.md).

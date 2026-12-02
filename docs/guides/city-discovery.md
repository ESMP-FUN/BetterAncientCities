# Finding more cities

New Ancient Cities are found by themselves as players explore. There is nothing
to set up per city. This page explains how that works, and how to keep the
plugin away from cities you want left alone.

## How a city is found

When part of the world loads, the plugin asks Minecraft whether an Ancient City
is there. If so, it saves the city along with the exact outline of each of its
buildings. There is no guessing from block types, so a chest a player placed
near the city is never mistaken for a city chest.

* **Overworld-type worlds only**, because that is where Ancient Cities are. A
  second overworld counts too.
* **When the server starts**, the areas that are already loaded are checked as
  well, so a city near spawn doesn't wait for a player to walk past.
* **Each new city** sends the chat line from
  [Your first Ancient City](../getting-started/first-city.md) to everyone with
  `bac.discovery.notify`, and the console logs it too.

With "Approve new cities first" on, every new city waits for staff. With it off,
it is active the moment it is found.

## Keep a world out

To leave every city in one world as vanilla, for example a resource world that
is reset every month, add the world's folder name to `config.yml`:

```yaml
discovery:
  excluded-worlds:
    - resource_world
```

Then type `/ancient reload`. Cities found there before keep working until you
delete them with `/ancient delete <number> confirm`.

## Stop finding new cities

Answer "Find new cities by themselves" with **Turn off** in the tour
(`discovery.enabled: false`). The cities found so far keep working; no new ones
are added.

{% hint style="info" %}
**A deleted city came back?** That is on purpose: a deleted city is found again
the next time a player goes near it, as a new pending city. To keep the plugin
out of a whole world for good, use `excluded-worlds` above.
{% endhint %}

Next: [Settings the tour doesn't ask about](../getting-started/basic-configuration.md).

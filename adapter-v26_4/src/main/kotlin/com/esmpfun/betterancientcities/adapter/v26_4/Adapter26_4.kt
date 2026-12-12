package com.esmpfun.betterancientcities.adapter.v26_4

import com.esmpfun.betterancientcities.BetterAncientCities
import com.esmpfun.betterancientcities.adapter.BaseAdapter
import com.esmpfun.betterancientcities.listeners.ProtectionListener
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.TooltipDisplay
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockFadeEvent
import org.bukkit.inventory.ItemStack

/**
 * Minecraft 26.4: menu items that keep their lore lines (the 26.4 client re-wraps every tooltip
 * line wider than 170 pixels unless the item says not to) and brittle ice.
 */
class Adapter26_4 : BaseAdapter() {
    override val versions: String = "26.4"

    override fun registerListeners(plugin: BetterAncientCities, protection: ProtectionListener) {
        plugin.server.pluginManager.registerEvents(BrittleIceProtectionListener(protection), plugin)
    }

    override fun menuItem(item: ItemStack): ItemStack {
        if (item.isEmpty) return item
        val current = item.getData(DataComponentTypes.TOOLTIP_DISPLAY)
        if (current != null && !current.splitLines()) return item
        val display = TooltipDisplay.tooltipDisplay().splitLines(false)
        if (current != null) {
            display.hideTooltip(current.hideTooltip()).hiddenComponents(current.hiddenComponents())
        }
        return item.clone().apply { setData(DataComponentTypes.TOOLTIP_DISPLAY, display.build()) }
    }
}

/**
 * A fully cracked brittle ice block breaks, and a crack spreads to brittle ice next to it, from
 * outside the city too. Both come as a fade. Cracking by players and mobs is already refused by
 * the shared protection.
 */
class BrittleIceProtectionListener(private val protection: ProtectionListener) : Listener {

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onBreak(event: BlockFadeEvent) {
        if (event.block.type != Material.BRITTLE_ICE) return
        if (protection.guards(event.block)) event.isCancelled = true
    }
}

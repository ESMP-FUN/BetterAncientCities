package com.esmpfun.betterancientcities.adapter

import com.esmpfun.betterancientcities.BetterAncientCities
import com.esmpfun.betterancientcities.listeners.ProtectionListener
import org.bukkit.inventory.ItemStack

/**
 * The calls that differ between the Minecraft versions Better Ancient Cities runs on. From 1.21
 * to 26.3 nothing does, so [BaseAdapter] serves all of them; newer lines get their own class.
 */
interface ServerAdapter {
    /** Which Minecraft versions this adapter is for, as the startup log names them. */
    val versions: String

    /** Registers the listeners only these versions can have. */
    fun registerListeners(plugin: BetterAncientCities, protection: ProtectionListener) {}

    /** The copy of [item] a player sees in a menu. */
    fun menuItem(item: ItemStack): ItemStack = item
}

/** Minecraft 1.21 to 26.3. */
open class BaseAdapter : ServerAdapter {
    override val versions: String = "1.21 to 26.3"
}

package com.esmpfun.betterancientcities.adapter

/**
 * The calls that differ between the Minecraft versions Better Ancient Cities runs on. From 1.21
 * to 26.3 nothing does, so [BaseAdapter] serves all of them; newer lines get their own class.
 */
interface ServerAdapter {
    /** Which Minecraft versions this adapter is for, as the startup log names them. */
    val versions: String
}

/** Minecraft 1.21 to 26.3. */
open class BaseAdapter : ServerAdapter {
    override val versions: String = "1.21 to 26.3"
}

package com.esmpfun.betterancientcities.setup

import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.command.CommandSender
import org.bukkit.configuration.file.YamlConfiguration
import java.io.InputStreamReader

/** The tour's wording, read from setup-texts.yml inside the jar. Lines are MiniMessage. */
class SetupTexts(private val texts: YamlConfiguration) {

    private val mm = MiniMessage.miniMessage()

    fun template(key: String): String? = texts.getString(key)

    fun send(sender: CommandSender, key: String, vararg placeholders: Pair<String, String>) {
        var text = template(key) ?: key
        for ((name, value) in placeholders) text = text.replace("<$name>", value)
        text.trimEnd('\n').split('\n').forEach { sender.sendMessage(mm.deserialize(it)) }
    }

    companion object {
        const val FILE_NAME = "setup-texts.yml"

        fun load(classLoader: ClassLoader): SetupTexts {
            val yaml = classLoader.getResourceAsStream(FILE_NAME)?.use {
                YamlConfiguration.loadConfiguration(InputStreamReader(it, Charsets.UTF_8))
            } ?: YamlConfiguration()
            return SetupTexts(yaml)
        }
    }
}

package com.esmpfun.betterancientcities.setup

import org.bukkit.entity.Player

/**
 * The clickable-chat tour, used where Paper's Dialog API is missing. Each button is a
 * `/ancient setup <action> <step>` command, so a step renders from its number alone.
 */
class SetupTourChat(
    private val messages: SetupTexts,
    private val controller: SetupController,
) : SetupTour {

    override fun render(player: Player, index: Int) {
        val step = controller.stepAt(index) ?: run { complete(player); return }
        val sb = StringBuilder()
        sb.append("<dark_aqua><st>                    </st> <gold>Setup <gray>(${index + 1}/${controller.stepCount})</gold> <dark_aqua><st>                    </st>\n")
        sb.append("<yellow><bold>").append(title(step)).append("</bold>\n")
        desc(step).forEach { sb.append("<gray>").append(it).append("\n") }
        sb.append("\n").append(currentLine(step)).append("\n")
        sb.append(buttons(step, index))
        player.sendRichMessage(sb.toString())
    }

    override fun complete(player: Player) {
        controller.markComplete()
        player.sendRichMessage(lines("complete").joinToString("\n"))
    }

    fun intro(player: Player) {
        lines("intro").forEach { player.sendRichMessage(it) }
    }

    private fun lines(key: String): List<String> =
        messages.template(key)?.trimEnd('\n')?.split('\n') ?: emptyList()

    private fun title(step: SetupStep): String = messages.template(step.titleKey) ?: step.configPath

    private fun desc(step: SetupStep): List<String> = lines(step.descKey)

    private fun currentLine(step: SetupStep): String = when (step) {
        is SetupStep.Toggle -> {
            val on = controller.isEnabled(step.configPath, step.default)
            "<gray>Currently: " + if (on) "<green>On" else "<red>Off"
        }
        is SetupStep.Choice -> {
            val value = controller.currentValue(step.configPath)
            "<gray>Currently: <white>" + (step.formatCurrent?.invoke(value) ?: value?.toString() ?: "default")
        }
    }

    private fun buttons(step: SetupStep, index: Int): String {
        val b = StringBuilder()
        when (step) {
            is SetupStep.Toggle -> {
                b.append(link("/ancient setup enable $index", "<green>[Turn on]", "Turn this on"))
                b.append(" ").append(link("/ancient setup disable $index", "<red>[Turn off]", "Turn this off"))
            }
            is SetupStep.Choice -> {
                step.options.forEach { opt ->
                    val label = messages.template(opt.labelKey) ?: opt.optionId
                    b.append(link("/ancient setup set $index ${opt.optionId}", "<aqua>[$label]", "Use this")).append(" ")
                }
            }
        }
        b.append("\n")
        if (index > 0) b.append(link("/ancient setup prev $index", "<gray>[Back]", "Back one question")).append("  ")
        b.append(link("/ancient setup skip $index", "<gray>[Skip]", "Leave it as it is and go on"))
        b.append("\n")
        b.append(link("/ancient setup pause $index", "<yellow>[Pause]", "Carry on later with /ancient setup continue"))
        b.append("  ").append(link("/ancient setup stop", "<red>[Stop]", "End the tour"))
        return b.toString()
    }

    private fun link(command: String, label: String, hover: String): String =
        "<click:run_command:'$command'><hover:show_text:'<gray>$hover'>$label</hover></click>"
}

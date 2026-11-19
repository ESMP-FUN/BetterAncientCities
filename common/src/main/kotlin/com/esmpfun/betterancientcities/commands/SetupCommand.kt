package com.esmpfun.betterancientcities.commands

import com.esmpfun.betterancientcities.BetterAncientCities
import com.esmpfun.betterancientcities.setup.SetupController
import com.esmpfun.betterancientcities.setup.SetupReminderService
import com.esmpfun.betterancientcities.setup.SetupStep
import com.esmpfun.betterancientcities.setup.SetupTexts
import com.esmpfun.betterancientcities.setup.SetupTour
import com.esmpfun.betterancientcities.setup.SetupTourChat
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

/**
 * `/ancient setup`, the opt-in settings tour: `setup` starts it, `setup continue` resumes
 * a paused one. The chat buttons call back with enable|disable|skip|prev|pause <step>,
 * set <step> <option> and stop.
 */
class SetupCommand(
    private val plugin: BetterAncientCities,
    private val controller: SetupController,
    private val messages: SetupTexts,
) {
    private val chatTour = SetupTourChat(messages, controller)

    // The Dialog screens are compiled against a newer API and created by name, so the JVM
    // never links them on a server without the Dialog API (before 1.21.6).
    val dialogTour: SetupTour? =
        if (runCatching { Class.forName("io.papermc.paper.dialog.Dialog") }.isSuccess) {
            runCatching {
                Class.forName(DIALOG_TOUR)
                    .getConstructor(BetterAncientCities::class.java, SetupController::class.java, SetupTexts::class.java)
                    .newInstance(plugin, controller, messages) as SetupTour
            }.onFailure { plugin.logger.warning("The setup menu couldn't start ($it), so /ancient setup uses chat.") }
                .getOrNull()
        } else null

    fun execute(sender: CommandSender, args: List<String>) {
        if (!sender.hasPermission(SetupReminderService.PERMISSION)) return messages.send(sender, "no-permission")
        val player = sender as? Player ?: return messages.send(sender, "player-only")

        when (args.getOrNull(0)?.lowercase()) {
            null, "start" -> startTour(player)
            "continue", "resume" -> continueTour(player)
            "enable" -> applyToggle(player, args, enabled = true)
            "disable" -> applyToggle(player, args, enabled = false)
            "skip" -> indexArg(player, args)?.let { renderNext(player, it) }
            "set" -> applyChoice(player, args)
            "prev" -> indexArg(player, args)?.let { chatTour.render(player, (it - 1).coerceAtLeast(0)) }
            "pause" -> indexArg(player, args)?.let {
                controller.jumpTo(player.uniqueId, it)
                controller.pause(player.uniqueId)
                messages.send(player, "paused")
            }
            "stop" -> {
                controller.stop(player.uniqueId)
                messages.send(player, "stopped")
            }
            else -> messages.send(player, "usage")
        }
    }

    private fun startTour(player: Player) {
        controller.start(player.uniqueId)
        render(player, 0, intro = true)
    }

    private fun continueTour(player: Player) {
        if (!controller.hasPaused(player.uniqueId)) { startTour(player); return }
        render(player, controller.resume(player.uniqueId), intro = false)
    }

    private fun applyToggle(player: Player, args: List<String>, enabled: Boolean) {
        val index = indexArg(player, args) ?: return
        (controller.stepAt(index) as? SetupStep.Toggle)?.let { controller.applyToggle(it.configPath, enabled) }
        renderNext(player, index)
    }

    private fun applyChoice(player: Player, args: List<String>) {
        val index = indexArg(player, args) ?: return
        val optionId = args.getOrNull(2) ?: return messages.send(player, "missing-option")
        val choice = controller.stepAt(index) as? SetupStep.Choice
        val opt = choice?.options?.firstOrNull { it.optionId == optionId }
        if (choice != null && opt != null) controller.applyChoice(choice.configPath, opt.value)
        renderNext(player, index)
    }

    private fun indexArg(player: Player, args: List<String>): Int? {
        val i = args.getOrNull(1)?.toIntOrNull()
        if (i == null || i < 0 || i >= controller.stepCount) {
            messages.send(player, "invalid-step")
            return null
        }
        return i
    }

    /** The chat buttons carry on in chat. */
    private fun renderNext(player: Player, index: Int) {
        val next = index + 1
        if (next >= controller.stepCount) chatTour.complete(player) else chatTour.render(player, next)
    }

    private fun render(player: Player, index: Int, intro: Boolean) {
        val tour = dialogTour
        if (tour != null) {
            tour.render(player, index)
        } else {
            if (intro) chatTour.intro(player)
            chatTour.render(player, index)
        }
    }

    companion object {
        const val DIALOG_TOUR = "com.esmpfun.betterancientcities.setup.dialog.SetupTourDialog"
    }
}

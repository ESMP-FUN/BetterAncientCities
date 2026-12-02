package com.esmpfun.betterancientcities.setup.dialog

import com.esmpfun.betterancientcities.BetterAncientCities
import com.esmpfun.betterancientcities.setup.SetupController
import com.esmpfun.betterancientcities.setup.SetupStep
import com.esmpfun.betterancientcities.setup.SetupTexts
import com.esmpfun.betterancientcities.setup.SetupTour
import io.papermc.paper.dialog.Dialog
import io.papermc.paper.registry.data.dialog.ActionButton
import io.papermc.paper.registry.data.dialog.DialogBase
import io.papermc.paper.registry.data.dialog.action.DialogAction
import io.papermc.paper.registry.data.dialog.body.DialogBody
import io.papermc.paper.registry.data.dialog.type.DialogType
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.event.ClickCallback
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.entity.Player

/** The tour as Paper Dialog screens, one per step. `SetupCommand` creates it by name. */
class SetupTourDialog(
    private val plugin: BetterAncientCities,
    private val controller: SetupController,
    private val messages: SetupTexts,
) : SetupTour {

    private val mm = MiniMessage.miniMessage()

    private class Action(val label: Component, val handler: () -> Unit)

    override fun render(player: Player, index: Int) {
        val step = controller.stepAt(index) ?: run { complete(player); return }
        controller.jumpTo(player.uniqueId, index)

        val body = mutableListOf<Component>()
        body += text(step.titleKey).color(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD)
        body += lines(step.descKey)
        body += currentLine(step)

        show(
            player,
            Component.text("Better Ancient Cities Setup (${index + 1}/${controller.stepCount})", NamedTextColor.AQUA),
            body,
            actions(player, step, index),
        )
    }

    override fun complete(player: Player) {
        controller.markComplete()
        val base = base(Component.text("Setup complete", NamedTextColor.GREEN), lines("complete"))
        val done = button(player, Component.text("Done", NamedTextColor.GREEN)) {}
        player.showDialog(Dialog.create { it.empty().base(base).type(DialogType.notice(done)) })
    }

    private fun text(key: String): Component = mm.deserialize(messages.template(key) ?: key)

    private fun lines(key: String): List<Component> =
        (messages.template(key) ?: "").trimEnd('\n').split('\n').filter { it.isNotBlank() }.map { mm.deserialize("<gray>$it") }

    private fun currentLine(step: SetupStep): Component = when (step) {
        is SetupStep.Toggle -> {
            val on = controller.isEnabled(step.configPath, step.default)
            Component.text("Currently: ", NamedTextColor.GRAY)
                .append(if (on) Component.text("On", NamedTextColor.GREEN) else Component.text("Off", NamedTextColor.RED))
        }
        is SetupStep.Choice -> {
            val value = controller.currentValue(step.configPath)
            val label = step.formatCurrent?.invoke(value) ?: value?.toString() ?: "default"
            Component.text("Currently: ", NamedTextColor.GRAY).append(Component.text(label, NamedTextColor.WHITE))
        }
    }

    private fun actions(player: Player, step: SetupStep, index: Int): List<Action> {
        val list = mutableListOf<Action>()
        when (step) {
            is SetupStep.Toggle -> {
                list += Action(Component.text("Turn on", NamedTextColor.GREEN)) {
                    controller.applyToggle(step.configPath, true); next(player)
                }
                list += Action(Component.text("Turn off", NamedTextColor.RED)) {
                    controller.applyToggle(step.configPath, false); next(player)
                }
            }
            is SetupStep.Choice -> step.options.forEach { opt ->
                list += Action(text(opt.labelKey).color(NamedTextColor.AQUA)) {
                    controller.applyChoice(step.configPath, opt.value); next(player)
                }
            }
        }
        if (index > 0) list += Action(Component.text("Back", NamedTextColor.GRAY)) { render(player, controller.back(player.uniqueId)) }
        list += Action(Component.text("Skip", NamedTextColor.GRAY)) { next(player) }
        list += Action(Component.text("Pause", NamedTextColor.YELLOW)) {
            controller.pause(player.uniqueId)
            messages.send(player, "paused")
        }
        list += Action(Component.text("Stop", NamedTextColor.RED)) {
            controller.stop(player.uniqueId)
            messages.send(player, "stopped")
        }
        return list
    }

    private fun next(player: Player) {
        val next = controller.advance(player.uniqueId)
        if (next == null) complete(player) else render(player, next)
    }

    private fun show(player: Player, title: Component, body: List<Component>, actions: List<Action>) {
        val buttons = actions.map { a -> button(player, a.label, a.handler) }
        val base = base(title, body)
        player.showDialog(Dialog.create { it.empty().base(base).type(DialogType.multiAction(buttons).build()) })
    }

    private fun base(title: Component, body: List<Component>): DialogBase =
        DialogBase.builder(title)
            .canCloseWithEscape(true)
            .body(body.map { DialogBody.plainMessage(it, 300) })
            .build()

    // The click may arrive off the main thread; settings and screens change on the player's own
    // thread (the main thread on Paper, the player's region on Folia).
    private fun button(player: Player, label: Component, handler: () -> Unit): ActionButton =
        ActionButton.builder(label)
            .action(
                DialogAction.customClick(
                    { _, _ -> plugin.scheduler.runAtEntity(player, Runnable(handler)) },
                    ClickCallback.Options.builder().uses(1).build(),
                )
            )
            .build()
}

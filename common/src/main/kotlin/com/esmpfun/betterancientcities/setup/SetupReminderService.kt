package com.esmpfun.betterancientcities.setup

import com.esmpfun.betterancientcities.BetterAncientCities
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

/**
 * A gentle hint toward `/ancient setup` when an admin joins: at most weekly and
 * [MAX_REMINDERS] times, never again once the tour is opened, plus one follow-up a week after
 * a Stop. Switched off with `setup.reminder`.
 */
class SetupReminderService(
    private val plugin: BetterAncientCities,
    private val state: SetupState,
    private val texts: SetupTexts,
) : Listener {

    @EventHandler(priority = EventPriority.MONITOR)
    fun onPlayerJoin(event: PlayerJoinEvent) {
        if (!plugin.config.getBoolean("setup.reminder", true)) return
        if (state.completed) return
        val player = event.player
        if (!player.hasPermission(PERMISSION)) return
        val now = System.currentTimeMillis()

        if (state.touched) {
            if (state.followUpEpoch != 0L && !state.followUpShown && now >= state.followUpEpoch) {
                later(player) {
                    texts.send(player, "reminder-resume")
                    state.followUpShown = true
                }
            }
            return
        }

        if (state.reminderCount >= MAX_REMINDERS) return
        if (now - state.lastReminderEpoch < WEEK_MS) return
        later(player) {
            texts.send(player, "reminder")
            state.reminderCount = state.reminderCount + 1
            state.lastReminderEpoch = now
        }
    }

    /** Two seconds later, once the join messages have gone by. */
    private fun later(player: Player, action: () -> Unit) {
        plugin.scheduler.runAtEntityLater(player, Runnable { if (player.isOnline) action() }, 40L)
    }

    companion object {
        const val PERMISSION = "bac.setup"
        const val MAX_REMINDERS = 3
        const val WEEK_MS = 7L * 24 * 60 * 60 * 1000
    }
}

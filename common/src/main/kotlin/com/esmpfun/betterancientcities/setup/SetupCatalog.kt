package com.esmpfun.betterancientcities.setup

/**
 * The settings `/ancient setup` walks through, in order: the one that ships off first, then
 * approval and the loot clock, then the switches that ship on. Every one is read live, so a
 * change works straight away. To add a step, add it here and its `steps.<id>` text in
 * setup-texts.yml; `SetupCatalogPathsTest` checks both exist.
 */
object SetupCatalog {

    val steps: List<SetupStep> = listOf(
        SetupStep.Toggle("reset-on-refresh", "snapshot.auto-reset-on-refresh", default = false),
        SetupStep.Toggle("require-approval", "discovery.require-approval", default = true),
        SetupStep.Choice(
            "refresh-hours", "loot.refresh-hours",
            options = listOf(6, 12, 24, 48, 0).map { ChoiceOption("$it", "steps.refresh-hours.options.$it", it) },
            formatCurrent = ::hours,
        ),
        SetupStep.Toggle("loot", "loot.enabled", default = true),
        SetupStep.Toggle("discovery", "discovery.enabled", default = true),
        SetupStep.Toggle("protection", "protection.enabled", default = true),
        SetupStep.Toggle("block-place", "protection.block-place", default = true),
        SetupStep.Toggle("block-explosions", "protection.block-explosions", default = true),
        SetupStep.Toggle("notify-denied", "protection.notify-denied", default = true),
        SetupStep.Toggle("capture-on-approve", "snapshot.auto-capture-on-approve", default = true),
    )

    fun stepAt(index: Int): SetupStep? = steps.getOrNull(index)
    val count: Int get() = steps.size

    private const val DEFAULT_REFRESH_HOURS = 12

    private fun hours(value: Any?): String {
        val n = (value as? Number)?.toInt() ?: return "not set"
        val text = when (n) {
            0 -> "never"
            1 -> "every hour"
            else -> "every $n hours"
        }
        return if (n == DEFAULT_REFRESH_HOURS) "$text (default)" else text
    }
}

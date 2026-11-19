package com.esmpfun.betterancientcities.setup

/**
 * One setting in the `/ancient setup` tour. Both renderers read the same catalog; the text lives
 * in setup-texts.yml under `steps.<id>.title` and `.desc`.
 */
sealed class SetupStep {
    abstract val id: String
    abstract val configPath: String

    val titleKey: String get() = "steps.$id.title"
    val descKey: String get() = "steps.$id.desc"

    /** A true/false setting: Turn on, Turn off, or skip. */
    class Toggle(
        override val id: String,
        override val configPath: String,
        val default: Boolean,
    ) : SetupStep()

    /** A pick-one setting. Skip keeps the current value. */
    class Choice(
        override val id: String,
        override val configPath: String,
        val options: List<ChoiceOption>,
        /** Turns the stored value into the "Currently: ..." text. */
        val formatCurrent: ((Any?) -> String)? = null,
    ) : SetupStep()
}

/** One option of a [SetupStep.Choice]; [optionId] is what `/ancient setup set <step> <optionId>` names. */
data class ChoiceOption(
    val optionId: String,
    val labelKey: String,
    val value: Any,
)

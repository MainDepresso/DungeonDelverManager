package com.example.dungeondelvermanager.utils

import com.example.dungeondelvermanager.ui.views.rules.combat.rules.ActionTags

data class CharacterData(
    val name: String,
    val desc: String,
    val level: Int,
)

sealed class CombatInteraction(
    open val id: String,
    open val name: String,
    open val desc: String,
    open val actionPoints: Int,
    open val requirements: String,
    open val tags: List<ActionTags>,
)
{
    data class Action(
        override val id: String = "Action Points",
        override val name: String,
        override val desc: String,
        override val actionPoints: Int,
        override val requirements: String,
        override val tags: List<ActionTags>,
    ) : CombatInteraction(id, name, desc, actionPoints, requirements, tags)

    data class Reaction(
        override val id: String = "Reaction Points",
        override val name: String,
        override val desc: String,
        override val actionPoints: Int,
        override val requirements: String,
        override val tags: List<ActionTags>,
    ) : CombatInteraction(id, name, desc, actionPoints, requirements, tags)
}

data class Spell(val name: String, val uses: List<SpellUse>)
data class SpellUse(val tier: Int, val options: List<SpellUseOption>, val upcast: SpellUpcast?)
data class SpellUseOption(val ap: Int, val mp: Int, val desc: String)
data class SpellUpcast(val desc: String)
package com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.ActionTags
import com.example.dungeondelvermanager.utils.ActionText
import com.example.dungeondelvermanager.utils.CombatInteraction
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class RepositionActionList : Identifier {

    override val id: String
        get() = renderString(R.string.reposition_name)

    @Composable
    override fun Ui() {
        ActionText(reaction)
    }

    val reaction = CombatInteraction.Reaction(
        name = id,
        desc = renderString(R.string.reposition_desc),
        actionPoints = 1,
        requirements = renderString(R.string.none),
        tags = listOf(
            ActionTags.MOVEMENT
        )
    )
}
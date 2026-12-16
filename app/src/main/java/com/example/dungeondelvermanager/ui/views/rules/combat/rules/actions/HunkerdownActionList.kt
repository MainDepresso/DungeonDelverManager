package com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.ActionTags
import com.example.dungeondelvermanager.utils.ActionText
import com.example.dungeondelvermanager.utils.CombatInteraction
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class HunkerdownActionList : Identifier {

    override val id: String
        get() = renderString(R.string.hunkerdown_name)

    @Composable
    override fun Ui() {
        ActionText(action)
    }

    val action = CombatInteraction.Action(
        name = id,
        desc = renderString(R.string.hunkerdown_desc),
        actionPoints = 1,
        requirements = renderString(R.string.hunkerdown_req),
        tags = listOf(
            ActionTags.MOVEMENT
        )
    )
}
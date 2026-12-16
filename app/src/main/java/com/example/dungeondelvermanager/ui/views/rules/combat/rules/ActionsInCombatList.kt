package com.example.dungeondelvermanager.ui.views.rules.combat.rules

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.AttackActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.DodgeReactionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.HelpActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.HunkerdownActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.MoveActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.OverwatchActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.RepositionActionList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.actions.SwapReactionList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class ActionsInCombatList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.actions_in_combat)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            buttonList.forEach { button ->
                GenericButtonBox { ActionButton(stringResource(button)) }
            }
        }
    }

    override val buttonList: List<Int>
        get() = listOf(
            R.string.attack_name,
            R.string.move_name,
            R.string.help_name,
            R.string.overwatch_name,
            R.string.hunkerdown_name,
            R.string.dodge_name,
            R.string.reposition_name,
            R.string.swap_name,
        )

}

val aicUIs = arrayOf<Identifier>(
    AttackActionList(),
    MoveActionList(),
    HelpActionList(),
    HunkerdownActionList(),
    OverwatchActionList(),
    SwapReactionList(),
    DodgeReactionList(),
    RepositionActionList(),
)

enum class ActionTags(
    val label: String
)
{
    NONE(renderString(R.string.none)),
    ATTACK(renderString(R.string.tag_attack)),
    MOVEMENT(renderString(R.string.tag_movement)),
}
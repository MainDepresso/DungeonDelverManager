package com.example.dungeondelvermanager.ui.views.rules.combat

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.ActionsInCombatList
import com.example.dungeondelvermanager.ui.views.rules.combat.rules.aicUIs
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class CombatList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.combat)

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

    override val buttonList = listOf<Int>(
        R.string.actions_in_combat,
    )
}

val combatUIs = arrayOf<Identifier>(
    ActionsInCombatList(),
) + aicUIs
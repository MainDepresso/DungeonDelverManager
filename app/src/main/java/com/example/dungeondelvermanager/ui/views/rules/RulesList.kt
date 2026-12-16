package com.example.dungeondelvermanager.ui.views.rules

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.rules.combat.CombatList
import com.example.dungeondelvermanager.ui.views.rules.combat.combatUIs
import com.example.dungeondelvermanager.ui.views.rules.conditions.ConditionsList
import com.example.dungeondelvermanager.ui.views.rules.conditions.conditionsUIs
import com.example.dungeondelvermanager.ui.views.rules.exploration.ExplorationList
import com.example.dungeondelvermanager.ui.views.rules.exploration.explorationUIs
import com.example.dungeondelvermanager.ui.views.rules.offtime.OfftimeList
import com.example.dungeondelvermanager.ui.views.rules.offtime.offtimeUIs
import com.example.dungeondelvermanager.ui.views.rules.travel.TravelList
import com.example.dungeondelvermanager.ui.views.rules.travel.travelUIs
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class RulesList : Identifier, ButtonScreen
{
    override val id: String
        get() = renderString(R.string.rules)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            buttonList.forEach { button ->
                Box(
                    Modifier.fillMaxWidth().weight(1f)
                ) {
                    ActionButton(stringResource(button))
                }
            }
        }
    }

    override val buttonList = listOf<Int>(
        R.string.combat,
        R.string.conditions,
        R.string.exploration,
        R.string.offtime,
        R.string.travel,
    )
}

val rulesUIs = arrayOf<Identifier>(
    CombatList(),
    ConditionsList(),
    ExplorationList(),
    OfftimeList(),
    TravelList(),
) + combatUIs + conditionsUIs + explorationUIs + offtimeUIs + travelUIs
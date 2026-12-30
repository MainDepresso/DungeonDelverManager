package com.example.dungeondelvermanager.ui.views.character.spells

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.spells.elemental.StoneSpell
import com.example.dungeondelvermanager.ui.views.character.spells.support.HealSpellList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class SpellsList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.spells)

    @Composable
    override fun Ui() {
        Column(Modifier.fillMaxWidth())
        {
            buttonList.forEach { button ->
                GenericButtonBox { ActionButton(stringResource(button)) }
            }
        }
    }

    override val buttonList: List<Int>
        get() = listOf(
            R.string.heal_spell_name,
            R.string.stone_spell_name,
        )
}

val spellsUIs = arrayOf<Identifier>(
    HealSpellList(),
    StoneSpell(),
)
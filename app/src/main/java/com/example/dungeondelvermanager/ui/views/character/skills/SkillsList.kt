package com.example.dungeondelvermanager.ui.views.character.skills

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class SkillsList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.skills)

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
            R.string.acrobatics,
            R.string.athletics,
            R.string.concentration,
            R.string.deception,
            R.string.diplomacy,
            R.string.empathy,
            R.string.intimidation,
            R.string.investigation,
            R.string.lore,
            R.string.manipulate,
            R.string.medicine,
            R.string.performance,
            R.string.reflexes,
            R.string.resilience,
            R.string.stealth,
        )
}

val skillUIs = arrayOf<Identifier>(

)
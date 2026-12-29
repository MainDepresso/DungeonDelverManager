package com.example.dungeondelvermanager.ui.views.character

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.ancestries.AncestriesList
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestriesUIs
import com.example.dungeondelvermanager.ui.views.character.backgrounds.BackgroundsList
import com.example.dungeondelvermanager.ui.views.character.backgrounds.backgroundsUIs
import com.example.dungeondelvermanager.ui.views.character.classes.ClassesList
import com.example.dungeondelvermanager.ui.views.character.classes.classesUIs
import com.example.dungeondelvermanager.ui.views.character.skills.SkillsList
import com.example.dungeondelvermanager.ui.views.character.skills.skillUIs
import com.example.dungeondelvermanager.ui.views.character.spells.SpellsList
import com.example.dungeondelvermanager.ui.views.character.spells.spellsUIs
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class CharacterList : Identifier, ButtonScreen
{
    override val id: String
        get() = renderString(R.string.character)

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
        R.string.classes,
        R.string.ancestries,
        R.string.backgrounds,
        R.string.spells,
        R.string.skills,
    )
}

val characterUIs = arrayOf<Identifier>(
    ClassesList(),
    AncestriesList(),
    BackgroundsList(),
    SkillsList(),
    SpellsList(),
) + classesUIs + ancestriesUIs + backgroundsUIs + skillUIs + spellsUIs
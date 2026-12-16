package com.example.dungeondelvermanager.ui.views.character.classes.mainclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.barbarian.BarbarianSubclassList
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.barbarian.subclasses.WrestlerList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.CharacterTrait
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString

class BarbarianList : Identifier, TraitScreen
{
    override val id: String
        get() = renderString(R.string.barbarian)

    @Composable
    override fun Ui() {
        Column(Modifier.fillMaxWidth())
        {
            Header(id.uppercase())
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
            GenericButtonBox { (ActionButton("${stringResource(R.string.subclasses)}-$id")) }
        }
    }

    override val traitList = listOf(
        CharacterData(renderString(R.string.recovering_stamina),renderString(R.string.barbarian_stamina),0),
        CharacterData(renderString(R.string.barbarian_rage_name),renderString(R.string.barbarian_rage_desc),1),
        CharacterData(renderString(R.string.barbarian_hardskin_name),renderString(R.string.barbarian_hardskin_desc),1),
        CharacterData(renderString(R.string.barbarian_resentless_name),renderString(R.string.barbarian_resentless_desc),2),
    )
}

val barbarianUIs = arrayOf(
    BarbarianSubclassList(),

    WrestlerList(),
)
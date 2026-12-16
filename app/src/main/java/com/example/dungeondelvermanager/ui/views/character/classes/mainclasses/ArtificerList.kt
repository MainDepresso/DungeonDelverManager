package com.example.dungeondelvermanager.ui.views.character.classes.mainclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.artificer.ArtificerSubclassList
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.artificer.subclasses.MechanicList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.CharacterTrait
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString

class ArtificerList : Identifier, TraitScreen
{
    override val id: String
        get() = renderString(R.string.artificer)

    @Composable
    override fun Ui() {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Header(id.uppercase())
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
            GenericButtonBox { ActionButton("${stringResource(R.string.subclasses)}-$id") }
        }
    }

    override val traitList = listOf(
        CharacterData(renderString(R.string.recovering_stamina) , renderString(R.string.artificer_stamina) , 0),
        CharacterData(renderString(R.string.artificer_combatsmith_name) , renderString(R.string.artificer_combatsmith_desc) , 1),
        CharacterData(renderString(R.string.artificer_craftsman_name) , renderString(R.string.artificer_craftsman_desc) , 1),
        CharacterData(renderString(R.string.artificer_tinkerer_name) , renderString(R.string.artificer_tinkerer_desc) , 2),
    )
}

val artificerUIs = arrayOf(
    ArtificerSubclassList(),

    MechanicList(),
)
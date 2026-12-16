package com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.ancestries.species.construct.ConstructSpeciesList
import com.example.dungeondelvermanager.ui.views.character.ancestries.species.construct.species.AutomatonList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.CharacterTrait
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString

class ConstructList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.construct)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Header(id.uppercase())
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
            GenericButtonBox { ActionButton("${stringResource(R.string.species)}-$id") }
        }
    }

    override val traitList: List<CharacterData>
        get() = listOf(
            CharacterData(renderString(R.string.construct), renderString(R.string.construct_desc), 1),
            CharacterData(renderString(R.string.construct_ironfist_name), renderString(R.string.construct_ironfist_desc), 1),
        )
}

val constructUIs = arrayOf(
    ConstructSpeciesList(),

    AutomatonList(),
)
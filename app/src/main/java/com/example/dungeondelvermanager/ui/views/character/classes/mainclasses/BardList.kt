package com.example.dungeondelvermanager.ui.views.character.classes.mainclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bard.BardSubclassList
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bard.subclasses.ChefList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString

class BardList : Identifier, TraitScreen
{
    override val id: String
        get() = renderString(R.string.bard)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Header(id.uppercase())

            GenericButtonBox { ActionButton("${stringResource(R.string.subclasses)}-$id") }
        }
    }

    override val traitList = mutableStateListOf<CharacterData>(
        CharacterData(renderString(R.string.bard_bardicdie_name), renderString(R.string.bard_bardicdie_desc), 1),
        CharacterData(renderString(R.string.bard_inspire_name), renderString(R.string.bard_inspire_desc), 1),
        CharacterData(renderString(R.string.bard_musician_healingtone_name), renderString(R.string.bard_musician_healingtone_desc), 1),
    )
}

val bardUIs = arrayOf(
    BardSubclassList(),

    ChefList(),
)
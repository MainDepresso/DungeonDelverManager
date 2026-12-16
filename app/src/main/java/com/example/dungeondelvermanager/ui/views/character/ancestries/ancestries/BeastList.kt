package com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.ancestries.species.beast.BeastSpeciesList
import com.example.dungeondelvermanager.ui.views.character.ancestries.species.beast.species.BirdList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class BeastList : Identifier {

    override val id: String
        get() = renderString(R.string.beast)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Header(id.uppercase())

            GenericButtonBox { ActionButton("${stringResource(R.string.species)}-$id") }
        }
    }
}

val beastUIs = arrayOf(
    BeastSpeciesList(),

    BirdList(),
)
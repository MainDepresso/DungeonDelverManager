package com.example.dungeondelvermanager.ui.views.character.ancestries.species.construct

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class ConstructSpeciesList : Identifier, ButtonScreen {

    override val id: String
        get() = "${renderString(R.string.species)}-${renderString(R.string.construct)}"

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxSize()
        ) {
            buttonList.forEach { button ->
                GenericButtonBox { ActionButton(stringResource(button)) }
            }
        }
    }

    override val buttonList = listOf<Int>(
        R.string.automaton,
    )
}
package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bastion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class BastionSubclassList : Identifier, ButtonScreen {

    override val id: String
        get() = "${renderString(R.string.subclasses)}-${renderString(R.string.bastion)}"

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            buttonList.forEach { button ->
                GenericButtonBox { ActionButton(stringResource(button)) }
            }
        }
    }

    override val buttonList = listOf<Int>(
        R.string.flagellant,
    )
}
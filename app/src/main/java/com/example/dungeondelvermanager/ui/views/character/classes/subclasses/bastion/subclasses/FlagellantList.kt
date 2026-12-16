package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bastion.subclasses

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class FlagellantList : Identifier {

    override val id: String
        get() = renderString(R.string.flagellant)

    @Composable
    override fun Ui() {

    }
}
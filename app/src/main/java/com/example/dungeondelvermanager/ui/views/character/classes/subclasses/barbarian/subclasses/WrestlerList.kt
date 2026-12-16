package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.barbarian.subclasses

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class WrestlerList : Identifier {

    override val id: String
        get() = renderString(R.string.wrestler)

    @Composable
    override fun Ui() {
        Header(id)


    }

}
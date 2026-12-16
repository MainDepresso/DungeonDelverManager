package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.artificer.subclasses

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class MechanicList : Identifier {

    override val id: String
        get() = renderString(R.string.mechanic)

    @Composable
    override fun Ui() {
        Header(id)
    }
}
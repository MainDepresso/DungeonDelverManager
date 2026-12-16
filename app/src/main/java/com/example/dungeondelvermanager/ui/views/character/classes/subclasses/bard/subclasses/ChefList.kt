package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bard.subclasses

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class ChefList : Identifier {

    override val id: String
        get() = renderString(R.string.chef)

    @Composable
    override fun Ui() {

    }
}
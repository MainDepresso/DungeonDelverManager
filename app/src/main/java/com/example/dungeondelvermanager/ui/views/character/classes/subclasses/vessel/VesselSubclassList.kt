package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.vessel

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class VesselSubclassList : Identifier, ButtonScreen {

    override val id: String
        get() = "${renderString(R.string.subclasses)}-${renderString(R.string.vessel)}"

    @Composable
    override fun Ui() {

    }

    override val buttonList: List<Int>
        get() = listOf()
}
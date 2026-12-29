package com.example.dungeondelvermanager.ui.views.character.classes.mainclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString

class VesselList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.vessel)

    @Composable
    override fun Ui() {
        Column(Modifier.fillMaxWidth())
        {
            Header(id)
        }
    }

    override val traitList: List<CharacterData>
        get() = listOf()
}

val vesselUIs = arrayOf<Identifier>(

)
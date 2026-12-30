package com.example.dungeondelvermanager.ui.views.character.classes.mainclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.classes.subclasses.vessel.VesselSubclassList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.CharacterTrait
import com.example.dungeondelvermanager.utils.GenericButtonBox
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
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
            GenericButtonBox { ActionButton("${stringResource(R.string.subclasses)}-$id") }
        }
    }

    override val traitList: List<CharacterData>
        get() = listOf(
            CharacterData(renderString(R.string.vessel_manaflow_name), renderString(R.string.vessel_manaflow_desc), 1),
            CharacterData(renderString(R.string.vessel_invocations_name), renderString(R.string.vessel_invocations_desc), 2),
        )
}

val vesselUIs = arrayOf<Identifier>(
    VesselSubclassList(),
)
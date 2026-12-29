package com.example.dungeondelvermanager.ui.views.character.classes.subclasses.bastion.subclasses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.CharacterData
import com.example.dungeondelvermanager.utils.CharacterTrait
import com.example.dungeondelvermanager.utils.Header
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.interfaces.TraitScreen
import com.example.dungeondelvermanager.utils.renderString
import kotlin.collections.forEach

class FlagellantList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.flagellant)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Header(id)
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
        }

    }

    override val traitList: List<CharacterData>
        get() = listOf(
            CharacterData(renderString(R.string.flagellant_armorless_name), renderString(R.string.flagellant_armorless_desc), 3),
            CharacterData(renderString(R.string.flagellant_theonlycure_name), renderString(R.string.flagellant_theonlycure_desc), 3),
        )
}
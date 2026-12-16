package com.example.dungeondelvermanager.ui.views.character.backgrounds.combat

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

class BannerlordList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.bannerlord)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Header(id.uppercase())
            traitList.forEach { trait ->
                CharacterTrait(trait)
            }
        }
    }

    override
    val traitList = listOf(
        CharacterData(renderString(R.string.bannerlord_banner_name), renderString(R.string.bannerlord_banner_desc), 1),
    )
}
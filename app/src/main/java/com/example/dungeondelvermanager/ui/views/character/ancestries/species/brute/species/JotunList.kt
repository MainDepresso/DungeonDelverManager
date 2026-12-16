package com.example.dungeondelvermanager.ui.views.character.ancestries.species.brute.species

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

class JotunList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.jotun)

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

    override val traitList = listOf(
        CharacterData(renderString(R.string.jotun_giant_name), renderString(R.string.jotun_giant_desc), 1),
        CharacterData(renderString(R.string.coldresistance_name), renderString(R.string.coldresistance_desc), 1),
    )
}
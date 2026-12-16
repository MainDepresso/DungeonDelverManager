package com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries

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

class SlugcatList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.slugcat)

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

    override val traitList: List<CharacterData>
        get() = listOf(
            CharacterData(renderString(R.string.artificer), renderString(R.string.slugcat_artificer1), 1),
            CharacterData(renderString(R.string.slugcat_slither_name), renderString(R.string.slugcat_slither_desc), 1),
            CharacterData(renderString(R.string.slugcat_cowardice_name), renderString(R.string.slugcat_cowardice_desc), 1),
        )
}

val slugcatUIs = arrayOf<Identifier>(

)
package com.example.dungeondelvermanager.ui.views.character.backgrounds.offtime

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

class MerchantList : Identifier, TraitScreen {

    override val id: String
        get() = renderString(R.string.merchant)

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
            CharacterData(renderString(R.string.merchant_salesman_name), renderString(R.string.merchant_salesman_desc), 1),
        )
}
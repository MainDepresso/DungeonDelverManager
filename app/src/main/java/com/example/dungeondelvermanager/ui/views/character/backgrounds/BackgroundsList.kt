package com.example.dungeondelvermanager.ui.views.character.backgrounds

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.backgrounds.combat.BannerlordList
import com.example.dungeondelvermanager.ui.views.character.backgrounds.combat.GuardList
import com.example.dungeondelvermanager.ui.views.character.backgrounds.offtime.MerchantList
import com.example.dungeondelvermanager.ui.views.character.backgrounds.travel.NomadList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class BackgroundsList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.backgrounds)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            buttonList.forEach { button ->
                GenericButtonBox { ActionButton(stringResource(button)) }
            }
        }
    }

    override val buttonList = listOf<Int>(
        R.string.bannerlord,
        R.string.guard,
        R.string.merchant,
        R.string.nomad,
    )
}

val backgroundsUIs = arrayOf<Identifier>(
    BannerlordList(),
    GuardList(),
    MerchantList(),
    NomadList(),
)
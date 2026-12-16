package com.example.dungeondelvermanager.ui.views.items

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.items.weapons.WeaponsList
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class ItemsList : Identifier, ButtonScreen
{
    override val id: String
        get() = renderString(R.string.items)

    @Composable
    override fun Ui() {
        Column(
            Modifier.fillMaxWidth()
        ) {
            buttonList.forEach { button ->
                Box(
                    Modifier.fillMaxWidth().weight(1f)
                ) {
                    ActionButton(stringResource(button))
                }
            }
        }
    }

    override val buttonList: List<Int>
        get() = listOf(
            R.string.weapons,
        )
}

val itemsUIs = arrayOf<Identifier>(
    WeaponsList(),
)
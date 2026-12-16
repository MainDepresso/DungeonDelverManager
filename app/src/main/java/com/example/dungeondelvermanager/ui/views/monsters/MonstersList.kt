package com.example.dungeondelvermanager.ui.views.monsters

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class MonstersList : Identifier
{
    override val id: String
        get() = renderString(R.string.monsters)

    @Composable
    override fun Ui() {

    }
}

val monstersUIs = arrayOf<Identifier>(

)
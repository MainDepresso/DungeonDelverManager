package com.example.dungeondelvermanager.ui.views.character.ancestries

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.BeastList
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.BruteList
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.ConstructList
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.SlugcatList
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.beastUIs
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.bruteUIs
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.constructUIs
import com.example.dungeondelvermanager.ui.views.character.ancestries.ancestries.slugcatUIs
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class AncestriesList : Identifier, ButtonScreen {

    override val id: String
        get() = renderString(R.string.ancestries)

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
        R.string.beast,
        R.string.brute,
        R.string.construct,
        R.string.slugcat,
    )
}

val ancestriesUIs = arrayOf(
    BeastList(),
    BruteList(),
    ConstructList(),
    SlugcatList(),
) + beastUIs + bruteUIs + constructUIs + slugcatUIs
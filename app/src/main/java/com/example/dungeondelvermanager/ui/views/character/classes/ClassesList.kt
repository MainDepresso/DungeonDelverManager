package com.example.dungeondelvermanager.ui.views.character.classes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.ArtificerList
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.BarbarianList
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.BardList
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.BastionList
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.VesselList
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.artificerUIs
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.barbarianUIs
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.bardUIs
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.bastionUIs
import com.example.dungeondelvermanager.ui.views.character.classes.mainclasses.vesselUIs
import com.example.dungeondelvermanager.utils.ActionButton
import com.example.dungeondelvermanager.utils.interfaces.ButtonScreen
import com.example.dungeondelvermanager.utils.GenericButtonBox
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class ClassesList : Identifier, ButtonScreen
{
    override val id: String
        get() = renderString(R.string.classes)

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
        R.string.artificer,
        R.string.barbarian,
        R.string.bard,
        R.string.bastion,
        R.string.vessel
    )
}



val classesUIs = arrayOf<Identifier>(
    ArtificerList(),
    BarbarianList(),
    BardList(),
    BastionList(),
    VesselList(),
) + artificerUIs + barbarianUIs + bardUIs + bastionUIs + vesselUIs
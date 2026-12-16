package com.example.dungeondelvermanager.ui.views

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.dungeondelvermanager.ui.views.character.CharacterList
import com.example.dungeondelvermanager.ui.views.character.characterUIs
import com.example.dungeondelvermanager.ui.views.items.ItemsList
import com.example.dungeondelvermanager.ui.views.items.itemsUIs
import com.example.dungeondelvermanager.ui.views.monsters.MonstersList
import com.example.dungeondelvermanager.ui.views.monsters.monstersUIs
import com.example.dungeondelvermanager.ui.views.rules.RulesList
import com.example.dungeondelvermanager.ui.views.rules.rulesUIs


val listID = mutableStateListOf<String>()

var currentID by mutableStateOf("")

fun changeView(newID: String)
{
    if (newID != currentID)
    {
        currentID = newID
        listID.add(newID)
    }
}

fun goBack()
{
    listID.removeAt(listID.lastIndex)
    currentID = listID.last()
}

@Composable
fun UILoader()
{
    val uiMap = remember(allUIs) {
        allUIs.associateBy { it.id }
    }

    uiMap[currentID]?.let { activeUi ->
        key(activeUi.id) {
            activeUi.Ui()
        }
    }

    /*
    allUIs.forEach { ui ->
        if (ui.id==currentID) ui.Ui()
    }
    */
}

val allUIs = arrayOf(

    //Main menu items
    CharacterList(),
    ItemsList(),
    MonstersList(),
    RulesList(),

) + characterUIs + itemsUIs + monstersUIs + rulesUIs
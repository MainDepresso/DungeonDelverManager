package com.example.dungeondelvermanager.utils

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dungeondelvermanager.MyApp
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.ui.views.changeView

fun renderString(id: Int) : String
{
    return MyApp.appContext.getString(id)
}

@Composable
fun Header(title: String)
{
    Text(title.substringBefore("-") , fontSize = 36.sp)
    Spacer(Modifier.padding(16.dp))
}

@Composable
fun CharacterTrait(data: CharacterData)
{
    Column() {
        Text("${data.name} -- LV${data.level}" , modifier = Modifier.padding(horizontal = 12.dp) , fontSize = 24.sp)
        Spacer(Modifier.padding(8.dp))
        Text(data.desc , modifier = Modifier.padding(horizontal = 12.dp))
        Spacer(Modifier.padding(16.dp))
    }
}

@Composable
fun ActionButton(id: String)
{
    Button(
        {
            changeView(id)
        },
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp),
        shape = RectangleShape
    ) {
        Text(id.substringBefore("-") , fontSize = 24.sp)
    }
}

@Composable
fun GenericButtonBox(void: @Composable () -> Unit)
{
    Box(
        Modifier.fillMaxWidth().height(60.dp)
    ) {
        void.invoke()
    }
}

@Composable
fun ActionText(combatInteraction: CombatInteraction)
{
    Column() {
        Text(combatInteraction.name , modifier = Modifier.padding(horizontal = 12.dp) , fontSize = 24.sp)
        Spacer(Modifier.padding(12.dp))
        Text("${renderString(R.string.tags)}: ${combatInteraction.tags.joinToString(", ") {it.label}}." , modifier = Modifier.padding(horizontal = 12.dp))
        Spacer(Modifier.padding(12.dp))
        Text("${combatInteraction.id}: ${combatInteraction.actionPoints}" , modifier = Modifier.padding(horizontal = 12.dp))
        Spacer(Modifier.padding(12.dp))
        Text(combatInteraction.desc , modifier = Modifier.padding(horizontal = 12.dp))
        Spacer(Modifier.padding(12.dp))
        Text("${renderString(R.string.requirements)}:", modifier = Modifier.padding(horizontal = 12.dp))
        Text(combatInteraction.requirements, modifier = Modifier.padding(horizontal = 12.dp))
        Spacer(Modifier.padding(16.dp))
    }
}

@Composable
fun SpellCard(spell: Spell)
{
    Card(elevation = CardDefaults.cardElevation(), modifier = Modifier.fillMaxWidth())
    {
        Column(modifier = Modifier.padding(16.dp))
        {
            Text(text = spell.name, style = MaterialTheme.typography.titleLarge, color = Color.White)
            spell.uses.forEach { use ->
                Spacer(Modifier.padding(12.dp))
                Text(text = "T${use.tier}:", color = Color.White)
                use.options.forEach { option ->
                    Spacer(Modifier.padding(4.dp))
                    Text(text = "${option.ap}AP, ${option.mp}MP:", color = Color.White)
                    Text(option.desc)
                }
                use.upcast?.let { upcast ->
                    Spacer(Modifier.padding(4.dp))
                    Text(text = renderString(R.string.upcast_text), color = Color.White)
                    Text(upcast)
                }
            }
        }
    }
}
package com.example.dungeondelvermanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.sp
import com.example.dungeondelvermanager.ui.theme.DungeonDelverManagerTheme
import com.example.dungeondelvermanager.ui.views.UILoader
import com.example.dungeondelvermanager.ui.views.changeView
import com.example.dungeondelvermanager.ui.views.currentID
import com.example.dungeondelvermanager.ui.views.goBack
import com.example.dungeondelvermanager.ui.views.listID
import com.example.dungeondelvermanager.utils.renderString

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DungeonDelverManagerTheme {
                DungeonDelverManagerApp()
            }
        }
        if (!MyApp.appStarted) {
            changeView(AppDestinations.CHARACTER.label)
            MyApp.appStarted = true
        }

    }
}

@PreviewScreenSizes
@Composable
fun DungeonDelverManagerApp() {

    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CHARACTER) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        if (it.label==renderString(R.string.profile))
                        {
                            Icon(
                                painterResource(R.drawable.ic_account_box),
                                contentDescription = renderString(R.string.profile),
                                tint = Color.White
                            )
                        }
                        else Text(it.label.first().toString() , color = Color.White , fontSize = 36.sp)

                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it ; changeView(it.label) }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(
                modifier = if (destinations.contains(currentID)) noScrollModifier(innerPadding)
                else yesScrollModifier(innerPadding)
            ) {
                UILoader()
                BackHandler(listID.size>1) { goBack() }
            }
        }
    }
}


enum class AppDestinations(
    val label: String,
) {
    CHARACTER(renderString(R.string.character)),
    ITEMS(renderString(R.string.items)),
    MONSTERS(renderString(R.string.monsters)),
    RULES(renderString(R.string.rules)),
    PROFILE(renderString(R.string.profile)),
}

val destinations:List<String> = AppDestinations.entries.map { it.label }

@Composable
fun yesScrollModifier(innerPadding: PaddingValues) : Modifier
{
    return Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState())
}

@Composable
fun noScrollModifier(innerPadding: PaddingValues) : Modifier
{
    return Modifier.fillMaxSize().padding(innerPadding)
}
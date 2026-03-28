package com.geet.android.allezbop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.geet.android.allezbop.ui.theme.AllezBopTheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AllezBopTheme {
                var recs by rememberSaveable { mutableStateOf(listOf<Rec>()) }

                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    AllezBopScreen(
                        recs = recs,
                        onAddRec = { recs = listOf(it) + recs }
                    )
                }
            }
        }
    }
}
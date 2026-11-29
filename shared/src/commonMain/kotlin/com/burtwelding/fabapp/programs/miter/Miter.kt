package com.burtwelding.fabapp.programs.miter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Miter () {
    Box (modifier = Modifier.fillMaxSize()) {
        Column {
            Box (modifier = Modifier.weight(1f)){
                MiterCanvas()
            }
            Box (modifier = Modifier.weight(1.5f))
        }
    }
}
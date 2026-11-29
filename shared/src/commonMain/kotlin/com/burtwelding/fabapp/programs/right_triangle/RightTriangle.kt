package com.burtwelding.fabapp.programs.right_triangle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.burtwelding.fabapp.numpad.Numpad

@Composable
fun RightTriangle () {
    Box (modifier = Modifier.fillMaxSize()) {
        Column {
            Box (modifier = Modifier.weight(1f)) {
                RightTriangleCanvas()
            }
            Box (modifier = Modifier
                .weight(1.5f)
                .background(Color(0.12f, 0.12f, 0.12f))
            ) {
                RightTriangleInfoPanel()
            }
        }
        Numpad(RightTriangleData.numpadData)
    }
}
package com.burtwelding.fabapp.ui.tiling

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun Tile (
    color: Color,
    subTile: @Composable () -> Unit
) {
    Box (
        modifier = Modifier
            .padding(10.dp)
    ) {
        Box (
            modifier = Modifier
                .background(color)
                .padding(10.dp)
        ) {
            subTile()
        }
    }
}
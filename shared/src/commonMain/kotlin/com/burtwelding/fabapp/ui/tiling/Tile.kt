package com.burtwelding.fabapp.ui.tiling

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color


@Composable
fun Tile (
    color: Color,
    subTile: @Composable () -> Unit
) {
    Box(modifier = Modifier.background(color)) {
        subTile()
    }
}
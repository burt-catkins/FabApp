package com.burtwelding.fabapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.burtwelding.fabapp.programs.miter.Miter
import com.burtwelding.fabapp.programs.right_triangle.RightTriangle

@Composable
@Preview
fun App() {
    BoxWithConstraints (
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        val screenHeightPx = constraints.maxHeight
        if (screenHeightPx > 0f) {
            // This is to force the same density on all devices. Makes development a HELL of a lot easier.
            // This helps avoid having to spend +300% time developing UI to accommodate scaling settings on devices, particularly fonts
            // Basically, just make all fonts as big as you can, making sure it looks the same for all devices, so I'm not finnicking for hours seeing if it looks good on all densities. Sorry man, that is a complete waste of time. Get a bigger phone if you can't read stuff.
            // I just imagine a meme where an old man is complaining he can't read anything on their tiny phone, and right next to him are large phones that he could have just gotten instead but "but it doesn't fit in my pocket!". It's insane to me that someone would prefer something fits in their pocket and having terrible UX over being able to read to accommodate their bad vision. If (and when) I have bad vision I would 100% get the biggest phone and just figure out how to carry it around; that always beats doing the boomer open-mouth face trying to read shit on a tiny phone, scrolling every 5 words to read a paragraph. Otherwise, sounds like a YOU problem.
            val globalDensity = screenHeightPx / 1280f
            CompositionLocalProvider(
                value = LocalDensity provides Density(
                    density = globalDensity,
                    fontScale = 1f
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        ProgramPane(
                            modifier = Modifier
                                .background(Color.DarkGray)
                                .fillMaxHeight()
                                .weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(6f)
                                .background(Color(0.1f, 0.1f, 0.1f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clipToBounds()
                            ) {
                                when (AppData.currentProgram) {
                                    Programs.RIGHT_TRIANGLE -> RightTriangle()
                                    Programs.MITER -> Miter()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
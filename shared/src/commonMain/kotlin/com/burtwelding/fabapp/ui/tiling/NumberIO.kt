package com.burtwelding.fabapp.ui.tiling

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.burtwelding.fabapp.number.Number
import com.burtwelding.fabapp.numpad.NumpadData
import com.burtwelding.fabapp.ui.NumberText
import org.kimplify.deci.Deci

@Composable
fun NumberIO (
    color: Color,
    name: String,
    displayNumber: Number?,
    displayMaxDenominator: Deci?,
    displayMaxPrecision: Int,
    canInput: Boolean,
    numpadData: NumpadData,
    numpadValidateFunction: (Number?) -> String,
    numpadOutputFunction: (Number?) -> Unit
) {
    Tile(
        color = color,
        subTile = {
            Box(
                modifier = Modifier
                    .clickable (enabled = canInput) {
                        numpadData.enable(
                            validateFunction = numpadValidateFunction,
                            outputFunction = numpadOutputFunction
                        )
                    }
            ) {
                Column (
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    BoxWithConstraints (
                        modifier = Modifier
                            .fillMaxHeight(0.25f)
                            .fillMaxWidth()
                            .padding(2.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            textAlign = TextAlign.Center,
                            text = name,
                            maxLines = 1,
                            autoSize = TextAutoSize.StepBased(),
                            color = Color.White
                        )
                    }
                    Canvas (
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        drawLine(
                            color = Color.White,
                            strokeWidth = 2.dp.toPx(),
                            start = Offset(
                                x = size.width * 1 / 10,
                                y = 0f
                            ),
                            end = Offset(
                                x = size.width * 9 / 10,
                                y = 0f
                            )
                        )
                    }
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight(0.8f)
                                .fillMaxWidth(0.9f)
                        ) {
                            NumberText(
                                number = displayNumber,
                                fontColor = Color.White,
                                maxDenominator = displayMaxDenominator,
                                decimalPrecision = displayMaxPrecision
                            )
                        }
                    }
                }
            }
        }
    )
}
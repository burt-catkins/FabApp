package com.burtwelding.fabapp.programs.miter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.burtwelding.fabapp.App
import com.burtwelding.fabapp.AppData
import com.burtwelding.fabapp.darken
import com.burtwelding.fabapp.gray
import com.burtwelding.fabapp.number.Number
import com.burtwelding.fabapp.ui.NumberText
import com.burtwelding.fabapp.ui.tiling.ActionButton
import com.burtwelding.fabapp.ui.tiling.NumberIO
import com.burtwelding.fabapp.ui.tiling.Tile
import org.kimplify.deci.Deci

@Composable
fun MiterInfoPanel () {
    val buttonDarken = 0.5f
    val infoDarken = 0.6f
    val gray = 0.5f
    Row (modifier = Modifier.fillMaxSize()) {
        // Denominator
//        Box (modifier = Modifier.weight(0.5f)) {
//            ActionButton(
//                color = Color.DarkGray,
//                action = { AppData.nextMaxDenominator() },
//                centeredComposable = {
//                    NumberText(
//                        decimal = null,
//                        numerator = "1",
//                        denominator = AppData.getMaxDenominator().toString(),
//                        fontColor = Color.White,
//                        roundResult = null,
//                    )
//                }
//            )
//        }
        Column (modifier = Modifier.weight(2f)) {
            // Joint Angle
            Box (modifier = Modifier.weight(1f)) {
                NumberIO(
                    color = Color.Magenta.darken(buttonDarken).gray(gray),
                    name = "Joint Angle",
                    displayNumber = MiterData.totalJointAngle,
                    displayMaxDenominator = null,
                    displayMaxPrecision = 3,
                    canInput = true,
                    numpadData = MiterData.numpadData,
                    numpadValidateFunction = { numpadInput: Number? ->
                        numpadInput?.let {
                            if (it <= Deci.ZERO || it >= Deci(180))
                                "Joint angle must be greater than 0 and less than 180"
                            else ""
                        }?: ""
                    },
                    numpadOutputFunction = { numpadInput ->
                        if (numpadInput != null) {
                            MiterData.totalJointAngle = numpadInput
                            MiterData.recalculate()
                        }
                    }
                )
            }
            // Miter Angles
            Row (modifier = Modifier.weight(1f)) {
                // Left miter angle
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.LEFT.color.darken(infoDarken).gray(gray),
                        name = "Left Miter Angle",
                        displayNumber = MiterData.leftMiterAngle,
                        displayMaxDenominator = null,
                        displayMaxPrecision = 1,
                        canInput = false,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? -> ""},
                        numpadOutputFunction = { numpadInput -> }
                    )
                }
                // Right miter angle
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.RIGHT.color.darken(infoDarken).gray(gray),
                        name = "Right Miter Angle",
                        displayNumber = MiterData.rightMiterAngle,
                        displayMaxDenominator = null,
                        displayMaxPrecision = 1,
                        canInput = false,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? -> ""},
                        numpadOutputFunction = { numpadInput -> }
                    )
                }
            }
            // Sizes
            Row (modifier = Modifier.weight(1f)) {
                // Left size
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.LEFT.color.darken(buttonDarken).gray(gray),
                        name = "Left Size",
                        displayNumber = MiterData.leftPieceSize,
                        displayMaxDenominator = AppData.getMaxDenominator(),
                        displayMaxPrecision = 3,
                        canInput = true,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? ->
                            numpadInput?.let {
                                if (it <= Deci.ZERO)
                                    "Left size must be greater than 0"
                                else ""
                            }?: ""
                        },
                        numpadOutputFunction = { numpadInput ->
                            if (numpadInput != null)
                                MiterData.leftPieceSize = numpadInput
                            else {
                                MiterData.rightPieceSize = null
                                MiterData.leftPieceSize = null
                                MiterData.rightMiterRise = null
                                MiterData.leftMiterRise = null
                            }
                            MiterData.recalculate()
                        }
                    )
                }
                // Right size
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.RIGHT.color.darken(buttonDarken).gray(gray),
                        name = "Right Size",
                        displayNumber = MiterData.rightPieceSize,
                        displayMaxDenominator = AppData.getMaxDenominator(),
                        displayMaxPrecision = 3,
                        canInput = true,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? ->
                            numpadInput?.let {
                                if (it <= Deci.ZERO)
                                    "Right size must be greater than 0"
                                else ""
                            }?: ""
                        },
                        numpadOutputFunction = { numpadInput ->
                            if (numpadInput != null)
                                MiterData.rightPieceSize = numpadInput
                            else {
                                MiterData.rightPieceSize = null
                                MiterData.leftPieceSize = null
                                MiterData.rightMiterRise = null
                                MiterData.leftMiterRise = null
                            }
                            MiterData.recalculate()
                        }
                    )
                }
            }
            // Setbacks
            Row (modifier = Modifier.weight(1f)) {
                // Left setback
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.LEFT.color.darken(infoDarken).gray(gray),
                        name = "Left Setback",
                        displayNumber = MiterData.leftMiterRise,
                        displayMaxDenominator = AppData.getMaxDenominator(),
                        displayMaxPrecision = 1,
                        canInput = false,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? -> ""},
                        numpadOutputFunction = { numpadInput -> }
                    )
                }
                // Right setback
                Box (modifier = Modifier.weight(1f)) {
                    NumberIO(
                        color = MiterPieceSide.RIGHT.color.darken(infoDarken).gray(gray),
                        name = "Right Setback",
                        displayNumber = MiterData.rightMiterRise,
                        displayMaxDenominator = AppData.getMaxDenominator(),
                        displayMaxPrecision = 1,
                        canInput = false,
                        numpadData = MiterData.numpadData,
                        numpadValidateFunction = { numpadInput: Number? -> ""},
                        numpadOutputFunction = { numpadInput -> }
                    )
                }
            }
        }
    }
}
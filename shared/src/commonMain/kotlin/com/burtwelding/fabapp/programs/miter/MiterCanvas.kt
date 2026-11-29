package com.burtwelding.fabapp.programs.miter

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.burtwelding.fabapp.darken
import com.burtwelding.fabapp.gray
import com.burtwelding.fabapp.ui.draw.EZCanvas
import com.burtwelding.fabapp.ui.draw.PercentageFit
import com.burtwelding.fabapp.ui.draw.Rotate
import com.burtwelding.fabapp.ui.draw.SolidPolygon
import com.burtwelding.fabapp.ui.draw.Translate
import com.burtwelding.fabapp.ui.draw.Vector
import org.kimplify.deci.Deci

@Composable
fun MiterCanvas () {
    val leftSize = MiterData.calculation.leftPieceSize
    val rightSize = MiterData.calculation.rightPieceSize
    val totalJointAngle = MiterData.calculation.totalJointAngle
    val leftMiterRise = MiterData.calculation.calculation.leftMiterRise
    val rightMiterRise = MiterData.calculation.calculation.rightMiterRise
    val leftMiterSide = MiterData.calculation.calculation.leftMiterSide
    val rightMiterSide = MiterData.calculation.calculation.rightMiterSide
    val boxLength = Deci(3) * if (leftSize > rightSize) leftSize else rightSize
    val leftBox = listOf(
        Vector(-leftSize, Deci.ZERO),
        Vector(Deci.ZERO, -boxLength),
        Vector(leftSize, Deci.ZERO)
    )
    val leftBoxTranslation =
        if (leftMiterSide == MiterCalculator.MiterAngleSide.OUTSIDE)
            Vector(Deci.ZERO, -leftMiterRise)
        else Vector(Deci.ZERO, Deci.ZERO)
    val leftMiterTriangle =
        if (leftMiterSide == MiterCalculator.MiterAngleSide.INSIDE)
            listOf(
                Vector(-leftSize, Deci.ZERO),
                Vector(Deci.ZERO, leftMiterRise)
            )
        else
            listOf(
                Vector(Deci.ZERO, -leftMiterRise),
                Vector(-leftSize, Deci.ZERO)
            )
    val rightBox = listOf(
        Vector(rightSize, Deci.ZERO),
        Vector(Deci.ZERO, -boxLength),
        Vector(-rightSize, Deci.ZERO)
    )
    val rightBoxTranslation =
        if (rightMiterSide == MiterCalculator.MiterAngleSide.OUTSIDE) {
            Vector(Deci.ZERO, -rightMiterRise).rotate(totalJointAngle)
        } else Vector(Deci.ZERO, Deci.ZERO)
    val rightMiterTriangle =
        if (rightMiterSide == MiterCalculator.MiterAngleSide.INSIDE)
            listOf(
                Vector(rightSize, Deci.ZERO),
                Vector(Deci.ZERO, rightMiterRise)
            )
        else
            listOf(
                Vector(Deci.ZERO, -rightMiterRise),
                Vector(rightSize, Deci.ZERO)
            )
    val pieceDarken = 0.3f
    val miterDarken = 0.45f
    val gray = 0.3f
    EZCanvas(
        draw = listOf(
            SolidPolygon(
                polygonPath = leftBox,
                transformations = listOf(Translate(leftBoxTranslation)),
                color = MiterPieceSide.LEFT.color.darken(pieceDarken).gray(gray)
            ),
            SolidPolygon(
                polygonPath = leftMiterTriangle,
                color = MiterPieceSide.LEFT.color.darken(miterDarken).gray(gray)
            ),
            SolidPolygon(
                polygonPath = rightBox,
                transformations = listOf(
                    Rotate(totalJointAngle),
                    Translate(rightBoxTranslation)
                ),
                color = MiterPieceSide.RIGHT.color.darken(pieceDarken).gray(gray)
            ),
            SolidPolygon(
                polygonPath = rightMiterTriangle,
                transformations = listOf(Rotate(totalJointAngle)),
                color = MiterPieceSide.RIGHT.color.darken(miterDarken).gray(gray)
            )
        ),
        fitType = PercentageFit(
            keyVector = if (leftSize > rightSize) Vector(Deci.ZERO, leftSize) else Vector(Deci.ZERO, rightSize),
            percentage = 30
        )
    )
}
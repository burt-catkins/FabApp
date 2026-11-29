package com.burtwelding.fabapp.programs.right_triangle

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.burtwelding.fabapp.darken
import com.burtwelding.fabapp.gray
import com.burtwelding.fabapp.ui.draw.AutoFit
import com.burtwelding.fabapp.ui.draw.ColorArc
import com.burtwelding.fabapp.ui.draw.ColorVector
import com.burtwelding.fabapp.ui.draw.EZCanvas
import com.burtwelding.fabapp.ui.draw.OutlinedPolygon
import com.burtwelding.fabapp.ui.draw.Vector
import deci.operators.minus
import deci.operators.plus
import deci.operators.times
import org.kimplify.deci.Deci
import org.kimplify.deci.extension.toFloat

@Composable
fun RightTriangleCanvas () {
    val rise = RightTriangleData.calculation[RightTriangleOperandType.RISE]
    val run = RightTriangleData.calculation[RightTriangleOperandType.RUN]
    val bottomAngle = RightTriangleData.calculation[RightTriangleOperandType.BOTTOM_ANGLE]
    val topAngle = RightTriangleData.calculation[RightTriangleOperandType.TOP_ANGLE]
    if (rise != null && run != null && bottomAngle != null && topAngle != null) {
        val colorDarken = 0.3f
        val colorGray = 0.3f
        val angleHardness = (if (topAngle < bottomAngle) topAngle else bottomAngle).div(Deci(45))
        val minimumLineThiccness = 4
        val maximumLineThiccness = 12
        val lineThiccness = (minimumLineThiccness + (maximumLineThiccness - minimumLineThiccness) * angleHardness).toFloat().dp
        val biggestRelativeRadius = 0.5f
        val smallestRelativeRadius = 0.25f
        val radiusCoefficient = (smallestRelativeRadius + (biggestRelativeRadius - smallestRelativeRadius).times(1f - angleHardness))
        val bottomRadius = radiusCoefficient.times(run)
        val topRadius = radiusCoefficient.times(rise)
        EZCanvas(
            draw = listOf(
                // Bottom angle
                ColorArc(
                    radius = bottomRadius,
                    center = Vector(run, Deci.ZERO),
                    startDegrees = Deci(180).minus(bottomAngle),
                    sweepDegrees = bottomAngle,
                    color = RightTriangleOperandType.BOTTOM_ANGLE.color.darken(colorDarken).gray(colorGray),
                    thiccness = lineThiccness
                ),
                // Top angle
                ColorArc(
                    radius = topRadius,
                    center = Vector(Deci.ZERO, rise),
                    startDegrees = Deci(270),
                    sweepDegrees = topAngle,
                    color = RightTriangleOperandType.TOP_ANGLE.color.darken(colorDarken).gray(colorGray),
                    thiccness = lineThiccness
                ),
                OutlinedPolygon(
                    colorPolygonPath = listOf(
                        // Run
                        ColorVector(
                            x = run,
                            y = Deci.ZERO,
                            color = RightTriangleOperandType.RUN.color.darken(colorDarken).gray(colorGray)
                        ),
                        // Diagonal
                        ColorVector(
                            x = -run,
                            y = rise,
                            color = RightTriangleOperandType.DIAGONAL.color.darken(colorDarken).gray(colorGray)

                        ),
                        // Rise
                        ColorVector(
                            x = Deci.ZERO,
                            y = -rise,
                            color = RightTriangleOperandType.RISE.color.darken(colorDarken).gray(colorGray)
                        )
                    ),
                    thiccness = lineThiccness
                )
            ),
            fitType = AutoFit.ALL
        )
    }
}
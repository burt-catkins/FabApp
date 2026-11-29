package com.burtwelding.fabapp.ui.draw

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.burtwelding.fabapp.Calculator.convertDegreesToRadians
import deci.operators.div
import deci.trig.cos
import deci.trig.sin
import org.kimplify.deci.Deci
import org.kimplify.deci.extension.toFloat
import org.kimplify.deci.math.mod

sealed interface EZCanvasType {
    fun getBounds (): Bounds?
}
sealed interface Transformation
abstract class EZCanvasArc (radius: Deci, center: Vector, startDegrees: Deci, sweepDegrees: Deci): Arc(radius = radius, center = center, startDegrees = startDegrees, sweepDegrees = sweepDegrees), EZCanvasType {
    private fun getLeftmostDegree () =
        if (withinArcRange(Deci(180)))
            Deci(180)
        else run {
            val angle1 = this.startDegrees
            val angle1x =
                if (angle1 < Deci(180))
                    angle1
                else
                    Deci(180) - (angle1.mod(Deci(180)))
            val angle2 = this.startDegrees + this.sweepDegrees
            val angle2x =
                if (angle2 < Deci(180))
                    angle2
                else
                    Deci(180) - (angle2.mod(Deci(180)))
            if (angle1x > angle2x) angle1 else angle2
        }
    private fun getRightmostDegree () =
        if (withinArcRange(Deci(0)))
            Deci(0)
        else run {
            val angle1 = this.startDegrees
            val angle1x =
                if (angle1 < Deci(180))
                    angle1
                else
                    Deci(180) - (angle1.mod(Deci(180)))
            val angle2 = this.startDegrees + this.sweepDegrees
            val angle2x =
                if (angle2 < Deci(180))
                    angle2
                else
                    Deci(180) - (angle2.mod(Deci(180)))
            if (angle1x < angle2x) angle1 else angle2
        }
    private fun getTopMostDegree () =
        if (withinArcRange(Deci(90)))
            Deci(90)
        else run {
            val angle1 = this.startDegrees + Deci(90)
            val angle1y =
                if (angle1 < Deci(180))
                    angle1
                else
                    Deci(180) - (angle1.mod(Deci(180)))
            val angle2 = this.startDegrees + this.sweepDegrees + Deci(90)
            val angle2y =
                if (angle2 < Deci(180))
                    angle2
                else
                    Deci(180) - (angle2.mod(Deci(180)))
            (if (angle1y > angle2y) angle1 else angle2) - Deci(90)
        }
    private fun getBottomMostDegree () =
        if (withinArcRange(Deci(270)))
            Deci(270)
        else run {
            val angle1 = this.startDegrees + Deci(90)
            val angle1y =
                if (angle1 < Deci(180))
                    angle1
                else
                    Deci(180) - (angle1.mod(Deci(180)))
            val angle2 = this.startDegrees + this.sweepDegrees + Deci(90)
            val angle2y =
                if (angle2 < Deci(180))
                    angle2
                else
                    Deci(180) - (angle2.mod(Deci(180)))
            (if (angle1y < angle2y) angle1 else angle2) - Deci(90)
        }
    override fun getBounds () = Bounds(
        topMostCoordinate = sin(convertDegreesToRadians(getTopMostDegree())).times(this.radius),
        bottomMostCoordinate = sin(convertDegreesToRadians(getBottomMostDegree())).times(this.radius),
        leftMostCoordinate = cos(convertDegreesToRadians(getLeftmostDegree())).times(this.radius),
        rightMostCoordinate = cos(convertDegreesToRadians(getRightmostDegree())).times(this.radius)
    )
}
data class Rotate (val degrees: Deci): Transformation
data class Translate (val to: Vector): Transformation
data class Bounds (
    val topMostCoordinate: Deci,
    val bottomMostCoordinate: Deci,
    val leftMostCoordinate: Deci,
    val rightMostCoordinate: Deci
)
abstract class Polygon : EZCanvasType {
    var polygonPath: List<Vector>
    var origin = Vector(Deci.ZERO,Deci.ZERO)
    constructor (polygonPath: List<Vector>, transformations: List<Transformation>? = null) {
        this.polygonPath = polygonPath
        transformations?.forEach { transformation ->
            when (transformation) {
                is Rotate -> this.polygonPath.forEach { vector -> vector.rotate(transformation.degrees) }
                is Translate -> this.origin.translate(transformation.to)
            }
        }
    }
    override fun getBounds(): Bounds? {
        if (this.polygonPath.isEmpty())
            return null
        else {
            var topMostCoordinate: Deci? = null
            var bottomMostCoordinate: Deci? = null
            var leftMostCoordinate: Deci? = null
            var rightMostCoordinate: Deci? = null
            val boundsTracker = Vector(Deci.ZERO, Deci.ZERO)
            this.polygonPath.forEach { vector ->
                boundsTracker.translate(vector)
                topMostCoordinate = topMostCoordinate?.let { if (it < boundsTracker.y) boundsTracker.y else it }?: boundsTracker.y
                bottomMostCoordinate = bottomMostCoordinate?.let { if (it > boundsTracker.y) boundsTracker.y else it }?: boundsTracker.y
                leftMostCoordinate = leftMostCoordinate?.let { if (it > boundsTracker.x) boundsTracker.x else it }?: boundsTracker.x
                rightMostCoordinate = rightMostCoordinate?.let { if (it < boundsTracker.x) boundsTracker.x else it}?: boundsTracker.x
            }
            return Bounds(
                topMostCoordinate = topMostCoordinate!!,
                bottomMostCoordinate = bottomMostCoordinate!!,
                leftMostCoordinate = leftMostCoordinate!!,
                rightMostCoordinate = rightMostCoordinate!!
            )
        }
    }
}
class SolidPolygon (polygonPath: List<Vector>,
                    transformations: List<Transformation>? = null,
                    val color: Color): Polygon(polygonPath, transformations)
class ColorVector (x: Deci, y: Deci, val color: Color): Vector(x,y)

class OutlinedPolygon (val colorPolygonPath: List<ColorVector>,
                       transformations: List<Transformation>? = null,
                       val thiccness: Dp): Polygon(colorPolygonPath, transformations)
class ColorArc (radius: Deci, center: Vector, startDegrees: Deci, sweepDegrees: Deci, val color: Color, val thiccness: Dp): EZCanvasArc(radius = radius, center = center, startDegrees =  startDegrees, sweepDegrees = sweepDegrees)
sealed interface FitType
enum class AutoFit: FitType {
    ALL
}
/**
 * This is a case where you don't necessarily want to fit everything into the Canvas, like the case of a Miter. Select the key vector that this will be based on and choose a percentage of the smaller part of the canvas size (length/width) that the magnitude of the key vector will be equal to.
 */
data class PercentageFit (
    /**
     * Since you're already drawing stuff with vectors before you feed them into the EZCanvas, just save the key vector and give it here. EZ.
     */
    val keyVector: Vector,
    val percentage: Int
): FitType
/**
 * All types assume a shared origin. A list of vectors assumes a PATH where the first vector starts at the origin and the rest go tip-to-tail. This was chosen as it is just largely easier to draw things this way. There may be a future change that gives you an option to, instead, base all vectors from the origin. Do be aware that using Scale Transformations is pointless if you are fitting to the canvas.
 */
@Composable
fun EZCanvas (draw: List<EZCanvasType>,
              fitType: FitType,
              outlineColor: Color = Color.Black,
              outlineSize: Dp = 10.dp,
              backgroundColor: Color = Color(0.1f, 0.1f, 0.1f)) {
    if (draw.isNotEmpty()) {
        fun getDrawingBounds (): Bounds {
            var topMostCoordinate: Deci? = null
            var bottomMostCoordinate: Deci? = null
            var leftMostCoordinate: Deci? = null
            var rightMostCoordinate: Deci? = null
            draw.forEach { type ->
                type.getBounds()?.let { untranslatedBounds ->
                    val translation = when (type) {
                        is EZCanvasArc -> type.center
                        is Polygon -> type.origin
                    }
                    val polygonBounds = Bounds(
                        bottomMostCoordinate = untranslatedBounds.bottomMostCoordinate + translation.y,
                        topMostCoordinate = untranslatedBounds.topMostCoordinate + translation.y,
                        leftMostCoordinate = untranslatedBounds.leftMostCoordinate + translation.x,
                        rightMostCoordinate = untranslatedBounds.rightMostCoordinate + translation.x
                    )
                    topMostCoordinate =
                        topMostCoordinate?.let { if (polygonBounds.topMostCoordinate > it) polygonBounds.topMostCoordinate else it }
                            ?: polygonBounds.topMostCoordinate
                    bottomMostCoordinate =
                        bottomMostCoordinate?.let { if (polygonBounds.bottomMostCoordinate < it) polygonBounds.bottomMostCoordinate else it }
                            ?: polygonBounds.bottomMostCoordinate
                    leftMostCoordinate =
                        leftMostCoordinate?.let { if (polygonBounds.leftMostCoordinate < it) polygonBounds.leftMostCoordinate else it }
                            ?: polygonBounds.leftMostCoordinate
                    rightMostCoordinate =
                        rightMostCoordinate?.let { if (polygonBounds.rightMostCoordinate > it) polygonBounds.rightMostCoordinate else it }
                            ?: polygonBounds.rightMostCoordinate
                }
            }
            return Bounds(
                leftMostCoordinate = leftMostCoordinate!!,
                rightMostCoordinate = rightMostCoordinate!!,
                topMostCoordinate = topMostCoordinate!!,
                bottomMostCoordinate = bottomMostCoordinate!!
            )
        }
        Canvas (
            modifier = Modifier
                .fillMaxSize()
                .border(
                    border = BorderStroke(
                        width = outlineSize,
                        color = outlineColor
                    )
                )
                .background(
                    color = backgroundColor
                )
                .clipToBounds()
                .padding(if (fitType == AutoFit.ALL) 50.dp else 0.dp)
        ) {
            val scalar: Deci
            val canvasSlope = Deci(size.height.toDouble()) / Deci(size.width.toDouble())
            val totalDrawingBounds = getDrawingBounds()
            // Get scalar
            when (fitType) {
                AutoFit.ALL -> {
                    val totalDrawingBoundsHeight = totalDrawingBounds.topMostCoordinate - totalDrawingBounds.bottomMostCoordinate
                    val totalDrawingBoundsWidth = totalDrawingBounds.rightMostCoordinate - totalDrawingBounds.leftMostCoordinate
                    val totalDrawingBoundsSlope = totalDrawingBoundsHeight / totalDrawingBoundsWidth
                    scalar =
                        // Wide drawing x skinny canvas
                        if (canvasSlope > totalDrawingBoundsSlope)
                            Deci(size.width.toDouble()) / totalDrawingBoundsWidth
                        // Skinny drawing x wide canvas
                        else
                            Deci(size.height.toDouble()) / totalDrawingBoundsHeight
                }
                is PercentageFit -> {
                    scalar =
                        if (canvasSlope > Deci.ONE)
                            size.width / fitType.keyVector.magnitude() * (Deci(fitType.percentage) / 100)
                        else
                            size.height / fitType.keyVector.magnitude() * (Deci(fitType.percentage) / 100)
                }
            }
            // Scale
            draw.forEach { type ->
                when (type) {
                    is Polygon -> {
                        type.polygonPath.forEach { vector -> vector.scale(scalar) }
                        type.origin.scale(scalar)
                    }
                    is Arc -> {
                        type.center.scale(scalar)
                        type.radius *= scalar
                    }
                }
            }
            // Translate center of drawings to center of canvas
            val drawingCenter: Vector
            when (fitType) {
                AutoFit.ALL -> {
                    drawingCenter = Vector(
                        totalDrawingBounds.rightMostCoordinate.minus(totalDrawingBounds.leftMostCoordinate).div(Deci(2)).plus(totalDrawingBounds.leftMostCoordinate),
                        totalDrawingBounds.topMostCoordinate.minus(totalDrawingBounds.bottomMostCoordinate).div(Deci(2)).plus(totalDrawingBounds.bottomMostCoordinate)
                    )
                    drawingCenter.scale(scalar)
                }
                is PercentageFit -> {
                    drawingCenter = Vector(Deci.ZERO, Deci.ZERO)
                }
            }
            val centerTranslation = Vector(
                Deci(center.x.toDouble()).minus(drawingCenter.x),
                Deci(center.y.toDouble()).minus(drawingCenter.y)
            )
            draw.forEach { type ->
                when (type) {
                    is Polygon -> {
                        type.origin.translate(centerTranslation)
                    }
                    is Arc -> type.center.translate(centerTranslation)
                }
            }
            // Flip the y's of all drawing vectors
            draw.forEach { type ->
                when (type) {
                    is Polygon -> {
                        type.polygonPath.forEach { vector -> vector.y = -vector.y}
                    }
                    else -> {}
                }
            }
            // Flip the origins about the center y of the canvas
            draw.forEach { type ->
                when (type) {
                    is Polygon -> type.origin.translate(
                        Vector(
                            Deci.ZERO,
                            Deci(center.y.toDouble()).minus(type.origin.y).times(Deci(2))
                        )
                    )
                    is Arc -> type.center.translate(
                        Vector(
                            Deci.ZERO,
                            Deci(center.y.toDouble()).minus(type.center.y).times(Deci(2))
                        )
                    )
                }
            }
            // Draw
            draw.forEach { type ->
                when (type) {
                    is ColorArc -> drawArc(
                        color = type.color,
                        startAngle = -type.startDegrees.toFloat(),
                        sweepAngle = -type.sweepDegrees.toFloat(),
                        useCenter = false,
                        topLeft = Offset(
                            type.center.x.toFloat() - type.radius.toFloat(),
                            type.center.y.toFloat() - type.radius.toFloat()
                        ),
                        size = Size(
                            type.radius.toFloat() * 2,
                            type.radius.toFloat() * 2
                        ),
                        style = Stroke(type.thiccness.toPx())
                    )
                    is OutlinedPolygon -> {
                        val currentCoordinate = Vector(type.origin.x, type.origin.y)
                        type.colorPolygonPath.forEach { vector ->
                            val start = Vector(currentCoordinate.x, currentCoordinate.y)
                            currentCoordinate.translate(vector)
                            drawLine(
                                color = vector.color,
                                start = Offset(start.x.toFloat(), start.y.toFloat()),
                                end = Offset(currentCoordinate.x.toFloat(), currentCoordinate.y.toFloat()),
                                strokeWidth = type.thiccness.toPx()
                            )
                        }
                    }
                    is SolidPolygon -> {
                        val path = Path()
                        val currentCoordinate = Vector(type.origin.x, type.origin.y)
                        path.moveTo(currentCoordinate.x.toFloat(), currentCoordinate.y.toFloat())
                        type.polygonPath.forEach { vector ->
                            currentCoordinate.translate(vector)
                            path.lineTo(currentCoordinate.x.toFloat(), currentCoordinate.y.toFloat())
                        }
                        path.close()
                        drawPath(
                            path = path,
                            color = type.color
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}
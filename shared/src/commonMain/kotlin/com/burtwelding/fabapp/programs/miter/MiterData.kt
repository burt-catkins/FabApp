package com.burtwelding.fabapp.programs.miter

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.burtwelding.fabapp.number.Number
import com.burtwelding.fabapp.numpad.NumpadData
import org.kimplify.deci.Deci

object MiterData {
    fun recalculate () {
        this.totalJointAngle?.let {
            this.calculation = MiterCalculator(
                it.toDeci(),
                this.leftPieceSize?.toDeci(),
                this.rightPieceSize?.toDeci()
            )
            this.leftMiterAngle = Number(this.calculation.calculation.leftMiterAngle)
            this.rightMiterAngle = Number(this.calculation.calculation.rightMiterAngle)
            if (this.leftPieceSize != null && this.rightPieceSize != null) {
                this.leftMiterRise = Number(this.calculation.calculation.leftMiterRise)
                this.rightMiterRise = Number(this.calculation.calculation.rightMiterRise)
            }
        }
    }
    val numpadData by mutableStateOf(NumpadData())
    var calculation by mutableStateOf(MiterCalculator(totalJointAngle = Deci(90)))
    var totalJointAngle by mutableStateOf<Number?>(null)
    var leftPieceSize by mutableStateOf<Number?>(null)
    var rightPieceSize by mutableStateOf<Number?>(null)
    var leftMiterAngle by mutableStateOf<Number?>(null)
    var rightMiterAngle by mutableStateOf<Number?>(null)
    var leftMiterRise by mutableStateOf<Number?>(null)
    var rightMiterRise by mutableStateOf<Number?>(null)
}
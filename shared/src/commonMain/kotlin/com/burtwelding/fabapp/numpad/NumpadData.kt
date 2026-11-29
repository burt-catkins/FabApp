package com.burtwelding.fabapp.numpad

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.burtwelding.fabapp.number.Number

typealias ErrorMessage = String

class NumpadData {

    fun enable (outputFunction: (Number?) -> Unit, validateFunction: (Number?) -> ErrorMessage) {
        this.enabled = true
        this.outputFunction = outputFunction
        this.validateFunction = validateFunction
    }
    var currentBufferSelected by mutableStateOf(NumpadBufferType.NUMBER)
    var error by mutableStateOf("")
    var numberNumpadBuffer by mutableStateOf(NumpadBuffer())
    var numeratorNumpadBuffer by mutableStateOf<NumpadBuffer?>(null)
    var denominatorNumpadBuffer by mutableStateOf<NumpadBuffer?>(null)
    var enabled by mutableStateOf(false)
    var outputFunction by mutableStateOf<(Number?) -> Unit>({})
    var validateFunction by mutableStateOf<(Number?) -> ErrorMessage>({""})
}
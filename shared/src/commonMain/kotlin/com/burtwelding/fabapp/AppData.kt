package com.burtwelding.fabapp

import androidx.collection.mutableIntSetOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.burtwelding.fabapp.number.ImperialFraction


object AppData {
    fun getMaxDenominator () = ImperialFraction.entries[this.maxDenominatorNew].denominator
    fun nextMaxDenominator () {
        this.maxDenominatorNew += 1
        if (this.maxDenominatorNew >= ImperialFraction.entries.size)
            this.maxDenominatorNew = 0
    }
    var currentProgram by mutableStateOf(Programs.RIGHT_TRIANGLE)
    var maxDenominator by mutableStateOf(ImperialFraction.THIRTY_SECONDS)
    var maxDenominatorNew by mutableIntStateOf(ImperialFraction.entries.size - 1)
}
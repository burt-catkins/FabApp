package com.burtwelding.fabapp.ui.draw

import com.burtwelding.fabapp.Calculator.convertDegreesToRadians
import com.burtwelding.fabapp.number.Number
import deci.trig.cos
import deci.trig.sin
import org.kimplify.deci.Deci
import org.kimplify.deci.math.sqrt

open class Vector (
    var x: Deci,
    var y: Deci
) {
    constructor (x: Number, y: Number): this (x.toDeci(), y.toDeci())
    constructor (x: Number, y: Deci): this (x.toDeci(), y)
    constructor (x: Deci, y: Number): this (x, y.toDeci())
    fun translate (to: Vector) {
        this.x += to.x
        this.y += to.y
    }
    fun rotate (degrees: Deci) {
        val radians = convertDegreesToRadians(degrees)
        val newX = this.x * cos(radians) - this.y * sin(radians)
        val newY = this.x * sin(radians) + this.y * cos(radians)
        this.x = newX
        this.y = newY
    }
    fun scale (scalar: Deci) {
        this.x *= scalar
        this.y *= scalar
    }
    fun magnitude () = (this.x * this.x + this.y * this.y).sqrt()
}
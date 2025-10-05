package com.example.calcularfiguras.Model

import com.example.calcularfiguras.Contract.CirculoContract
import kotlin.math.PI

class CirculoModel: CirculoContract.CirculoModel {
    override  fun CalcularArea(radio: Float): Float {
        val area: Float = PI.toFloat() * radio * radio
        return area
    }

    override fun CalcularPerimetro(radio: Float): Float {
        val perimetro: Float = 2 * PI.toFloat() * radio
        return perimetro
    }

    override fun ValidarCirculo(radio: Float): Boolean {
        return radio > 0
    }
}
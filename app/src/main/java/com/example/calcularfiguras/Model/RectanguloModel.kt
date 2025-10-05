package com.example.calcularfiguras.Model

import com.example.calcularfiguras.Contract.RectanguloContract

class RectanguloModel: RectanguloContract.RectanguloModel {
    override fun CalcularArea(base: Float, altura: Float): Float {
        return base * altura
    }
    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }
    override fun ValidarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0 && base != altura
    }
}
package com.example.calcularfiguras.Model

import com.example.calcularfiguras.Contract.TrapecioContract

class TrapecioModel: TrapecioContract.TrapecioModel {
    override fun CalcularArea(baseMayor: Float, baseMenor: Float, altura: Float): Float {
        return ((baseMayor + baseMenor) * altura) / 2
    }

    override fun CalcularPerimetro(lado1: Float, lado2: Float, baseMayor: Float, baseMenor: Float): Float {
        return lado1 + lado2 + baseMayor + baseMenor
    }

    override fun ValidarTrapecio(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean {
        return baseMayor > 0 && baseMenor > 0 && altura > 0 &&
                lado1 > 0 && lado2 > 0 &&
                baseMayor != baseMenor
    }
}
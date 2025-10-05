package com.example.calcularfiguras.Contract

interface TrapecioContract {

    interface TrapecioModel {
        fun CalcularArea(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun CalcularPerimetro(lado1: Float, lado2: Float, baseMayor: Float, baseMenor: Float): Float
        fun ValidarTrapecio(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean
    }

    interface TrapecioView {
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowError()
    }

    interface TrapecioPresenter {
        fun CalcularArea(baseMayor: Float, baseMenor: Float, altura: Float)
        fun CalcularPerimetro(lado1: Float, lado2: Float, baseMayor: Float, baseMenor: Float, altura: Float)
    }
}
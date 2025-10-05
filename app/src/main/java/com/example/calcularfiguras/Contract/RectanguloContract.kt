package com.example.calcularfiguras.Contract

interface RectanguloContract {
    interface RectanguloModel {
        fun CalcularArea(base: Float, altura: Float): Float
        fun CalcularPerimetro(base: Float, altura: Float): Float
        fun ValidarRectangulo(base: Float, altura: Float): Boolean
    }

    interface RectanguloView {
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowError()
    }

    interface RectanguloPresenter {
        fun CalcularArea(base: Float, altura: Float)
        fun CalcularPerimetro(base: Float, altura: Float)
    }
}
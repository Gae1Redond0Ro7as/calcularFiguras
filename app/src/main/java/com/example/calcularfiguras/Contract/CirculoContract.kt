package com.example.calcularfiguras.Contract

interface CirculoContract {
    interface CirculoModel {
        fun CalcularArea(radio: Float): Float
        fun CalcularPerimetro(radio: Float): Float
        fun ValidarCirculo(radio: Float): Boolean
    }

    interface CirculoView {
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowError()
    }

    interface CirculoPresenter {
        fun CalcularArea(radio: Float)
        fun CalcularPerimetro(radio: Float)
    }
}
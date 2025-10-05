package com.example.calcularfiguras.Presenter

import com.example.calcularfiguras.Contract.CirculoContract
import com.example.calcularfiguras.Model.CirculoModel

class CirculoPresenter(private val vista: CirculoContract.CirculoView): CirculoContract.CirculoPresenter {
    private val modelo: CirculoContract.CirculoModel = CirculoModel()

    override fun CalcularArea(radio: Float) {
        if (modelo.ValidarCirculo(radio)) {
            val area = modelo.CalcularArea(radio)
            vista.ShowArea(area)
        } else {
            vista.ShowError()
        }
    }

    override fun CalcularPerimetro(radio: Float) {
        if (modelo.ValidarCirculo(radio)) {
            val perimetro = modelo.CalcularPerimetro(radio)
            vista.ShowPerimetro(perimetro)
        } else {
            vista.ShowError()
        }
    }
}
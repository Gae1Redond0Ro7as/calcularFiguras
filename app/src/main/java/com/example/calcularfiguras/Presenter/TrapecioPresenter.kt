package com.example.calcularfiguras.Presenter

import com.example.calcularfiguras.Contract.TrapecioContract
import com.example.calcularfiguras.Model.TrapecioModel

class TrapecioPresenter(private val vista: TrapecioContract.TrapecioView): TrapecioContract.TrapecioPresenter {
    private val modelo: TrapecioContract.TrapecioModel = TrapecioModel()

    override fun CalcularArea(baseMayor: Float, baseMenor: Float, altura: Float) {
        if (modelo.ValidarTrapecio(baseMayor, baseMenor, altura, 1f, 1f)) {
            val area = modelo.CalcularArea(baseMayor, baseMenor, altura)
            vista.ShowArea(area)
        } else {
            vista.ShowError()
        }
    }

    override fun CalcularPerimetro(lado1: Float, lado2: Float, baseMayor: Float, baseMenor: Float, altura: Float) {
        if (modelo.ValidarTrapecio(baseMayor, baseMenor, altura, lado1, lado2)) {
            val perimetro = modelo.CalcularPerimetro(lado1, lado2, baseMayor, baseMenor)
            vista.ShowPerimetro(perimetro)
        } else {
            vista.ShowError()
        }
    }
}
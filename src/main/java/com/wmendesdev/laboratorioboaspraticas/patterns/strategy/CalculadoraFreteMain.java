package com.wmendesdev.laboratorioboaspraticas.patterns.strategy;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois.CalculadoraFreteComPadrao;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.antes.CalculadoraFreteSemPadrao;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.TipoFrete;

import java.math.BigDecimal;

public class CalculadoraFreteMain {

    public static void main(String[] args) {
        Pedido pedido = new Pedido(
                new BigDecimal("300"),
                BigDecimal.TEN,
                "999",
                true,
                TipoFrete.ECONOMICO
        );

        CalculadoraFreteComPadrao comPadrao = new CalculadoraFreteComPadrao();
        ResumoFrete resumoFreteComPadrao = comPadrao.calcular(pedido);
        System.out.println(resumoFreteComPadrao);

        System.out.println("---");

        CalculadoraFreteSemPadrao semPadrao = new CalculadoraFreteSemPadrao();
        ResumoFrete resumoFreteSemPadrao = semPadrao.calcular(pedido);
        System.out.println(resumoFreteSemPadrao);
    }

}

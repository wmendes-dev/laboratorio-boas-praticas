package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;

public class CalculadoraFreteComPadrao {

    private CalculoFreteStrategyFactory strategyFactory = new CalculoFreteStrategyFactory();

    public ResumoFrete calcular(Pedido pedido) {
        ICalculoFreteStrategy strategy = strategyFactory.getStrategy(pedido.getTipoFrete());
        return strategy.calcularFrete(pedido);
    }

}

package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.TipoFrete;

public class CalculoFreteStrategyFactory {

    public ICalculoFreteStrategy getStrategy(TipoFrete tipoFrete) {
        return switch (tipoFrete) {
            case ECONOMICO -> new CalculoFreteEconomico();
            case EXPRESSO -> new CalculoFreteExpresso();
            case RETIRADA_LOJA -> new CalculoFreteRetiradaLoja();
        };
    }

}

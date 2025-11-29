package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;

public interface ICalculoFreteStrategy {

    ResumoFrete calcularFrete(Pedido pedido);

}

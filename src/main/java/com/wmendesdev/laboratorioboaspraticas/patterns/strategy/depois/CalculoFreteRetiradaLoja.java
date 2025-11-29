package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;

import java.math.BigDecimal;

public class CalculoFreteRetiradaLoja implements ICalculoFreteStrategy {

    private static final BigDecimal FRETE_RETIRADA_FIXO = BigDecimal.ZERO;

    private static final int PRAZO_RETIRADA_PADRAO = 3;
    private static final int PRAZO_RETIRADA_VIP = 1;

    @Override
    public ResumoFrete calcularFrete(Pedido pedido) {
        Integer prazoEmDias = pedido.isVip() ? PRAZO_RETIRADA_VIP : PRAZO_RETIRADA_PADRAO;
        return new ResumoFrete(FRETE_RETIRADA_FIXO, prazoEmDias);
    }

}

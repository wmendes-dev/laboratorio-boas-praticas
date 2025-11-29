package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculoFreteEconomico implements ICalculoFreteStrategy {

    private static final BigDecimal VALOR_MINIMO_PEDIDO_DESCONTO = new BigDecimal("300");
    private static final BigDecimal VALOR_MINIMO_PEDIDO_DESCONTO_VIP = new BigDecimal("500");
    private static final BigDecimal DESCONTO_PEDIDO_ALTO = new BigDecimal("0.50");

    private static final BigDecimal FRETE_FIXO_ECONOMICO = new BigDecimal("10.00");
    private static final BigDecimal FRETE_POR_KG_ECONOMICO = new BigDecimal("2.00");

    private static final int PRAZO_ECONOMICO_PADRAO = 7;
    private static final int PRAZO_ECONOMICO_VIP = 5;

    @Override
    public ResumoFrete calcularFrete(Pedido pedido) {
        if (pedido.isVip() && pedido.getValorTotalItens().compareTo(VALOR_MINIMO_PEDIDO_DESCONTO_VIP) >= 0) {
            return new ResumoFrete(BigDecimal.ZERO, PRAZO_ECONOMICO_VIP);
        }

        BigDecimal valorFrete = FRETE_FIXO_ECONOMICO.add(FRETE_POR_KG_ECONOMICO.multiply(pedido.getPesoTotalKg()));

        if (pedido.getValorTotalItens().compareTo(VALOR_MINIMO_PEDIDO_DESCONTO) >= 0) {
            valorFrete = valorFrete.multiply(DESCONTO_PEDIDO_ALTO).setScale(2, RoundingMode.HALF_UP);
        }

        return new ResumoFrete(valorFrete, PRAZO_ECONOMICO_PADRAO);
    }

}

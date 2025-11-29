package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;

import java.math.BigDecimal;

public class CalculoFreteExpresso implements ICalculoFreteStrategy {

    private static final BigDecimal FRETE_FIXO_EXPRESSO = new BigDecimal("20.00");
    private static final BigDecimal FRETE_POR_KG_EXPRESSO = new BigDecimal("5.00");

    private static final int PRAZO_EXPRESSO_PADRAO = 2;
    private static final int PRAZO_EXPRESSO_VIP = 1;

    private static final BigDecimal TAXA_EXTRA_REGIAO_DISTANTE = new BigDecimal("15.00");
    private static final String PREFIXO_CEP_REGIAO_DISTANTE = "8";

    @Override
    public ResumoFrete calcularFrete(Pedido pedido) {
        BigDecimal valorFrete = FRETE_FIXO_EXPRESSO.add(FRETE_POR_KG_EXPRESSO.multiply(pedido.getPesoTotalKg()));
        Integer prazoEmDias = PRAZO_EXPRESSO_PADRAO;

        if (pedido.getCepDestino().startsWith(PREFIXO_CEP_REGIAO_DISTANTE)) {
            valorFrete = valorFrete.add(TAXA_EXTRA_REGIAO_DISTANTE);
        }

        if (pedido.isVip()) {
            prazoEmDias = PRAZO_EXPRESSO_VIP;
        }

        return new ResumoFrete(valorFrete, prazoEmDias);
    }

}

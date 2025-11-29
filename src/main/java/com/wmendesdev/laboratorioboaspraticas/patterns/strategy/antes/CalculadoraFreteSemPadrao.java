package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.antes;

import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.Pedido;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.ResumoFrete;
import com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio.TipoFrete;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraFreteSemPadrao {

    // FRETE ECONÔMICO
    private static final BigDecimal VALOR_MINIMO_PEDIDO_DESCONTO = new BigDecimal("300");
    private static final BigDecimal VALOR_MINIMO_PEDIDO_DESCONTO_VIP = new BigDecimal("500");
    private static final BigDecimal DESCONTO_PEDIDO_ALTO = new BigDecimal("0.50");

    private static final BigDecimal FRETE_FIXO_ECONOMICO = new BigDecimal("10.00");
    private static final BigDecimal FRETE_POR_KG_ECONOMICO = new BigDecimal("2.00");

    private static final int PRAZO_ECONOMICO_PADRAO = 7;
    private static final int PRAZO_ECONOMICO_VIP = 5;

    // FRETE EXPRESSO
    private static final BigDecimal FRETE_FIXO_EXPRESSO = new BigDecimal("20.00");
    private static final BigDecimal FRETE_POR_KG_EXPRESSO = new BigDecimal("5.00");

    private static final int PRAZO_EXPRESSO_PADRAO = 2;
    private static final int PRAZO_EXPRESSO_VIP = 1;

    private static final BigDecimal TAXA_EXTRA_REGIAO_DISTANTE = new BigDecimal("15.00");
    private static final String PREFIXO_CEP_REGIAO_DISTANTE = "8";

    // RETIRADA EM LOJA
    private static final BigDecimal FRETE_RETIRADA_FIXO = BigDecimal.ZERO;

    private static final int PRAZO_RETIRADA_PADRAO = 3;
    private static final int PRAZO_RETIRADA_VIP = 1;

    public ResumoFrete calcular(Pedido pedido) {
        if (TipoFrete.ECONOMICO.equals(pedido.getTipoFrete())) {
            return calcularFreteEconomico(pedido);
        }

        if (TipoFrete.EXPRESSO.equals(pedido.getTipoFrete())) {
            return calcularFreteExpresso(pedido);
        }

        return calcularFreteRetirada(pedido);
    }

    private ResumoFrete calcularFreteEconomico(Pedido pedido) {
        if (pedido.isVip() && pedido.getValorTotalItens().compareTo(VALOR_MINIMO_PEDIDO_DESCONTO_VIP) >= 0) {
            return new ResumoFrete(BigDecimal.ZERO, PRAZO_ECONOMICO_VIP);
        }

        BigDecimal valorFrete = FRETE_FIXO_ECONOMICO.add(FRETE_POR_KG_ECONOMICO.multiply(pedido.getPesoTotalKg()));

        if (pedido.getValorTotalItens().compareTo(VALOR_MINIMO_PEDIDO_DESCONTO) >= 0) {
            valorFrete = valorFrete.multiply(DESCONTO_PEDIDO_ALTO).setScale(2, RoundingMode.HALF_UP);
        }

        return new ResumoFrete(valorFrete, PRAZO_ECONOMICO_PADRAO);
    }

    private ResumoFrete calcularFreteExpresso(Pedido pedido) {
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

    private ResumoFrete calcularFreteRetirada(Pedido pedido) {
        Integer prazoEmDias = pedido.isVip() ? PRAZO_RETIRADA_VIP : PRAZO_RETIRADA_PADRAO;
        return new ResumoFrete(FRETE_RETIRADA_FIXO, prazoEmDias);
    }

}

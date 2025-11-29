package com.wmendesdev.laboratorioboaspraticas.cleancode.remocao_duplicidade;

import java.math.BigDecimal;

public class ExemploRemocaoDuplicidadeDepois {

    private static final BigDecimal LIMITE_FRETE_GRATIS = new BigDecimal("300");
    private static final BigDecimal FRETE_NORMAL = new BigDecimal("20.00");
    private static final BigDecimal FRETE_EXPRESSO = new BigDecimal("40.00");

    public BigDecimal calcularFreteNormal(BigDecimal valorPedido) {
        return calcularFrete(valorPedido, FRETE_NORMAL);
    }

    public BigDecimal calcularFreteExpresso(BigDecimal valorPedido) {
        return calcularFrete(valorPedido, FRETE_EXPRESSO);
    }

    private BigDecimal calcularFrete(BigDecimal valorPedido, BigDecimal valorFrete) {
        if (pedidoTemDireitoAFreteGratis(valorPedido)) {
            return BigDecimal.ZERO;
        }
        return valorFrete;
    }

    private boolean pedidoTemDireitoAFreteGratis(BigDecimal valorPedido) {
        return valorPedido.compareTo(LIMITE_FRETE_GRATIS) > 0;
    }
}

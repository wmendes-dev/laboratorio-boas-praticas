package com.wmendesdev.laboratorioboaspraticas.cleancode.remocao_duplicidade;

import java.math.BigDecimal;

public class ExemploRemocaoDuplicidadeAntes {

    public BigDecimal calcularFreteNormal(BigDecimal valorPedido) {
        if (valorPedido.compareTo(new BigDecimal("300")) > 0) { // verificação duplicada
            return BigDecimal.ZERO;
        }
        return new BigDecimal("20.00");
    }

    public BigDecimal calcularFreteExpresso(BigDecimal valorPedido) {
        if (valorPedido.compareTo(new BigDecimal("300")) > 0) { // verificação duplicada
            return BigDecimal.ZERO;
        }
        return new BigDecimal("40.00");
    }
}

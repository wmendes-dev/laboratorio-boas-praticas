package com.wmendesdev.laboratorioboaspraticas.cleancode.nomes_significativos;

import java.math.BigDecimal;
import java.util.List;

public class ExemploNomesSignificativosAntes {

    // nome vago
    private BigDecimal v;

    // variável sem intenção
    public BigDecimal calc(List<BigDecimal> l) {
        BigDecimal r = BigDecimal.ZERO;

        for (BigDecimal x : l) {
            r = r.add(x);
        }

        this.v = r;
        return r;
    }

    // método com nome genérico demais
    public void proc(String s) {
        if (s != null && !s.isBlank()) {
            System.out.println("OK: " + s);
        }
    }
}

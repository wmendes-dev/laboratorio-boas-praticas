package com.wmendesdev.laboratorioboaspraticas.cleancode.metodos_pequenos;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

public class ExemploMetodosPequenosAntes {

    public void processarPedido(Pedido pedido) {
        // validações
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido inválido");
        }
        if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }

        // cálculo do total
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal valorItem : pedido.getItens()) {
            total = total.add(valorItem);
        }
        pedido.setTotal(total);

        // simulação de persistência
        System.out.println("Salvando pedido no banco... " + pedido);
    }

    @Data
    public class Pedido {
        private List<BigDecimal> itens;
        private BigDecimal total;
    }

}

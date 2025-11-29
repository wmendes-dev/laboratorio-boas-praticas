package com.wmendesdev.laboratorioboaspraticas.cleancode.metodos_pequenos;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

public class ExemploMetodosPequenosDepois {

    public void processarPedido(Pedido pedido) {
        validarPedido(pedido);
        calcularTotal(pedido);
        salvarPedido(pedido);
    }

    private void validarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido inválido");
        }
        if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
    }

    private void calcularTotal(Pedido pedido) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal valorItem : pedido.getItens()) {
            total = total.add(valorItem);
        }
        pedido.setTotal(total);
    }

    private void salvarPedido(Pedido pedido) {
        System.out.println("Salvando pedido no banco... " + pedido);
    }

    @Data
    public class Pedido {
        private List<BigDecimal> itens;
        private BigDecimal total;
    }

}
package com.wmendesdev.laboratorioboaspraticas.cleancode.nomes_significativos;

import java.math.BigDecimal;
import java.util.List;

public class ExemploNomesSignificativosDepois {

    private BigDecimal valorTotalPedido;

    public BigDecimal calcularValorTotalPedido(List<BigDecimal> valoresDosItens) {
        BigDecimal total = BigDecimal.ZERO;

        for (BigDecimal valorItem : valoresDosItens) {
            total = total.add(valorItem);
        }

        this.valorTotalPedido = total;
        return total;
    }

    public void exibirMensagemDeSucesso(String mensagem) {
        if (mensagem == null || mensagem.isBlank()) {
            return;
        }

        System.out.println("Operação realizada com sucesso: " + mensagem);
    }
}

package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class Pedido {

    private BigDecimal valorTotalItens;
    private BigDecimal pesoTotalKg;
    private String cepDestino;
    private boolean vip;
    private TipoFrete tipoFrete;

}

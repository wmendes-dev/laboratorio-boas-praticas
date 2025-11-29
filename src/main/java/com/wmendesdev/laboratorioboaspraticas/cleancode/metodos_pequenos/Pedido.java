package com.wmendesdev.laboratorioboaspraticas.cleancode.metodos_pequenos;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Pedido {
    private List<BigDecimal> itens;
    private BigDecimal total;
}
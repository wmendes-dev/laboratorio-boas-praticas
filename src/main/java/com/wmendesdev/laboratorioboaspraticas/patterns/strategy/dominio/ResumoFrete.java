package com.wmendesdev.laboratorioboaspraticas.patterns.strategy.dominio;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ResumoFrete {

    private BigDecimal valorFrete;
    private Integer prazoEmDias;

}

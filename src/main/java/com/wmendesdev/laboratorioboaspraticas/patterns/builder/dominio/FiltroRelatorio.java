package com.wmendesdev.laboratorioboaspraticas.patterns.builder.dominio;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FiltroRelatorio {

    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String cliente;
    private Boolean somentePagas;
    private Boolean ativo;

}

package com.wmendesdev.laboratorioboaspraticas.cleancode.objeto_parametro;

import java.time.LocalDate;

public class ExemploObjetoParametroDepois {

    public void gerarRelatorio(ConfiguracaoRelatorio configuracao) {
        // lógica de geração do relatório
    }

    public class ConfiguracaoRelatorio {

        private LocalDate dataInicial;
        private LocalDate dataFinal;
        private String formato;
        private boolean incluirTotais;
        private boolean incluirDetalhes;
        private String ordenarPor;
    }

}

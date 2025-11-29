package com.wmendesdev.laboratorioboaspraticas.patterns.builder.depois;

import com.wmendesdev.laboratorioboaspraticas.patterns.builder.dominio.FiltroRelatorio;

public class RelatorioVendasComPadrao {

    public void gerar(FiltroRelatorio filtro) {
        String query = montarSQL(filtro);
        // outros métodos para gerar o relatório
    }

    public String montarSQL(FiltroRelatorio filtro) {
        return SqlSelect.builder()
                .select("v.id", "v.data", "v.cliente", "v.valor_total")
                .from("VENDAS v")
                .where("1 = 1") // mantém estrutura original

                .whereIf(filtro.getDataInicio() != null,
                        "v.data >= :dataInicio")

                .whereIf(filtro.getDataFim() != null,
                        "v.data <= :dataFim")

                .whereIf(filtro.getCliente() != null && !filtro.getCliente().isBlank(),
                        "v.cliente LIKE :cliente")

                .whereIf(Boolean.TRUE.equals(filtro.getSomentePagas()),
                        "v.situacao = 'PAGO'")

                .orderBy("v.data DESC")
                .build()
                .toSql();
    }

}

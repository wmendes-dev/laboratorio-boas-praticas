package com.wmendesdev.laboratorioboaspraticas.patterns.builder.antes;

import com.wmendesdev.laboratorioboaspraticas.patterns.builder.dominio.FiltroRelatorio;

public class RelatorioVendasSemPadrao {

    public void gerar(FiltroRelatorio filtro) {
        String query = montarSQL(filtro);
        // outros métodos para gerar o relatório
    }

    private String montarSQL(FiltroRelatorio filtro) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT v.id, v.data, v.cliente, v.valor_total ");
        sql.append("FROM VENDAS v ");
        sql.append("WHERE 1 = 1 ");

        if (filtro.getDataInicio() != null) {
            sql.append("AND v.data >= :dataInicio ");
        }

        if (filtro.getDataFim() != null) {
            sql.append("AND v.data <= :dataFim ");
        }

        if (filtro.getCliente() != null && !filtro.getCliente().isBlank()) {
            sql.append("AND v.cliente LIKE :cliente ");
        }

        if (Boolean.TRUE.equals(filtro.getSomentePagas())) {
            sql.append("AND v.situacao = 'PAGO' ");
        }

        sql.append("ORDER BY v.data DESC");

        return sql.toString();
    }

}

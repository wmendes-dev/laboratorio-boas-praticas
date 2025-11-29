package com.wmendesdev.laboratorioboaspraticas.patterns.builder.depois;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SqlSelect {

    private final List<String> colunas;
    private final String tabela;
    private final List<String> condicoes;
    private final String orderBy;

    private SqlSelect(Builder b) {
        this.colunas = b.colunas;
        this.tabela = b.tabela;
        this.condicoes = b.condicoes;
        this.orderBy = b.orderBy;
    }

    public String toSql() {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ").append(String.join(", ", colunas)).append(" ");
        sb.append("FROM ").append(tabela).append(" ");

        if (!condicoes.isEmpty()) {
            sb.append("WHERE ");
            sb.append(String.join(" AND ", condicoes)).append(" ");
        }

        if (orderBy != null) {
            sb.append("ORDER BY ").append(orderBy);
        }

        return sb.toString();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final List<String> colunas = new ArrayList<>();
        private String tabela;
        private final List<String> condicoes = new ArrayList<>();
        private String orderBy;

        public Builder select(String... cols) {
            Collections.addAll(this.colunas, cols);
            return this;
        }

        public Builder from(String tabela) {
            this.tabela = tabela;
            return this;
        }

        public Builder where(String condicao) {
            this.condicoes.add(condicao);
            return this;
        }

        public Builder whereIf(boolean condicaoVerdadeira, String condicaoSql) {
            if (condicaoVerdadeira) {
                this.condicoes.add(condicaoSql);
            }
            return this;
        }

        public Builder orderBy(String orderBy) {
            this.orderBy = orderBy;
            return this;
        }

        public SqlSelect build() {
            if (tabela == null) {
                throw new IllegalStateException("Tabela é obrigatória.");
            }
            if (colunas.isEmpty()) {
                this.colunas.add("*");
            }
            return new SqlSelect(this);
        }
    }
}

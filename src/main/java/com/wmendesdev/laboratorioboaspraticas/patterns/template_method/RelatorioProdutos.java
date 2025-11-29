package com.wmendesdev.laboratorioboaspraticas.patterns.template_method;

public class RelatorioProdutos extends RelatorioTemplate {

    @Override
    protected void buscarDados() {
        System.out.println("Buscando produtos.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando produtos.");
    }

    @Override
    protected void gerarArquivo() {
        System.out.println("Gerando arquivo do relatório de produtos.");
    }

}

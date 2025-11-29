package com.wmendesdev.laboratorioboaspraticas.patterns.template_method;

public class RelatorioClientes extends RelatorioTemplate {

    @Override
    protected void buscarDados() {
        System.out.println("Buscando clientes.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando clientes.");
    }

    @Override
    protected void gerarArquivo() {
        System.out.println("Gerando arquivo do relatório de clientes.");
    }

}

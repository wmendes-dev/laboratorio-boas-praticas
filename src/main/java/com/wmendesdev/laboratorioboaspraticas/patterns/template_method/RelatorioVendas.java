package com.wmendesdev.laboratorioboaspraticas.patterns.template_method;

public class RelatorioVendas extends RelatorioTemplate {

    @Override
    protected void buscarDados() {
        System.out.println("Buscando vendas.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando vendas.");
    }

    @Override
    protected void gerarArquivo() {
        System.out.println("Gerando arquivo do relatório de vendas.");
    }

}

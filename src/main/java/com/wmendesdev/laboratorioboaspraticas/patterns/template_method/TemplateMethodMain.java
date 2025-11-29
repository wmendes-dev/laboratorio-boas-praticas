package com.wmendesdev.laboratorioboaspraticas.patterns.template_method;

public class TemplateMethodMain {

    public static void main(String[] args) {
        RelatorioProdutos relatorioProdutos = new RelatorioProdutos();
        relatorioProdutos.gerar();
        System.out.println("---");

        RelatorioClientes relatorioClientes = new RelatorioClientes();
        relatorioClientes.gerar();
        System.out.println("---");

        RelatorioVendas relatorioVendas = new RelatorioVendas();
        relatorioVendas.gerar();
        System.out.println("---");
    }

}

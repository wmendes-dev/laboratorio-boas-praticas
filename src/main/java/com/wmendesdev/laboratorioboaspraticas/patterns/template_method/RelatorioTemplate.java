package com.wmendesdev.laboratorioboaspraticas.patterns.template_method;

public abstract class RelatorioTemplate {

    public final void gerar() {
        buscarDados();
        processarDados();
        gerarArquivo();
        notificarConclusao();
    }

    protected abstract void buscarDados();

    protected abstract void processarDados();

    protected abstract void gerarArquivo();

    protected void notificarConclusao() {
        System.out.println("Relatório gerado com sucesso!");
    };

}

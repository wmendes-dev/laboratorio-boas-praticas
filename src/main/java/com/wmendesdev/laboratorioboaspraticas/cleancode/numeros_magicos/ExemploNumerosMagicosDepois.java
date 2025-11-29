package com.wmendesdev.laboratorioboaspraticas.cleancode.numeros_magicos;

public class ExemploNumerosMagicosDepois {

    private static final int LIMITE_VELOCIDADE = 120;

    public void verificarVelocidade(Integer velocidade) {
        if (excedeLimite(velocidade)) {
            aplicarMulta();
        }
    }

    private boolean excedeLimite(int velocidade) {
        return velocidade > LIMITE_VELOCIDADE; // sem número mágico
    }

    public void aplicarMulta() {
        // lógica de aplicação da multa
    }

}

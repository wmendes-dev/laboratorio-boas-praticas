package com.wmendesdev.laboratorioboaspraticas.cleancode.retorno_antecipado;

public class ExemploRetornoAntecipadoDepois {

    public void processarTexto(String texto) {
        if (texto == null) return;
        if (texto.isBlank()) return;
        if (texto.length() <= 3) return;

        System.out.println("Texto válido: " + texto);
    }
}
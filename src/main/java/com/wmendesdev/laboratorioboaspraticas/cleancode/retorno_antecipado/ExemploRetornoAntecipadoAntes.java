package com.wmendesdev.laboratorioboaspraticas.cleancode.retorno_antecipado;

public class ExemploRetornoAntecipadoAntes {

    public void processarTexto(String texto) {
        if (texto != null) {
            if (!texto.isBlank()) {
                if (texto.length() > 3) {
                    System.out.println("Texto válido: " + texto);
                }
            }
        }
    }
}
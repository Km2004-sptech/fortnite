package br.com.fortnite.enums;

import java.util.Random;

public enum RaridadeArma {
    COMUM(1.0),
    INCOMUM(1.2),
    RARO(1.4),
    EPICO(1.6),
    LENDARIO(1.8),
    MITICO(2.0);

    private final double multiplicador;

    RaridadeArma(double multiplicador) {
        this.multiplicador = multiplicador;
    }

    public double getMultiplicador() {
        return multiplicador;
    }

    // Sorteia uma raridade aleatória
    public static RaridadeArma gerarAleatoria() {
        RaridadeArma[] raridades = values();
        Random random = new Random();
        return raridades[random.nextInt(raridades.length)];
    }
}
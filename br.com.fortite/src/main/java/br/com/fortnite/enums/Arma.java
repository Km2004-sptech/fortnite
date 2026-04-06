package br.com.fortnite.enums;

import java.util.Random;

public enum Arma {
    RIFLE(25, 50),
    SNIPER(80, 200),
    SUBMETRALHADORA(20, 30),
    PISTOLA(15, 25),
    ESPINGARDA(40, 20);

    private final int danoBase;
    private final int alcanceIdeal;
    private final RaridadeArma raridade;

    Arma(int danoBase, int alcanceIdeal) {
        this.danoBase = danoBase;
        this.alcanceIdeal = alcanceIdeal;
        this.raridade = RaridadeArma.gerarAleatoria(); // sorteia raridade ao criar
    }

    public int calcularDano(int distancia) {
        Random random = new Random();

        // Caso especial: Sniper tem mais chance de errar se estiver muito perto
        if (this == SNIPER && distancia < alcanceIdeal) {
            // Quanto mais perto, maior a chance de erro
            int chanceErro = Math.max(1, alcanceIdeal / distancia);
            if (random.nextInt(chanceErro) == 0) {
                System.out.println("Sniper errou o disparo por estar muito perto!");
                return 0;
            }
        }

        int dano;

        // Se a distância for menor ou igual ao alcance ideal, aplica dano máximo
        if (distancia <= alcanceIdeal) {
            dano = danoBase;
        } else {
            // Se estiver mais longe, reduz proporcionalmente
            double fatorReducao = (double) alcanceIdeal / distancia;
            dano = (int) Math.round(danoBase * fatorReducao);
        }

        // Aplica multiplicador da raridade
        dano = (int) Math.round(dano * raridade.getMultiplicador());

        // Garante que o dano nunca seja menor que 5 (exceto se errou, que já retorna 0)
        return Math.max(dano, 5);
    }

    public int getDanoBase() {
        return danoBase;
    }

    public int getAlcanceIdeal() {
        return alcanceIdeal;
    }

    public RaridadeArma getRaridade() {
        return raridade;
    }
}
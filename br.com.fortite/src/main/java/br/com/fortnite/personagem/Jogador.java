package br.com.fortnite.personagem;

import br.com.fortnite.cosmeticos.Vestiario;
import br.com.fortnite.enums.Arma;

import java.util.Random;

public class Jogador extends Personagem {
    private Vestiario vestiario;

    public Jogador() {
        super();
        this.vestiario = new Vestiario();

        // Jogador começa com 2 armas aleatórias
        Arma[] armas = Arma.values();
        Random random = new Random();

        Arma arma1 = armas[random.nextInt(armas.length)];
        Arma arma2 = armas[random.nextInt(armas.length)];

        inventario.add(arma1);
        inventario.add(arma2);

        armaAtual = arma1; // equipa a primeira
        System.out.println("Jogador iniciou com as armas: " + arma1 + " e " + arma2);
    }

    @Override
    public void atacar(Personagem alvo, int distancia) {
        if (armaAtual == null) {
            System.out.println("Jogador não tem arma equipada!");
            return;
        }

        // 1 em 4 chance de errar
        Random random = new Random();
        if (random.nextInt(4) == 0) {
            System.out.println("Jogador errou o ataque!");
            return;
        }

        int dano = armaAtual.calcularDano(distancia);
        System.out.println("Jogador atacou com " + armaAtual + " causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }

    public Vestiario getVestiario() {
        return vestiario;
    }
}
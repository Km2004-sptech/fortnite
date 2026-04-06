package br.com.fortnite.personagem;

import br.com.fortnite.enums.Arma;
import br.com.fortnite.interfaces.Combatente;

import java.util.Random;

public class Inimigo extends Personagem implements Combatente {

    public Inimigo() {
        super();
        // Inimigo começa com uma arma aleatória
        Arma[] armas = Arma.values();
        Arma armaInicial = armas[new Random().nextInt(armas.length)];
        inventario.add(armaInicial);
        armaAtual = armaInicial;
        System.out.println("Inimigo iniciou com a arma: " + armaInicial);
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
            System.out.println("Inimigo errou o ataque!");
            return;
        }

        int dano = armaAtual.calcularDano(distancia);
        System.out.println("Jogador atacou com " + armaAtual + " causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }
}
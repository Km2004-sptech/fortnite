package br.com.fortnite.partida;

import br.com.fortnite.enums.Arma;
import br.com.fortnite.enums.LocalDeQueda;
import br.com.fortnite.exceptions.ConstruirException;
import br.com.fortnite.personagem.Inimigo;
import br.com.fortnite.personagem.Jogador;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partida {
    private Jogador jogador;
    private List<Inimigo> inimigos;
    private LocalDeQueda localDeQueda;
    private Random random;

    public Partida(Jogador jogador) {
        this.jogador = jogador;
        this.inimigos = new ArrayList<>();
        this.random = new Random();

        // cria 5 inimigos com armas aleatórias
        for (int i = 0; i < 5; i++) {
            Inimigo inimigo = new Inimigo();
            Arma armaAleatoria = Arma.values()[random.nextInt(Arma.values().length)];
            inimigo.getInventario().add(armaAleatoria);
            inimigo.trocarArma(armaAleatoria);
            inimigos.add(inimigo);
        }
    }

    public void escolherLocalDeQueda(LocalDeQueda local) {
        this.localDeQueda = local;
        System.out.println("Jogador escolheu cair em: " + local);
    }

    public void iniciar() {
        System.out.println("Partida iniciada!");
        System.out.println("Jogador pulou do ônibus e caiu em " + localDeQueda);

        for (Inimigo inimigo : inimigos) {
            if (!jogador.estaVivo()) {
                System.out.println("Jogador foi derrotado!");
                return;
            }

            System.out.println("\nEncontrou um inimigo!");
            int distancia = random.nextInt(50) + 10; // distância aleatória entre 10 e 60

            while (jogador.estaVivo() && inimigo.estaVivo()) {
                // Jogador ataca
                jogador.atacar(inimigo, distancia);

                // Se inimigo ainda estiver vivo, contra-ataca
                if (inimigo.estaVivo()) {
                    inimigo.atacar(jogador, distancia);
                }

                // Exemplo de ação extra: jogador pode construir escada
                try {
                    jogador.construirEscada();
                } catch (ConstruirException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }

            if (jogador.estaVivo()) {
                System.out.println("Jogador derrotou o inimigo e pegou sua arma!");
                jogador.getInventario().add(inimigo.getArmaAtual());
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("\nJogador venceu a partida!");
        }
    }
}
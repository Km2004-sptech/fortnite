package br.com.fortnite.interfaces;

import br.com.fortnite.personagem.Personagem;
import br.com.fortnite.enums.Arma;
import br.com.fortnite.exceptions.ConstruirException;

public interface Combatente {
    void atacar(Personagem alvo, int distancia);
    void defender();
    void construirEscada() throws ConstruirException;
    void seAfastar();
    void beberEscudo(int quantidade);
    void curarVida(int quantidade);
    void trocarArma(Arma novaArma);
}
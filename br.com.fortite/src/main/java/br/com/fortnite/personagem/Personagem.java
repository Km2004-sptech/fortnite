package br.com.fortnite.personagem;

import br.com.fortnite.enums.Arma;
import br.com.fortnite.exceptions.ConstruirException;
import br.com.fortnite.interfaces.Combatente;

import java.util.ArrayList;
import java.util.List;

public abstract class Personagem implements Combatente {
    protected Integer vida;
    protected Integer escudo;
    protected Arma armaAtual;
    protected List<Arma> inventario;
    protected Integer distanciaDoOponente;
    protected Boolean paredeAtiva;

    public Personagem() {
        this.vida = 100;
        this.escudo = 100;
        this.inventario = new ArrayList<>();
        this.distanciaDoOponente = 50;
        this.paredeAtiva = false;
    }

    @Override
    public abstract void atacar(Personagem alvo, int distancia);

    @Override
    public void defender() {
        paredeAtiva = true;
        System.out.println(getClass().getSimpleName() + " construiu uma parede! O próximo ataque será bloqueado.");
    }

    @Override
    public void construirEscada() throws ConstruirException {
        if (distanciaDoOponente <= 5) {
            throw new ConstruirException(getClass().getSimpleName() + " já está muito perto do oponente!");
        }
        distanciaDoOponente -= 10;
        System.out.println(getClass().getSimpleName() + " construiu uma escada e se aproximou. Distância atual: " + distanciaDoOponente);
    }

    @Override
    public void seAfastar() {
        distanciaDoOponente += 10;
        System.out.println(getClass().getSimpleName() + " se afastou. Distância atual: " + distanciaDoOponente);
    }

    @Override
    public void beberEscudo(int quantidade) {
        escudo = Math.min(escudo + quantidade, 100);
        System.out.println(getClass().getSimpleName() + " bebeu escudo. Escudo atual: " + escudo);
    }

    @Override
    public void curarVida(int quantidade) {
        vida = Math.min(vida + quantidade, 100);
        System.out.println(getClass().getSimpleName() + " se curou. Vida atual: " + vida);
    }

    @Override
    public void trocarArma(Arma novaArma) {
        if (inventario.contains(novaArma)) {
            armaAtual = novaArma;
            System.out.println(getClass().getSimpleName() + " trocou para " + novaArma);
        } else {
            System.out.println("Arma não está no inventário!");
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void receberDano(int dano) {
        if (paredeAtiva) {
            System.out.println(getClass().getSimpleName() + " bloqueou o ataque com a parede!");
            paredeAtiva = false;
            return;
        }

        if (escudo > 0) {
            int danoEscudo = Math.min(dano, escudo);
            escudo -= danoEscudo;
            dano -= danoEscudo;
        }

        vida -= dano;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println(getClass().getSimpleName() + " recebeu dano. Vida: " + vida + ", Escudo: " + escudo);

        // Mensagem de morte quando a vida chega a zero
        if (vida == 0) {
            System.out.println(getClass().getSimpleName() + " foi derrotado!");
        }
    }

    public Integer getVida() {
        return vida;
    }

    public void setVida(Integer vida) {
        this.vida = vida;
    }

    public Integer getEscudo() {
        return escudo;
    }

    public void setEscudo(Integer escudo) {
        this.escudo = escudo;
    }

    public Arma getArmaAtual() {
        return armaAtual;
    }

    public void setArmaAtual(Arma armaAtual) {
        this.armaAtual = armaAtual;
    }

    public List<Arma> getInventario() {
        return inventario;
    }

    public void setInventario(List<Arma> inventario) {
        this.inventario = inventario;
    }

    public Integer getDistanciaDoOponente() {
        return distanciaDoOponente;
    }

    public void setDistanciaDoOponente(Integer distanciaDoOponente) {
        this.distanciaDoOponente = distanciaDoOponente;
    }

    public Boolean getParedeAtiva() {
        return paredeAtiva;
    }

    public void setParedeAtiva(Boolean paredeAtiva) {
        this.paredeAtiva = paredeAtiva;
    }
}
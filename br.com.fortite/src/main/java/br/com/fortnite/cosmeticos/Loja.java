package br.com.fortnite.cosmeticos;

import br.com.fortnite.personagem.Jogador;
import br.com.fortnite.exceptions.ItemNaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<String> skins;
    private List<String> mochilas;
    private List<String> picaretas;
    private List<String> gliders;
    private List<String> rastrosDeQueda;

    public Loja() {
        skins = new ArrayList<>();
        mochilas = new ArrayList<>();
        picaretas = new ArrayList<>();
        gliders = new ArrayList<>();
        rastrosDeQueda = new ArrayList<>();

        // adicionando alguns itens iniciais
        skins.add("Homem Aranha");
        skins.add("Bombardeira Estelar");
        mochilas.add("Asas do Amor");
        mochilas.add("Escudo Negro");
        picaretas.add("Varinha Estelar");
        picaretas.add("Pé de Cabra");
        gliders.add("Guarda Chuva");
        gliders.add("Dragão de Papel");
        rastrosDeQueda.add("Rastro Estelar");
        rastrosDeQueda.add("Rastro de Fogo");
    }

    public void mostrarItens() {
        System.out.println("Skins disponíveis: " + skins);
        System.out.println("Mochilas disponíveis: " + mochilas);
        System.out.println("Picaretas disponíveis: " + picaretas);
        System.out.println("Gliders disponíveis: " + gliders);
        System.out.println("Rastros de Queda disponíveis: " + rastrosDeQueda);
    }

    // Métodos de compra
    public void comprarSkin(Jogador jogador, String skin) throws ItemNaoEncontradoException {
        for (String s : skins) {
            if (s.equalsIgnoreCase(skin)) {
                jogador.getVestiario().adicionarSkin(s);
                System.out.println("Jogador comprou a skin: " + s);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void comprarMochila(Jogador jogador, String mochila) throws ItemNaoEncontradoException {
        for (String m : mochilas) {
            if (m.equalsIgnoreCase(mochila)) {
                jogador.getVestiario().adicionarMochila(m);
                System.out.println("Jogador comprou a mochila: " + m);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void comprarPicareta(Jogador jogador, String picareta) throws ItemNaoEncontradoException {
        for (String p : picaretas) {
            if (p.equalsIgnoreCase(picareta)) {
                jogador.getVestiario().adicionarPicareta(p);
                System.out.println("Jogador comprou a picareta: " + p);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void comprarGlider(Jogador jogador, String glider) throws ItemNaoEncontradoException {
        for (String g : gliders) {
            if (g.equalsIgnoreCase(glider)) {
                jogador.getVestiario().adicionarGlider(g);
                System.out.println("Jogador comprou o glider: " + g);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void comprarRastro(Jogador jogador, String rastro) throws ItemNaoEncontradoException {
        for (String r : rastrosDeQueda) {
            if (r.equalsIgnoreCase(rastro)) {
                jogador.getVestiario().adicionarRastro(r);
                System.out.println("Jogador comprou o rastro de queda: " + r);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }
}
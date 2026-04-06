package br.com.fortnite.cosmeticos;

import br.com.fortnite.exceptions.ItemNaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class Vestiario {
    private List<String> skins;
    private List<String> mochilas;
    private List<String> picaretas;
    private List<String> gliders;
    private List<String> rastrosDeQueda;

    // Itens equipados
    private String skinEquipada;
    private String mochilaEquipada;
    private String picaretaEquipada;
    private String gliderEquipado;
    private String rastroEquipado;

    public Vestiario() {
        skins = new ArrayList<>();
        mochilas = new ArrayList<>();
        picaretas = new ArrayList<>();
        gliders = new ArrayList<>();
        rastrosDeQueda = new ArrayList<>();
    }

    // Adicionar itens
    public void adicionarSkin(String skin) { skins.add(skin); }
    public void adicionarMochila(String mochila) { mochilas.add(mochila); }
    public void adicionarPicareta(String picareta) { picaretas.add(picareta); }
    public void adicionarGlider(String glider) { gliders.add(glider); }
    public void adicionarRastro(String rastro) { rastrosDeQueda.add(rastro); }

    // Mostrar todos os itens disponíveis no vestiário
    public void mostrarItens() {
        System.out.println("Skins: " + skins);
        System.out.println("Mochilas: " + mochilas);
        System.out.println("Picaretas: " + picaretas);
        System.out.println("Gliders: " + gliders);
        System.out.println("Rastros de Queda: " + rastrosDeQueda);
    }

    // Equipar itens
    public void equiparSkin(String skin) throws ItemNaoEncontradoException {
        for (String s : skins) {
            if (s.equalsIgnoreCase(skin)) {
                skinEquipada = s;
                System.out.println("Jogador equipou a skin: " + s);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void equiparMochila(String mochila) throws ItemNaoEncontradoException {
        for (String m : mochilas) {
            if (m.equalsIgnoreCase(mochila)) {
                mochilaEquipada = m;
                System.out.println("Jogador equipou a mochila: " + m);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void equiparPicareta(String picareta) throws ItemNaoEncontradoException {
        for (String p : picaretas) {
            if (p.equalsIgnoreCase(picareta)) {
                picaretaEquipada = p;
                System.out.println("Jogador equipou a picareta: " + p);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void equiparGlider(String glider) throws ItemNaoEncontradoException {
        for (String g : gliders) {
            if (g.equalsIgnoreCase(glider)) {
                gliderEquipado = g;
                System.out.println("Jogador equipou o glider: " + g);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    public void equiparRastro(String rastro) throws ItemNaoEncontradoException {
        for (String r : rastrosDeQueda) {
            if (r.equalsIgnoreCase(rastro)) {
                rastroEquipado = r;
                System.out.println("Jogador equipou o rastro de queda: " + r);
                return;
            }
        }
        throw new ItemNaoEncontradoException();
    }

    // Mostrar o que está equipado
    public void mostrarEquipados() {
        System.out.println("===== Itens Equipados =====");
        System.out.println("Skin: " + (skinEquipada != null ? skinEquipada : "Nenhuma"));
        System.out.println("Mochila: " + (mochilaEquipada != null ? mochilaEquipada : "Nenhuma"));
        System.out.println("Picareta: " + (picaretaEquipada != null ? picaretaEquipada : "Nenhuma"));
        System.out.println("Glider: " + (gliderEquipado != null ? gliderEquipado : "Nenhum"));
        System.out.println("Rastro de Queda: " + (rastroEquipado != null ? rastroEquipado : "Nenhum"));
    }
}
package br.com.fortnite.cosmeticos;

public class ItemLoja {
    private String nome;
    private int preco;

    public ItemLoja(String nome, int preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public int getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " - Preço: " + preco;
    }
}
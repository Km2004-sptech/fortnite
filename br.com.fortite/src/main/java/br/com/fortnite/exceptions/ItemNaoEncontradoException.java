package br.com.fortnite.exceptions;

public class ItemNaoEncontradoException extends RuntimeException {
    public ItemNaoEncontradoException() {
        super("Item não encontrado!");
    }
}

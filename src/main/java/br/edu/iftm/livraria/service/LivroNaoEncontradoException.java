package br.edu.iftm.livraria.service;

public class LivroNaoEncontradoException extends RuntimeException {
    public LivroNaoEncontradoException(Long id) {
        super("Livro com id " + id + " não encontrado.");
    }
}

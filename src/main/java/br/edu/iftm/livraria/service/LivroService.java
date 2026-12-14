package br.edu.iftm.livraria.service;

import br.edu.iftm.livraria.model.Livro;
import br.edu.iftm.livraria.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> listar(String termo) {
        if (termo == null || termo.isBlank()) {
            return repository.listarTodos();
        }
        return repository.buscarPorTermo(termo.trim());
    }

    public Livro buscarPorId(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

    public void salvar(Livro livro) {
        if (repository.existeIsbn(livro.getIsbn(), livro.getId())) {
            throw new RegraNegocioException("Já existe um livro com este ISBN.");
        }
        if (livro.getId() == null) {
            repository.inserir(livro);
        } else {
            buscarPorId(livro.getId());
            repository.atualizar(livro);
        }
    }

    public void excluir(Long id) {
        buscarPorId(id);
        repository.excluir(id);
    }
}

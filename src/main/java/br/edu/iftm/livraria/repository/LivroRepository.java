package br.edu.iftm.livraria.repository;

import br.edu.iftm.livraria.model.Livro;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class LivroRepository {

    private static final String COLUNAS =
            "id, titulo, autor, isbn, data_publicacao, preco, disponivel";

    private final JdbcTemplate jdbc;

    public LivroRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Livro> mapper = (rs, numeroLinha) -> {
        Livro livro = new Livro();
        livro.setId(rs.getLong("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));
        livro.setIsbn(rs.getString("isbn"));
        livro.setDataPublicacao(rs.getObject("data_publicacao", LocalDate.class));
        livro.setPreco(rs.getBigDecimal("preco"));
        livro.setDisponivel(rs.getBoolean("disponivel"));
        return livro;
    };

    public List<Livro> listarTodos() {
        String sql = "SELECT " + COLUNAS + " FROM livro ORDER BY titulo";
        return jdbc.query(sql, mapper);
    }

    public Optional<Livro> buscarPorId(Long id) {
        String sql = "SELECT " + COLUNAS + " FROM livro WHERE id = ?";
        return jdbc.query(sql, mapper, id).stream().findFirst();
    }

    public List<Livro> buscarPorTermo(String termo) {
        String sql = "SELECT " + COLUNAS + " FROM livro "
                   + "WHERE LOWER(titulo) LIKE ? OR LOWER(autor) LIKE ? "
                   + "ORDER BY titulo";
        String padrao = "%" + termo.toLowerCase() + "%";
        return jdbc.query(sql, mapper, padrao, padrao);
    }

    public void inserir(Livro livro) {
        String sql = "INSERT INTO livro "
                   + "(titulo, autor, isbn, data_publicacao, preco, disponivel) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        jdbc.update(sql, livro.getTitulo(), livro.getAutor(), livro.getIsbn(),
                livro.getDataPublicacao(), livro.getPreco(), livro.isDisponivel());
    }

    public int atualizar(Livro livro) {
        String sql = "UPDATE livro SET titulo = ?, autor = ?, isbn = ?, "
                   + "data_publicacao = ?, preco = ?, disponivel = ? WHERE id = ?";
        return jdbc.update(sql, livro.getTitulo(), livro.getAutor(), livro.getIsbn(),
                livro.getDataPublicacao(), livro.getPreco(), livro.isDisponivel(),
                livro.getId());
    }

    public int excluir(Long id) {
        return jdbc.update("DELETE FROM livro WHERE id = ?", id);
    }

    public boolean existeIsbn(String isbn, Long idIgnorado) {
        String sql = "SELECT COUNT(*) FROM livro WHERE isbn = ? AND id <> ?";
        Long id = (idIgnorado == null) ? 0L : idIgnorado;
        Integer total = jdbc.queryForObject(sql, Integer.class, isbn, id);
        return total != null && total > 0;
    }
}

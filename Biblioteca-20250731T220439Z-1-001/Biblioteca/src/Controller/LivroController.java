package Controller;

import Model.DAO.LivroDAO;
import Model.Livro;

import java.util.List;

public class LivroController {
    private LivroDAO LivroDAO;

    public LivroController(LivroDAO livroDAO) {
        LivroDAO = livroDAO;
    }

    public void cadastroLivro(String titulo, String genero, String autor, String ISBN)  throws Exception {

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new Exception("O ID é obrigatório.");
        }
        if (genero == null || genero.trim().isEmpty()) {
            throw new Exception("O ID é obrigatória.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new Exception("Preço é obrigatória");
        }
        if (ISBN == null || ISBN.trim().isEmpty()) {
            throw new Exception("Preço é obrigatória");
        }
        Livro livro = new Livro(titulo, genero, autor, ISBN);
        LivroDAO.setLivro(livro);
    }

    public Livro buscarLivroPorId(int id) {
        return LivroDAO.buscarPorIdLivro(id);
    }

    public void atualizarLivro(Integer livroIDParaEdicao, String titulo, String genero, String autor, String ISBN) throws Exception {
        if (titulo == null || titulo.trim().isEmpty() || genero == null || genero.trim().isEmpty() || autor == null || autor.trim().isEmpty() ||ISBN == null || ISBN.trim().isEmpty() ) {
            throw new Exception("Todos os campos do Livro são obrigatórios e devem ser válidos.");
        }
        Livro livr = new Livro(livroIDParaEdicao,titulo, genero, autor, ISBN);
        LivroDAO.atualizarLivro(livr);
    }


    public List<Livro> listarTodosLivros() {
        return LivroDAO.getLivros();
    }


    public void removerLivros(int id) {
        LivroDAO.removerLivro(id);
    }

    public List<Livro> buscarLivroPorNome(String nome) {
        return LivroDAO.buscarPorNomeLivro(nome);
    }
}

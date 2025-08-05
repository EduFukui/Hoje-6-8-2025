package Controller;

import Model.Emprestimo;
import Model.DAO.EmprestimoDAO;

import java.time.LocalDate; //para usar date
import java.util.List;

public class EmprestimoController {
    private EmprestimoDAO EmprestimoDAO;

    public EmprestimoController(EmprestimoDAO emprestimoDAO) {
        EmprestimoDAO = emprestimoDAO;
    }

    public void cadastroEmprestimo(int alunoIdAluno, int livroIdLivro, double preço)  throws Exception {

        if (String.valueOf(alunoIdAluno).trim().isEmpty()) {
            throw new Exception("O ID é obrigatório.");
        }
        if (String.valueOf(livroIdLivro).trim().isEmpty()) {
            throw new Exception("O ID é obrigatória.");
        }
        if (String.valueOf(preço).trim().isEmpty()) {
            throw new Exception("Preço é obrigatória");
        }
        Emprestimo emprestimo = new Emprestimo(alunoIdAluno, livroIdLivro, preço);
        EmprestimoDAO.setEmprestimo(emprestimo);
    }

    public Emprestimo buscarEmprestimoPorId(int id) {
        System.out.println(EmprestimoDAO.getEmprestimos());
        return EmprestimoDAO.buscarPorIdEmprestimo(id);
    }

    public void atualizarEmprestimo(int id_emprestimo, int alunoIdAluno, int livroIdLivro, double preço) throws Exception {
        if (String.valueOf(id_emprestimo).trim().isEmpty() || String.valueOf(alunoIdAluno).trim().isEmpty() || String.valueOf(livroIdLivro).trim().isEmpty()  || String.valueOf(preço).trim().isEmpty() ) {
            throw new Exception("Todos os campos do Emprestimo são obrigatórios e devem ser válidos.");
        }
        Emprestimo empres = new Emprestimo(id_emprestimo, alunoIdAluno, livroIdLivro, preço);
        EmprestimoDAO.atualizarEmprestimo(empres);
    }


    public List<Emprestimo> listarTodosEmprestimos() {
        return EmprestimoDAO.getEmprestimos();
    }


    public void removerEmprestimos(int id) {
        EmprestimoDAO.removerEmprestimo(id);
    }

// Arrumar dps
    public List<Emprestimo> buscarEmprestimoPorPreço(String nome) {
        return EmprestimoDAO.buscarPorPrecoEmprestimo(nome);
    }
}

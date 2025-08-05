package Controller;

import Model.Aluno;
import Model.DAO.AlunoDAO;

import java.util.List;

public class AlunoController {
    private AlunoDAO AlunoDAO;

    public AlunoController() {
        this.AlunoDAO = new AlunoDAO();
    }

    public void cadastroAluno(String nome, int idade, String telefone)  throws Exception {

        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("O nome do Aluno é obrigatório.");
        }
        if (String.valueOf(idade).trim().isEmpty()) {
            throw new Exception("A Idade é obrigatória.");
        }
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new Exception("Telefone é obrigatória");
        }
        if (idade < 17 || idade > 120) {
            throw new Exception("A Idade não é valida.");
        }
        // if (email = null || email.trim().empty() || email.contais('@') || email.contais('.')) { throw new Exeption}
        Aluno aluno = new Aluno(nome, idade, telefone);
        AlunoDAO.setAluno(aluno);
    }

    public Aluno buscarAlunoPorId(int id) {
        return AlunoDAO.buscarPorIdAluno(id);
    }

    public void atualizarAluno(int id , String nome, int idade, String telefone) throws Exception {
        if (nome == null || nome.trim().isEmpty() || String.valueOf(idade).trim().isEmpty() || telefone == null || telefone.trim().isEmpty()  ) {
            throw new Exception("Todos os campos do Aluno são obrigatórios e devem ser válidos.");
        }
        Aluno aluno = new Aluno(id, nome, idade, telefone);
        AlunoDAO.atualizarAluno(aluno);
    }


    public List<Aluno> listarTodosAlunos() {
        return AlunoDAO.getAlunos();
    }


    public void removerAlunos(int id) {
        AlunoDAO.removerAluno(id);
    }


    public List<Aluno> buscarAlunoPorNome(String nome) {
        return AlunoDAO.buscarPorNomeAluno(nome);
    }
}

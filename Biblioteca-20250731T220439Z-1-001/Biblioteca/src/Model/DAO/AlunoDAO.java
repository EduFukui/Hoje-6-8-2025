package Model.DAO;

import Conexao.ConexaoDB;
import Model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class AlunoDAO {

    //Create
    public static void setAluno(Aluno aluno) {
        String sql = "INSERT INTO aluno (id_aluno, nome, idade, telefone) VALUES (?, ?, ?, ?)";
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = ConexaoDB.conectar(); // Usa nosso método de conexão
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, aluno.getId());
                stmt.setString(2, aluno.getNome());
                stmt.setInt(3, aluno.getIdade());
                stmt.setString(4, aluno.getTelefone());

                int linhasAfetadas = stmt.executeUpdate(); // Executa o INSERT

                if (linhasAfetadas > 0) {
                    System.out.println("Aluno " + aluno.getNome() + " inserido no BD com sucesso!");
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir aluno no MYSQL: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao); // Usa nosso método de fechar conexão
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após inserção: " + e.getMessage());
            }
        }
    }

    //Read
    public static List<Aluno> getAlunos() {
        String sql = "SELECT ID_Aluno, nome, idade, telefone FROM aluno ORDER BY id_aluno";
        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null; // Objeto para armazenar os resultados da consulta
        List<Aluno> alunos = new ArrayList<>(); // Lista para armazenar os objetos Aluno
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                rs = stmt.executeQuery(); // Executa a consulta SELECT
                System.out.println("\n--- Alunos Cadastrados no BD ---");
                boolean encontrouAluno = false;

                while (rs.next()) { // Loop enquanto houver próximas linhas no resultado
                    encontrouAluno = true;
                    int id = rs.getInt("ID_Aluno"); // Pega o valor da coluna 'id_aluno'
                    String nome = rs.getString("nome"); // Pega o valor da coluna 'nome'
                    int idade = rs.getInt("idade");
                    String telefone = rs.getString("telefone");
                    System.out.println("ID: " + id + ", Nome: " + nome + ", Idade: " + idade + ", Telefone: " + telefone);

                    Aluno aluno = new Aluno(id, nome, idade, telefone);
                    alunos.add(aluno);
                }
                if (!encontrouAluno) {
                    System.out.println("Nenhum aluno encontrado.");
                }
                System.out.println("------------------------------------------------------\n");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar alunos no DB: " + e.getMessage());
        } finally {
            try { // Sempre fechar os recursos! Na ordem inversa de abertura.
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após consulta: " + e.getMessage());
            }
        }
        return alunos;
    }

    //Update
    public static void atualizarAluno(Aluno aluno) {
        String sql = "UPDATE aluno SET nome = ?, idade = ?, telefone = ? WHERE id_aluno = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setString(1, aluno.getNome());
                stmt.setInt(2, aluno.getIdade());
                stmt.setString(3, aluno.getTelefone());
                stmt.setInt(4, aluno.getId());
                int linhaAfetadas = stmt.executeUpdate();
                if (linhaAfetadas > 0) {
                    System.out.println("Aluno com ID " + aluno.getNome() + " atualizado com sucesso!");
                } else {
                    System.out.println("Nenhum aluno encontrado com ID " + aluno.getNome() + "para atualizar");
                }
            }
        } catch (SQLException e) {
            System.out.println("ERRO ao atualizar aluno no PostgreSQL:" + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos apos atulizacao " + e.getMessage());
            }
        }
    }

    //Delete
    public static void removerAluno(int id_aluno) {
        String sql = "DELETE FROM aluno WHERE id_aluno = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, id_aluno);

                int linhaAfetadas = stmt.executeUpdate();
                if (linhaAfetadas > 0) {
                    System.out.println("Aluno com ID " + id_aluno + " removido com sucesso!");
                } else {
                    System.out.println("Nenhum aluno encontrado com ID " + id_aluno + "para remoção");
                }
            }
        } catch (SQLException e) {
            System.out.println("ERRO ao remover aluno no MYSQL:" + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos apos atulizacao " + e.getMessage());
            }
        }
    }

    // Buscar por Nome
    public List<Aluno> buscarPorNomeAluno(String nomeBusca) {
        List<Aluno> Alunoss = new ArrayList<>();
        String sql = "SELECT ID_Aluno, Nome, Idade, Telefone FROM Aluno WHERE nome = ? ORDER BY nome";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeBusca);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Aluno Alunoos = new Aluno(
                            rs.getInt("ID_Aluno"),
                            rs.getString("Nome"),
                            rs.getInt("Idade"),
                            rs.getString("Telefone")
                    );
                    System.out.println(Alunoos.getId());
                    Alunoss.add(Alunoos);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar ALUNO por nome: " + e.getMessage());
        }
        return Alunoss;
    }

    // Buscar por ID
    public Aluno buscarPorIdAluno(int idaluno) {
        String sql = "SELECT id_aluno, nome, idade, telefone FROM aluno WHERE id_aluno = ?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idaluno);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Aluno(
                            rs.getInt("id_aluno"),
                            rs.getString("nome"),
                            rs.getInt("idade"),
                            rs.getString("telefone")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Aluno por ID: " + e.getMessage());
        }
        return null;
    }

}

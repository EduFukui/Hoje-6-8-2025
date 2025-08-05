package Model.DAO;
import Conexao.ConexaoDB;
import Model.Emprestimo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;


public class EmprestimoDAO {
    // Create
    public static void setEmprestimo(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimo (id_emprestimo, Aluno_ID_Aluno, Livro_ID_Livro, preço) VALUES (?, ?, ?, ?)";
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, emprestimo.getId_emprestimo());
                stmt.setInt(2, emprestimo.getId_aluno());
                stmt.setInt(3, emprestimo.getId_livro());
                stmt.setDouble(4, emprestimo.getPrice());

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas > 0) {
                    System.out.println("Empréstimo ID " + emprestimo.getId_emprestimo() + " inserido com sucesso!");
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir empréstimo no BD: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após inserção: " + e.getMessage());
            }
        }
    }

    // Read
    public static List<Emprestimo> getEmprestimos() {
        String sql = "SELECT ID_Emprestimo, Aluno_ID_Aluno, Livro_ID_Livro, Preço FROM emprestimo ORDER BY ID_Emprestimo";
        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Emprestimo> emprestimos = new ArrayList<>();

        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                rs = stmt.executeQuery();

                System.out.println("\n--- Empréstimos Cadastrados no BD ---");
                boolean encontrou = false;

                while (rs.next()) {
                    encontrou = true;
                    int idEmprestimo = rs.getInt("ID_Emprestimo");
                    int idAluno = rs.getInt("Aluno_ID_Aluno");
                    int idLivro = rs.getInt("Livro_ID_Livro");
                    double preco = rs.getDouble("Preço");

                    System.out.println("ID Empréstimo: " + idEmprestimo + ", ID Aluno: " + idAluno +
                            ", ID Livro: " + idLivro + ", Preço: " + preco);

                    Emprestimo emprestimo = new Emprestimo(idAluno, idLivro, preco);
                    emprestimos.add(emprestimo);
                }

                if (!encontrou) {
                    System.out.println("Nenhum empréstimo encontrado.");
                }
                System.out.println("------------------------------------------------------\n");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar empréstimos: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após consulta: " + e.getMessage());
            }
        }

        return emprestimos;
    }

    // Update
    public static void atualizarEmprestimo(Emprestimo emprestimo) {
        String sql = "UPDATE emprestimo SET id_aluno = ?, id_livro = ?, price = ? WHERE id_emprestimo = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, emprestimo.getId_aluno());
                stmt.setInt(2, emprestimo.getId_livro());
                stmt.setDouble(3, emprestimo.getPrice());
                stmt.setInt(4, emprestimo.getId_emprestimo());

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas > 0) {
                    System.out.println("Empréstimo ID " + emprestimo.getId_emprestimo() + " atualizado com sucesso!");
                } else {
                    System.out.println("Nenhum empréstimo encontrado com ID " + emprestimo.getId_emprestimo());
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar empréstimo: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após atualização: " + e.getMessage());
            }
        }
    }

    // Delete
    public static void removerEmprestimo(int idEmprestimo) {
        String sql = "DELETE FROM emprestimo WHERE id_emprestimo = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, idEmprestimo);

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas > 0) {
                    System.out.println("Empréstimo com ID " + idEmprestimo + " removido com sucesso!");
                } else {
                    System.out.println("Nenhum empréstimo encontrado com ID " + idEmprestimo);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao remover empréstimo: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após remoção: " + e.getMessage());
            }
        }
    }

    // Buscar por Preço
    public List<Emprestimo> buscarPorPrecoEmprestimo(String nomeBusca) {
        List<Emprestimo> emprestimous = new ArrayList<>();
        String sql = "SELECT ID_Emprestimo, Aluno_ID_Aluno, Livro_ID_Livro, Preço FROM emprestimo WHERE preço = ? ORDER BY preço";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nomeBusca + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Emprestimo Empre = new Emprestimo(
                    rs.getInt("ID_Emprestimo"),
                    rs.getInt("Aluno_ID_Aluno"),
                    rs.getInt("Livro_ID_Livro"),
                    rs.getDouble("Preço")
                    );
                    emprestimous.add(Empre);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Emprestimo por nome: " + e.getMessage());
        }
        return emprestimous;
    }

    // Buscar por ID
    public Emprestimo buscarPorIdEmprestimo(int idEmpre) {
        String sql = "SELECT ID_Emprestimo, Aluno_ID_Aluno, Livro_ID_Livro, Preço FROM emprestimo WHERE ID_Emprestimo = ?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEmpre);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Emprestimo(
                            rs.getInt("ID_Emprestimo"),
                            rs.getInt("Aluno_ID_Aluno"),
                            rs.getInt("Livro_ID_Livro"),
                            rs.getDouble("Preço")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Emprestimo por ID: " + e.getMessage());
        }
        return null;
    }
}

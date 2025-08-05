package Model.DAO;

import Conexao.ConexaoDB;
import Model.Livro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    //Create
    public static void setLivro(Livro livro) {
        String sql = "INSERT INTO livro (id_livro, titulo, genero, autor,isbn) VALUES (?, ?, ?, ?, ?)";
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = ConexaoDB.conectar(); // Usa nosso método de conexão
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, livro.getId_livro());
                stmt.setString(2, livro.getTitulo());
                stmt.setString(3, livro.getGenero());
                stmt.setString(4, livro.getAutor());
                stmt.setString(5, livro.getISBN());

                int linhasAfetadas = stmt.executeUpdate(); // Executa o INSERT

                if (linhasAfetadas > 0) {
                    System.out.println("Aluno " + livro.getTitulo() + " inserido no BD com sucesso!");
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
    public static List<Livro> getLivros() {
        String sql = "SELECT ID_Livro, titulo, genero, autor, isbn FROM livro ORDER BY id_livro";
        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Livro> livros = new ArrayList<>();
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                rs = stmt.executeQuery();
                System.out.println("\n--- Alunos Cadastrados no BD ---");
                boolean encontrouLivro = false;

                while (rs.next()) {
                    encontrouLivro = true;
                    int id = rs.getInt("ID_Livro");
                    String titulo = rs.getString("titulo");
                    String genero = rs.getString("genero");
                    String autor = rs.getString("autor");
                    String ISBN = rs.getString("isbn");
                    System.out.println("ID: " + id + ", Nome: " + titulo + ", Genero: " + genero + ", Autor: " + autor + ", ISBN: " + ISBN);

                    Livro livro = new Livro(titulo, genero, autor, ISBN);
                    livros.add(livro);
                }
                if (!encontrouLivro) {
                    System.out.println("Nenhum livro encontrado.");
                }
                System.out.println("------------------------------------------------------\n");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar livros no DB: " + e.getMessage());
        } finally {
            try { // Sempre fechar os recursos! Na ordem inversa de abertura.
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conexao != null) ConexaoDB.fecharConexao(conexao);
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos após consulta: " + e.getMessage());
            }
        }
        return livros;
    }

    //Update
    public static void atualizarLivro(Livro livro) {
        String sql = "UPDATE livro SET titulo = ?, genero = ?, autor = ?, isbn = ? WHERE id_livro = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setString(1, livro.getTitulo());
                stmt.setString(2, livro.getGenero());
                stmt.setString(3, livro.getAutor());
                stmt.setString(4, livro.getISBN());
                stmt.setInt(5, livro.getId_livro());
                int linhaAfetadas = stmt.executeUpdate();
                if (linhaAfetadas > 0) {
                    System.out.println("Livro com ID " + livro.getTitulo() + " atualizado com sucesso!");
                } else {
                    System.out.println("Nenhum livro encontrado com ID " + livro.getId_livro() + " para atualizar");
                }
            }
        } catch (SQLException e) {
            System.out.println("ERRO ao atualizar Livro no MYSQL:" + e.getMessage());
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
    public static void removerLivro(int id_livro) {
        String sql = "DELETE FROM livro WHERE id_livro = ?";
        Connection conexao = null;
        PreparedStatement stmt = null;
        try {
            conexao = ConexaoDB.conectar();
            if (conexao != null) {
                stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, id_livro);

                int linhaAfetadas = stmt.executeUpdate();
                if (linhaAfetadas > 0) {
                    System.out.println("Livro com ID " + id_livro + " removido com sucesso!");
                } else {
                    System.out.println("Nenhum livro encontrado com ID " + id_livro + "para remoção");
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
    public List<Livro> buscarPorNomeLivro(String nomeBusca) {
        List<Livro> livrus = new ArrayList<>();
        String sql = "SELECT ID_Livro, titulo, genero, autor, isbn FROM livro WHERE titulo = ? ORDER BY titulo";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nomeBusca + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Livro Liv = new Livro(
                    rs.getInt("ID_Livro"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("autor"),
                    rs.getString("isbn")
                    );
                    livrus.add(Liv);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Livro por nome: " + e.getMessage());
        }
        return livrus;
    }

    // Buscar por ID
    public Livro buscarPorIdLivro(int idLiv) {
        String sql = "SELECT ID_Livro, titulo, genero, autor, isbn FROM livro WHERE ID_Livro = ?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idLiv);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Livro(
                            rs.getInt("ID_Livro"),
                            rs.getString("titulo"),
                            rs.getString("genero"),
                            rs.getString("autor"),
                            rs.getString("isbn")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Livro por ID: " + e.getMessage());
        }
        return null;
    }
}

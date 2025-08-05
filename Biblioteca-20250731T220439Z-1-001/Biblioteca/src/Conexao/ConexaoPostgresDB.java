package Conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConexaoPostgresDB {
    //Variaveis de conexao
    private static final String URL = "jdbc:postgresql://localhost:5432/biblioteca";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "root";

    public static Connection conectar() {
        Connection conexao = null;

        try {

            conexao = DriverManager.getConnection(URL,DB_USER,DB_PASSWORD);
            System.out.println("Conectado ao Banco");

        } catch (SQLException error) {//Capturar a excessao
            System.out.println(error.getMessage());
        }
        return conexao;
    }

    public static void fecharConexao(Connection conexao) {
        if (conexao != null) {
            try {
                conexao.close();
                System.out.println("Conexao com o bd fechado!");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexao com o bd");
            }
        }
    }

}

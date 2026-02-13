package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conecta_DB {

    // Dados da conexão 
    private static final String URL = "jdbc:mysql://localhost:3307/banco_central";
    private static final String USUARIO = "root"; // usuário do MySQL
    private static final String SENHA = "";   // senha do MySQL
    private static Connection conexao = null;

    // Método para conectar ao banco
    public static Connection conectar() {
        try {
            // Carrega o driver mais recente
            Class.forName("com.mysql.jdbc.Driver");
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("✅ Conexão estabelecida com sucesso!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver JDBC não encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar ao banco: " + e.getMessage());
        }
        return conexao;
    }

    // Método para desconectar
    public static void desconectar() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("🔒 Conexão encerrada com sucesso.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Erro ao desconectar: " + e.getMessage());
        }
    }
}

package pctView;
import java.sql.Connection;
import java.sql.DriverManager;
public class ConexaoSQLite {
    public static Connection conectar(){
        Connection conexao = null;
        try {
            String url = "jdbc:sqlite:banco_sistema_final_pa.db";
            conexao = DriverManager.getConnection(url);
        } catch (Exception e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
        return conexao;
    }
}

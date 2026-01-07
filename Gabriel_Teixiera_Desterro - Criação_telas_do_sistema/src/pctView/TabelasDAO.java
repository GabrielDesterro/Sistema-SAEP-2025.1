package pctView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TabelasDAO {
    public void criarTabelaUsuario() {
        String sql = "create table if not exists tb_usuario ("
                + "id_usuario integer primary key autoincrement, "
                + "nome_usuario text not null, "
                + "email_usuario text not null);";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void criarTabelaTarefa() {
        String sql = "create table if not exists tb_tarefa ("
                + "id_tarefa integer primary key autoincrement, "
                + "descricao_tarefa text not null, "
                + "nome_setor text not null, "
                + "prioridade text not null, "
                + "data_cadastro date not null, "
                + "status text not null, "
                + "id_usuario integer not null, "
                + "FOREIGN KEY (id_usuario) REFERENCES tb_usuario(id_usuario));";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void inserirUsuario(Usuario usuario) {
        String sql = "insert into tb_usuario(nome_usuario, email_usuario) "
                + "values ((?), (?));";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) //OBSERVAR
        {
            ps.setString(1, usuario.getNome_usuario());
            ps.setString(2, usuario.getEmail_usuario());
            ps.executeUpdate();
            
            // A instrução getInt(1) pega a variável do tipo inteiro da coluna 1.
            int id = ps.getGeneratedKeys().getInt(1); //OBSERVAR
            usuario.setId_usuario(id);
        } catch (SQLException e) {
            e.printStackTrace(); //Mostra detalhes do erro no console.
        }
    }
    
    public void inserirTarefa(Tarefa tarefa) {
        String sql = "insert into tb_tarefa (descricao_tarefa, nome_setor, "
                + "prioridade, data_cadastro, status, id_usuario) "
                + "values ((?),(?),(?),(?),(?),(?));";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            ps.setString(1, tarefa.getDescricao_tarefa());
            ps.setString(2, tarefa.getNome_setor());
            ps.setString(3, tarefa.getPrioridade());
            
            java.util.Date dataUtil = tarefa.getData_cadastro();
            java.sql.Date dataSql;
            dataSql = new java.sql.Date(dataUtil.getTime());
            
            ps.setDate(4, dataSql);
            ps.setString(5, tarefa.getStatus());
            ps.setInt(6, tarefa.getFk_id_usuario());
            
            ps.executeUpdate();
            
            int id = ps.getGeneratedKeys().getInt(1);
            tarefa.setId_tarefa(id);
        } catch (SQLException e) {
            e.printStackTrace(); //Mostra detalhes do erro no console.
        }
    }
    
    public void atualizarTarefa(Tarefa tarefa){
        String sql = "update tb_tarefa "
                + "set descricao_tarefa = ? ,"
                + "nome_setor = ? ,"
                + "prioridade = ? ,"
                + "id_usuario = ? "
                + "where id_tarefa = ?;";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, tarefa.getDescricao_tarefa());
            ps.setString(2, tarefa.getNome_setor());
            ps.setString(3, tarefa.getPrioridade());
            ps.setInt(4, tarefa.getFk_id_usuario());
            ps.setInt(5, tarefa.getId_tarefa());
            ps.executeUpdate();
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
        
    public void alterarStatusTarefa(Tarefa tarefa){
        String sql = "update tb_tarefa "
                + "set status = ? "
                + "where id_tarefa = ?;";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, tarefa.getStatus());
            ps.setInt(2, tarefa.getId_tarefa());
            ps.executeUpdate();
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
    
    public void excluirTarefa(Tarefa tarefa){
        String sql = "DELETE FROM tb_tarefa "
                + "WHERE id_tarefa = ?";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setInt(1, tarefa.getId_tarefa());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Tarefa> listarTarefa() {
        List<Tarefa> listaTarefa = new ArrayList<>();
        String sql = "SELECT * FROM tb_tarefa";
        
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            while (rs.next()) {
                listaTarefa.add(new Tarefa(
                        rs.getInt("id_tarefa"),
                        rs.getInt("id_usuario"),
                        rs.getString("descricao_tarefa"),
                        rs.getString("nome_setor"),
                        rs.getString("prioridade"),
                        rs.getDate("data_cadastro"), 
                        rs.getString("status")));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return listaTarefa;
    }
    
    public List<Usuario> listarUsuario() {
        List<Usuario> listaUsuario = new ArrayList<>();
        String sql = "SELECT id_usuario, nome_usuario FROM tb_usuario";
        
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            while (rs.next()) {
                listaUsuario.add(new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nome_usuario")));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return listaUsuario;
    }
    
    public String buscarNomeUsuario(int id) {
        String sql = "SELECT nome_usuario FROM tb_usuario WHERE id_usuario = ?";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql))
            {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) 
                {
                if(rs.next()) {
                    return rs.getString("nome_usuario");
                } else {
                    return null;
                }
                }
            } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public int buscarIdUsuario(String nome) {
        String sql = "SELECT id_usuario FROM tb_usuario WHERE nome_usuario = ? ;";
        try (Connection conn = ConexaoSQLite.conectar();
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery())
            {
                if(rs.next()) {
                    return rs.getInt("id_usuario");
                } else {
                    return 0;
                }
                
            } 
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public boolean validarEmail(String email){
        return email.matches("^[A-Za-z0-9_.-]+@[A-Za-z0-9.-]+.com$");
    }
}

package pctView;

import java.util.Date;

public class Tarefa {
    int id_tarefa;
    int fk_id_usuario;
    String descricao_tarefa;
    String nome_setor;
    String prioridade;
    Date data_cadastro;
    String status;

    public Tarefa() {}

    public Tarefa(int id_tarefa, int fk_id_usuario, String descricao_tarefa, String nome_setor, String prioridade, Date data_cadastro, String status) {
        this.id_tarefa = id_tarefa;
        this.fk_id_usuario = fk_id_usuario;
        this.descricao_tarefa = descricao_tarefa;
        this.nome_setor = nome_setor;
        this.prioridade = prioridade;
        this.data_cadastro = data_cadastro;
        this.status = status;
    }
    
    public Tarefa(int fk_id_usuario, String descricao_tarefa, String nome_setor, String prioridade, Date data_cadastro, String status) {
        this.fk_id_usuario = fk_id_usuario;
        this.descricao_tarefa = descricao_tarefa;
        this.nome_setor = nome_setor;
        this.prioridade = prioridade;
        this.data_cadastro = data_cadastro;
        this.status = status;
    }
    
    public int getId_tarefa() {
        return id_tarefa;
    }

    public void setId_tarefa(int id_tarefa) {
        this.id_tarefa = id_tarefa;
    }

    public int getFk_id_usuario() {
        return fk_id_usuario;
    }

    public void setFk_id_usuario(int fk_id_usuario) {
        this.fk_id_usuario = fk_id_usuario;
    }

    public String getDescricao_tarefa() {
        return descricao_tarefa;
    }

    public void setDescricao_tarefa(String descricao_tarefa) {
        this.descricao_tarefa = descricao_tarefa;
    }

    public String getNome_setor() {
        return nome_setor;
    }

    public void setNome_setor(String nome_setor) {
        this.nome_setor = nome_setor;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public Date getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(Date data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

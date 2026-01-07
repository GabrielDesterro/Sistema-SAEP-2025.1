jdbc:sqlite:banco_sistema_final_pa.db;

create table if not exists tb_usuario (
id_usuario integer primary key autoincrement, 
nome_usuario text not null, 
email_usuario text not null);

create table if not exists tb_tarefa (
id_tarefa integer primary key autoincrement, 
descricao_tarefa text not null, 
nome_setor text not null, 
prioridade text not null, 
data_cadastro date not null, 
status text not null, 
id_usuario integer not null, 
FOREIGN KEY (id_usuario) REFERENCES tb_usuario(id_usuario));
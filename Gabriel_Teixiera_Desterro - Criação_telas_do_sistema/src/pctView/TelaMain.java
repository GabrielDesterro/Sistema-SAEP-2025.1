package pctView;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Date;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class TelaMain extends javax.swing.JFrame {
    public TelaMain() {
        initComponents(); // Inicializa todos os compomentes da interface grafica.
        dao.criarTabelaUsuario(); // Cria a tabela usuario no banco de dados(se ela não existir).
        dao.criarTabelaTarefa(); // Cria a tabela tarefa no banco de dados(se ela não existir).
        // Exibe o painel cardTarefas como tela inicial.
        CardLayout cardTarefas = (CardLayout) jPanelActions.getLayout(); 
        cardTarefas.show(jPanelActions, "cardTarefas");
        carregarTarefas(); // Atualiza o painel cardTarefas.
    }
    
    // Instância das classes que serão usadas
    private TabelasDAO dao = new TabelasDAO();
    private Tarefa tarefa = new Tarefa();
    private Usuario usuario = new Usuario();
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelHeader = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jPanelOptions = new javax.swing.JPanel();
        lblCadastroUsuarios = new javax.swing.JLabel();
        lblCadastroTarefas = new javax.swing.JLabel();
        lblGerenciarTarefas = new javax.swing.JLabel();
        jPanelActions = new javax.swing.JPanel();
        jPanelCardCadastroUsuario = new javax.swing.JPanel();
        jPanelTituloCadastroUsuario = new javax.swing.JPanel();
        lblTopicoCadastroUsuario = new javax.swing.JLabel();
        jPanelFormCadastroUsuario = new javax.swing.JPanel();
        jPanelDadosUsuario = new javax.swing.JPanel();
        lblNomeUsuario = new javax.swing.JLabel();
        txtNomeUsuario = new javax.swing.JTextField();
        lblEmailUsuario = new javax.swing.JLabel();
        txtEmailUsuario = new javax.swing.JTextField();
        jPanelBotaoCadastrarUsuario = new javax.swing.JPanel();
        btnCadastrarUsuario = new javax.swing.JButton();
        jPanelCardCadastroTarefa = new javax.swing.JPanel();
        jPanelTituloCadastroTarefas = new javax.swing.JPanel();
        lblTopicoCadastroTarefas = new javax.swing.JLabel();
        jPanelFormCadastroTarefa = new javax.swing.JPanel();
        jPanelDescricaoTarefa = new javax.swing.JPanel();
        lblDescricao = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JTextField();
        lblSetor = new javax.swing.JLabel();
        txtSetor = new javax.swing.JTextField();
        jPanelSetorTarefa = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        cbUsuario = new javax.swing.JComboBox<>();
        lblPrioridade = new javax.swing.JLabel();
        cbPrioridade = new javax.swing.JComboBox<>();
        jPanelButtons = new javax.swing.JPanel();
        jPanelBotaoCadastrar = new javax.swing.JPanel();
        btnCadastrarTarefa = new javax.swing.JButton();
        jPanelBotaoAtualizar = new javax.swing.JPanel();
        btnAtualizarTarefa = new javax.swing.JButton();
        jPanelCardTarefas = new javax.swing.JPanel();
        jPanelTituloTarefas = new javax.swing.JPanel();
        lblTituloTarefa = new javax.swing.JLabel();
        jPanelTarefaFazer = new javax.swing.JPanel();
        jScrollPaneAFazer = new javax.swing.JScrollPane();
        jPanelCardAFazer = new javax.swing.JPanel();
        jPanelTarefaFazendo = new javax.swing.JPanel();
        jScrollPaneFazendo = new javax.swing.JScrollPane();
        jPanelCardFazendo = new javax.swing.JPanel();
        jPanelTarefaPronta = new javax.swing.JPanel();
        jScrollPanePronto = new javax.swing.JScrollPane();
        jPanelCardPronto = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanelHeader.setBackground(new java.awt.Color(0, 86, 179));
        jPanelHeader.setPreferredSize(new java.awt.Dimension(800, 80));
        jPanelHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTitulo.setText("Gerenciamento de Tarefas");
        lblTitulo.setPreferredSize(new java.awt.Dimension(290, 32));
        jPanelHeader.add(lblTitulo, java.awt.BorderLayout.LINE_START);

        jPanelOptions.setBackground(new java.awt.Color(0, 86, 179));
        jPanelOptions.setPreferredSize(new java.awt.Dimension(430, 80));
        jPanelOptions.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 15, 30));

        lblCadastroUsuarios.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCadastroUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        lblCadastroUsuarios.setText("Cadastro de Usuários");
        lblCadastroUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCadastroUsuariosMouseClicked(evt);
            }
        });
        jPanelOptions.add(lblCadastroUsuarios);

        lblCadastroTarefas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCadastroTarefas.setForeground(new java.awt.Color(255, 255, 255));
        lblCadastroTarefas.setText("Cadastro de Tarefas");
        lblCadastroTarefas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCadastroTarefasMouseClicked(evt);
            }
        });
        jPanelOptions.add(lblCadastroTarefas);

        lblGerenciarTarefas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGerenciarTarefas.setForeground(new java.awt.Color(255, 255, 255));
        lblGerenciarTarefas.setText("Gerenciar Tarefas");
        lblGerenciarTarefas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblGerenciarTarefasMouseClicked(evt);
            }
        });
        jPanelOptions.add(lblGerenciarTarefas);

        jPanelHeader.add(jPanelOptions, java.awt.BorderLayout.LINE_END);

        getContentPane().add(jPanelHeader, java.awt.BorderLayout.PAGE_START);

        jPanelActions.setBackground(new java.awt.Color(255, 255, 255));
        jPanelActions.setLayout(new java.awt.CardLayout());

        jPanelCardCadastroUsuario.setBackground(new java.awt.Color(255, 255, 255));
        jPanelCardCadastroUsuario.setLayout(new java.awt.BorderLayout());

        jPanelTituloCadastroUsuario.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTituloCadastroUsuario.setPreferredSize(new java.awt.Dimension(100, 30));
        jPanelTituloCadastroUsuario.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblTopicoCadastroUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTopicoCadastroUsuario.setText("Cadastro de Usuários");
        jPanelTituloCadastroUsuario.add(lblTopicoCadastroUsuario);

        jPanelCardCadastroUsuario.add(jPanelTituloCadastroUsuario, java.awt.BorderLayout.PAGE_START);

        jPanelFormCadastroUsuario.setPreferredSize(new java.awt.Dimension(220, 390));
        jPanelFormCadastroUsuario.setLayout(new java.awt.BorderLayout());

        jPanelDadosUsuario.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDadosUsuario.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 10, 10));
        jPanelDadosUsuario.setPreferredSize(new java.awt.Dimension(220, 150));
        jPanelDadosUsuario.setLayout(new java.awt.GridLayout(4, 1));

        lblNomeUsuario.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblNomeUsuario.setText("Nome:");
        jPanelDadosUsuario.add(lblNomeUsuario);

        txtNomeUsuario.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jPanelDadosUsuario.add(txtNomeUsuario);

        lblEmailUsuario.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblEmailUsuario.setText("Email:");
        jPanelDadosUsuario.add(lblEmailUsuario);

        txtEmailUsuario.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jPanelDadosUsuario.add(txtEmailUsuario);

        jPanelFormCadastroUsuario.add(jPanelDadosUsuario, java.awt.BorderLayout.PAGE_START);

        jPanelBotaoCadastrarUsuario.setBackground(new java.awt.Color(255, 255, 255));
        jPanelBotaoCadastrarUsuario.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 210, 100));
        jPanelBotaoCadastrarUsuario.setLayout(new java.awt.GridLayout(1, 0));

        btnCadastrarUsuario.setBackground(new java.awt.Color(0, 86, 179));
        btnCadastrarUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCadastrarUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrarUsuario.setText("Cadastrar");
        btnCadastrarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarUsuarioActionPerformed(evt);
            }
        });
        jPanelBotaoCadastrarUsuario.add(btnCadastrarUsuario);

        jPanelFormCadastroUsuario.add(jPanelBotaoCadastrarUsuario, java.awt.BorderLayout.CENTER);

        jPanelCardCadastroUsuario.add(jPanelFormCadastroUsuario, java.awt.BorderLayout.LINE_START);

        jPanelActions.add(jPanelCardCadastroUsuario, "cardCadastroUsuario");

        jPanelCardCadastroTarefa.setBackground(new java.awt.Color(255, 255, 255));
        jPanelCardCadastroTarefa.setLayout(new java.awt.BorderLayout());

        jPanelTituloCadastroTarefas.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTituloCadastroTarefas.setPreferredSize(new java.awt.Dimension(100, 30));
        jPanelTituloCadastroTarefas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblTopicoCadastroTarefas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTopicoCadastroTarefas.setText("Cadastro de Tarefas ");
        jPanelTituloCadastroTarefas.add(lblTopicoCadastroTarefas);

        jPanelCardCadastroTarefa.add(jPanelTituloCadastroTarefas, java.awt.BorderLayout.PAGE_START);

        jPanelFormCadastroTarefa.setBackground(new java.awt.Color(255, 255, 255));
        jPanelFormCadastroTarefa.setPreferredSize(new java.awt.Dimension(220, 390));
        jPanelFormCadastroTarefa.setLayout(new java.awt.BorderLayout());

        jPanelDescricaoTarefa.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDescricaoTarefa.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 0, 10));
        jPanelDescricaoTarefa.setPreferredSize(new java.awt.Dimension(220, 150));
        jPanelDescricaoTarefa.setLayout(new java.awt.GridLayout(4, 1));

        lblDescricao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDescricao.setText("Descrição:");
        jPanelDescricaoTarefa.add(lblDescricao);

        txtDescricao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanelDescricaoTarefa.add(txtDescricao);

        lblSetor.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblSetor.setText("Setor:");
        jPanelDescricaoTarefa.add(lblSetor);

        txtSetor.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanelDescricaoTarefa.add(txtSetor);

        jPanelFormCadastroTarefa.add(jPanelDescricaoTarefa, java.awt.BorderLayout.PAGE_START);

        jPanelSetorTarefa.setBackground(new java.awt.Color(255, 255, 255));
        jPanelSetorTarefa.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 20, 80));
        jPanelSetorTarefa.setPreferredSize(new java.awt.Dimension(101, 206));
        jPanelSetorTarefa.setLayout(new java.awt.GridLayout(4, 1));

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblUsuario.setText("Usuario");
        jPanelSetorTarefa.add(lblUsuario);

        cbUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanelSetorTarefa.add(cbUsuario);

        lblPrioridade.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPrioridade.setText("Prioridade");
        jPanelSetorTarefa.add(lblPrioridade);

        cbPrioridade.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanelSetorTarefa.add(cbPrioridade);

        jPanelFormCadastroTarefa.add(jPanelSetorTarefa, java.awt.BorderLayout.CENTER);

        jPanelButtons.setBackground(new java.awt.Color(255, 255, 255));
        jPanelButtons.setPreferredSize(new java.awt.Dimension(100, 95));
        jPanelButtons.setLayout(new java.awt.CardLayout());

        jPanelBotaoCadastrar.setBackground(new java.awt.Color(255, 255, 255));
        jPanelBotaoCadastrar.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 60, 80));
        jPanelBotaoCadastrar.setLayout(new java.awt.GridLayout(1, 0));

        btnCadastrarTarefa.setBackground(new java.awt.Color(0, 86, 179));
        btnCadastrarTarefa.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCadastrarTarefa.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrarTarefa.setText("Cadastrar");
        btnCadastrarTarefa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarTarefaActionPerformed(evt);
            }
        });
        jPanelBotaoCadastrar.add(btnCadastrarTarefa);

        jPanelButtons.add(jPanelBotaoCadastrar, "card2");

        jPanelBotaoAtualizar.setBackground(new java.awt.Color(255, 255, 255));
        jPanelBotaoAtualizar.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 60, 80));
        jPanelBotaoAtualizar.setLayout(new java.awt.GridLayout(1, 0));

        btnAtualizarTarefa.setBackground(new java.awt.Color(0, 86, 179));
        btnAtualizarTarefa.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAtualizarTarefa.setForeground(new java.awt.Color(255, 255, 255));
        btnAtualizarTarefa.setText("Cadastrar");
        btnAtualizarTarefa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarTarefaActionPerformed(evt);
            }
        });
        jPanelBotaoAtualizar.add(btnAtualizarTarefa);

        jPanelButtons.add(jPanelBotaoAtualizar, "card3");

        jPanelFormCadastroTarefa.add(jPanelButtons, java.awt.BorderLayout.PAGE_END);

        jPanelCardCadastroTarefa.add(jPanelFormCadastroTarefa, java.awt.BorderLayout.LINE_START);

        jPanelActions.add(jPanelCardCadastroTarefa, "cardCadastroTarefa");

        jPanelCardTarefas.setBackground(new java.awt.Color(255, 255, 255));
        jPanelCardTarefas.setPreferredSize(new java.awt.Dimension(800, 389));
        jPanelCardTarefas.setLayout(new java.awt.BorderLayout());

        jPanelTituloTarefas.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTituloTarefas.setPreferredSize(new java.awt.Dimension(10, 30));
        jPanelTituloTarefas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblTituloTarefa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTituloTarefa.setText("Tarefas");
        jPanelTituloTarefas.add(lblTituloTarefa);

        jPanelCardTarefas.add(jPanelTituloTarefas, java.awt.BorderLayout.PAGE_START);

        jPanelTarefaFazer.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTarefaFazer.setPreferredSize(new java.awt.Dimension(266, 390));
        jPanelTarefaFazer.setLayout(new javax.swing.BoxLayout(jPanelTarefaFazer, javax.swing.BoxLayout.Y_AXIS));

        jScrollPaneAFazer.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "A Fazer", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 16))); // NOI18N

        jPanelCardAFazer.setLayout(new javax.swing.BoxLayout(jPanelCardAFazer, javax.swing.BoxLayout.Y_AXIS));
        jScrollPaneAFazer.setViewportView(jPanelCardAFazer);

        jPanelTarefaFazer.add(jScrollPaneAFazer);

        jPanelCardTarefas.add(jPanelTarefaFazer, java.awt.BorderLayout.LINE_START);

        jPanelTarefaFazendo.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTarefaFazendo.setLayout(new javax.swing.BoxLayout(jPanelTarefaFazendo, javax.swing.BoxLayout.Y_AXIS));

        jScrollPaneFazendo.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Fazendo", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 16))); // NOI18N

        jPanelCardFazendo.setLayout(new javax.swing.BoxLayout(jPanelCardFazendo, javax.swing.BoxLayout.Y_AXIS));
        jScrollPaneFazendo.setViewportView(jPanelCardFazendo);

        jPanelTarefaFazendo.add(jScrollPaneFazendo);

        jPanelCardTarefas.add(jPanelTarefaFazendo, java.awt.BorderLayout.CENTER);

        jPanelTarefaPronta.setBackground(new java.awt.Color(255, 255, 255));
        jPanelTarefaPronta.setPreferredSize(new java.awt.Dimension(266, 390));
        jPanelTarefaPronta.setLayout(new javax.swing.BoxLayout(jPanelTarefaPronta, javax.swing.BoxLayout.Y_AXIS));

        jScrollPanePronto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Pronto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 16))); // NOI18N

        jPanelCardPronto.setLayout(new javax.swing.BoxLayout(jPanelCardPronto, javax.swing.BoxLayout.Y_AXIS));
        jScrollPanePronto.setViewportView(jPanelCardPronto);

        jPanelTarefaPronta.add(jScrollPanePronto);

        jPanelCardTarefas.add(jPanelTarefaPronta, java.awt.BorderLayout.LINE_END);

        jPanelActions.add(jPanelCardTarefas, "cardTarefas");

        getContentPane().add(jPanelActions, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    // Bloco de código a executar quando clicar no label lblCadastroUsuario
    private void lblCadastroUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCadastroUsuariosMouseClicked
        //Mostra o cardCadastro e oculta os outros 
        CardLayout cardCadastroUsuario = (CardLayout) jPanelActions.getLayout();
        cardCadastroUsuario.show(jPanelActions, "cardCadastroUsuario"); 
        // Limpa o campo para iniciar vazio para novo cadastro
        txtNomeUsuario.setText(""); 
        txtEmailUsuario.setText("");
    }//GEN-LAST:event_lblCadastroUsuariosMouseClicked
    
    // Bloco de código a executar quando clicar no label lblCadastroTarefas
    private void lblCadastroTarefasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCadastroTarefasMouseClicked
        // Metodo para mostrar o cardCadastroTarefa
        CardLayout cardCadastroTarefa = (CardLayout) jPanelActions.getLayout(); 
        cardCadastroTarefa.show(jPanelActions, "cardCadastroTarefa");
        
        jPanelBotaoCadastrar.setVisible(true); // Deixa visivel o botão cadastrar 
        jPanelBotaoAtualizar.setVisible(false); // Esconde o botão atualizar enquanto esta cadastrando
        
        // Limpa os campos de texto para iniciar vazio
        txtDescricao.setText(""); 
        txtSetor.setText("");
        
        cbUsuario.removeAllItems(); //Remover itens anteriores do combox
        List<Usuario> usuarios = dao.listarUsuario(); //Busca os ususarios cadastrados
        for (Usuario u : usuarios) {
            cbUsuario.addItem(u); // Adiciona cada usuario ao Combo Box
        }
        
        cbPrioridade.removeAllItems(); // Remove os itens 
        cbPrioridade.addItem("Baixa");
        cbPrioridade.addItem("Média"); //Adiciona as opções de prioridade.
        cbPrioridade.addItem("Alta");
    }//GEN-LAST:event_lblCadastroTarefasMouseClicked

    // Bloco de código a executar quando clicar no label lblGerenciarTarefas
    private void lblGerenciarTarefasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGerenciarTarefasMouseClicked
        CardLayout cardTarefas = (CardLayout) jPanelActions.getLayout();
        cardTarefas.show(jPanelActions, "cardTarefas"); // Mostra o painel com todas as tarefas cadastradas
        carregarTarefas(); // Mantem a lista atualizada com inclusões, edições e exclusões
    }//GEN-LAST:event_lblGerenciarTarefasMouseClicked

    // Bloco de código a executar quando clicar no botão btnCadastrarUsuario
    private void btnCadastrarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarUsuarioActionPerformed
        //Pega o texto dos campos
        String nome = txtNomeUsuario.getText(); 
        String email = txtEmailUsuario.getText();
        boolean emailValido = dao.validarEmail(email);
        
        // Verifica se os campos estão vazios
        if(nome.isEmpty()){ 
            JOptionPane.showMessageDialog(this, "Preencha o nome.");
            return; 
        } else if(email.isEmpty()){
            JOptionPane.showMessageDialog(this, "Preencha o Email.");
            return;
        }else if(!emailValido){
            JOptionPane.showMessageDialog(this, "Digite um email válido!");
          return;  
        } else {
            usuario.setNome_usuario(nome); // Setar o nome no campo
            usuario.setEmail_usuario(email);
            dao.inserirUsuario(usuario); // Chama o metodo dao para inserir no banco 
            JOptionPane.showMessageDialog(this, "Cadastro concluído com sucesso!");
            txtNomeUsuario.setText(""); // Deixa o campo limpo
            txtEmailUsuario.setText("");
        }
    }//GEN-LAST:event_btnCadastrarUsuarioActionPerformed
    
    // Bloco de código a executar quando clicar no botão btnCadastrarTarefa
    private void btnCadastrarTarefaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarTarefaActionPerformed
        String descricao = txtDescricao.getText();
        String setor = txtSetor.getText();
        
        String nomeUsuario = cbUsuario.getSelectedItem().toString();
        int idUsuario = dao.buscarIdUsuario(nomeUsuario);
        
        String prioridade = cbPrioridade.getSelectedItem().toString();
        
        // Define data de cadastro e Status 
        Date dataCadastro = new Date(); 
        String status = "A Fazer";
        
        // Verifica se os campos estão vazios
        if(descricao.isEmpty()){ 
            JOptionPane.showMessageDialog(this, "Preencha todos os campos antes de cadastrar!");
            return;
        } else if (setor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos antes de cadastrar!");
            return;   
        }else {
            tarefa.setDescricao_tarefa(descricao);
            tarefa.setNome_setor(setor);
            tarefa.setFk_id_usuario(idUsuario);
            tarefa.setPrioridade(prioridade);
            tarefa.setStatus(status); 
            tarefa.setData_cadastro(dataCadastro); 
            dao.inserirTarefa(tarefa);
            JOptionPane.showMessageDialog(this, "Tarefa cadastrada com sucesso!");
            txtDescricao.setText("");
            txtSetor.setText("");
        }
    }//GEN-LAST:event_btnCadastrarTarefaActionPerformed

    // Bloco de código a executar quando clicar no botão btnAtualizarTarefa
    private void btnAtualizarTarefaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarTarefaActionPerformed
        String descricao = txtDescricao.getText(); 
        String setor = txtSetor.getText();
        String nomeUsuario = cbUsuario.getSelectedItem().toString(); //Obtém o usuario selecionado no Combo Box e converte para string
        int idUsuario = dao.buscarIdUsuario(nomeUsuario); //Busca o usuario através do nome
        String prioridade = cbPrioridade.getSelectedItem().toString(); // Obtem a prioridade selecionada
        int id = tarefa.getId_tarefa(); // Busca a tarefa considerando seus atributos
        
        if(descricao.isEmpty()){ // Verifica se os campos estão vazios
            JOptionPane.showMessageDialog(this, "Preencha todos os campos antes de Atualizar!");
            return;
        } else if (setor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos antes de Atualizar!");
            return;
        } else {
            tarefa.setDescricao_tarefa(descricao); 
            tarefa.setNome_setor(setor);
            tarefa.setFk_id_usuario(idUsuario);
            tarefa.setPrioridade(prioridade);
            tarefa.setId_tarefa(id);
            dao.atualizarTarefa(tarefa); // Executa o metodo editar no banco de dados
            JOptionPane.showMessageDialog(this, "Tarefa Atualizada com sucesso!");
            // Limpa os campos
            txtDescricao.setText("");
            txtSetor.setText(""); 
        }
    }//GEN-LAST:event_btnAtualizarTarefaActionPerformed

    // Método que cria visualmente um “card” com os dados de uma tarefa
    private JPanel criarCardTarefa(Tarefa tarefa) {

        // Painel principal do card
        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createTitledBorder(""));
        card.setLayout(new GridLayout(4, 1, 0, 0));
        card.setMaximumSize(new Dimension(250, 150));
        
        int idUsuario = tarefa.getFk_id_usuario(); // Obter o id do usuário vinculado a tarefa
        String nomeUsuario = dao.buscarNomeUsuario(idUsuario); // Busca o nome do usuário
        
        // Adiciona as informações estáticas no card na formatação necessrária
        card.add(new JLabel("<html><b>Descrição:</b> " + tarefa.getDescricao_tarefa() 
                + "<br><b>Setor: </b>" + tarefa.getNome_setor() + "</html>"));
        card.add(new JLabel("<html><b>Prioridade: </b>" + tarefa.getPrioridade() 
                + "<br><b>Vinculado a: </b>" + nomeUsuario + "</html>"));
        
        // Painel para botões Editar/Excluir
        JPanel panelBotoesEditarExcluir = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // Botão Editar
        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(evento -> editarTarefa(tarefa));
        btnEditar.setBackground(new Color(0, 86, 179));
        btnEditar.setForeground(Color.WHITE);
        panelBotoesEditarExcluir.add(btnEditar);
        
        // Botão Excluir
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.addActionListener(evento -> excluirTarefa(tarefa));
        btnExcluir.setBackground(new Color(0, 86, 179));
        btnExcluir.setForeground(Color.WHITE);
        panelBotoesEditarExcluir.add(btnExcluir);
        
        // Adiciona os botões ao card
        card.add(panelBotoesEditarExcluir);

        // ComboBox para alterar status
        JComboBox<String> cbStatus = new JComboBox<>(
                new String[]{"A Fazer", "Fazendo", "Pronto"});
        cbStatus.setSelectedItem(tarefa.getStatus());
        
        // Botão Alterar
        JButton btnAlterarStatus = new JButton("Alterar");
        btnAlterarStatus.addActionListener(evento -> { tarefa.setStatus
            (cbStatus.getSelectedItem().toString());
            dao.alterarStatusTarefa(tarefa);  // Atualiza no banco
            carregarTarefas();           // Atualiza o painel cardTarefas
        });
        btnAlterarStatus.setBackground(new Color(0, 86, 179));
        btnAlterarStatus.setForeground(Color.WHITE);

        JPanel painelStatus = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelStatus.add(cbStatus);
        painelStatus.add(btnAlterarStatus);

        card.add(painelStatus);

        return card;
    }

    // Método que limpa e preenche novamente os painéis A Fazer, Fazendo e Pronto
    private void carregarTarefas() {
        
        // limpa os painéis
        jPanelCardAFazer.removeAll();
        jPanelCardFazendo.removeAll();
        jPanelCardPronto.removeAll();

        // busca tarefas no banco
        List<Tarefa> tarefas = dao.listarTarefa();

        for (Tarefa tesk : tarefas) {

            JPanel card = criarCardTarefa(tesk);

            // coloca o card no painel certo
            switch (tesk.getStatus()) {
                case "A Fazer":
                    jPanelCardAFazer.add(card);
                    break;

                case "Fazendo":
                    jPanelCardFazendo.add(card);
                    break;

                case "Pronto":
                    jPanelCardPronto.add(card);
                    break;
            }
        }

        // Verifica qual card está fora do lugar
        jPanelCardAFazer.revalidate();
        jPanelCardFazendo.revalidate();
        jPanelCardPronto.revalidate();
        
        // Atualiza os panels com os cards nos lugares certos
        jPanelCardAFazer.repaint();
        jPanelCardFazendo.repaint();
        jPanelCardPronto.repaint();
    }
    
    // Exclui tarefa com confirmação
    private void excluirTarefa(Tarefa tarefa) {
        int r = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir esta tarefa?",
                "Excluir", JOptionPane.YES_NO_OPTION);

        if (r == JOptionPane.YES_OPTION) {
            dao.excluirTarefa(tarefa);
            carregarTarefas();
        }
    }
    
    // Direciona para a tela de cadastro com as informações pre-preenchidas
    private void editarTarefa(Tarefa tarefa) {
        CardLayout cardCadastroTarefa = (CardLayout) jPanelActions.getLayout();
        cardCadastroTarefa.show(jPanelActions, "cardCadastroTarefa");
        
        jPanelBotaoCadastrar.setVisible(false);
        jPanelBotaoAtualizar.setVisible(true);
        
        txtDescricao.setText(tarefa.descricao_tarefa);
        txtSetor.setText(tarefa.nome_setor);
        
        cbUsuario.removeAllItems();
        DefaultListModel<Usuario> model = new DefaultListModel<>();
        List<Usuario> usuarios = dao.listarUsuario();
        for (Usuario u : usuarios) {
            model.addElement(u);
        }
        // Adiciona o nome do usuário vinculado à tarefa
        // O método getElement busca na lista por index (que inicia em zero), por isso "-1" no id , pois começa com um.
        cbUsuario.addItem(model.getElementAt(tarefa.getFk_id_usuario() - 1));
        
        cbPrioridade.removeAllItems();
        cbPrioridade.addItem("Baixa");
        cbPrioridade.addItem("Média");
        cbPrioridade.addItem("Alta");    
        cbPrioridade.setSelectedItem(tarefa.getPrioridade());
        
        this.tarefa.setId_tarefa(tarefa.getId_tarefa());
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaMain().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizarTarefa;
    private javax.swing.JButton btnCadastrarTarefa;
    private javax.swing.JButton btnCadastrarUsuario;
    private javax.swing.JComboBox<String> cbPrioridade;
    private javax.swing.JComboBox<Usuario> cbUsuario;
    private javax.swing.JPanel jPanelActions;
    private javax.swing.JPanel jPanelBotaoAtualizar;
    private javax.swing.JPanel jPanelBotaoCadastrar;
    private javax.swing.JPanel jPanelBotaoCadastrarUsuario;
    private javax.swing.JPanel jPanelButtons;
    private javax.swing.JPanel jPanelCardAFazer;
    private javax.swing.JPanel jPanelCardCadastroTarefa;
    private javax.swing.JPanel jPanelCardCadastroUsuario;
    private javax.swing.JPanel jPanelCardFazendo;
    private javax.swing.JPanel jPanelCardPronto;
    private javax.swing.JPanel jPanelCardTarefas;
    private javax.swing.JPanel jPanelDadosUsuario;
    private javax.swing.JPanel jPanelDescricaoTarefa;
    private javax.swing.JPanel jPanelFormCadastroTarefa;
    private javax.swing.JPanel jPanelFormCadastroUsuario;
    private javax.swing.JPanel jPanelHeader;
    private javax.swing.JPanel jPanelOptions;
    private javax.swing.JPanel jPanelSetorTarefa;
    private javax.swing.JPanel jPanelTarefaFazendo;
    private javax.swing.JPanel jPanelTarefaFazer;
    private javax.swing.JPanel jPanelTarefaPronta;
    private javax.swing.JPanel jPanelTituloCadastroTarefas;
    private javax.swing.JPanel jPanelTituloCadastroUsuario;
    private javax.swing.JPanel jPanelTituloTarefas;
    private javax.swing.JScrollPane jScrollPaneAFazer;
    private javax.swing.JScrollPane jScrollPaneFazendo;
    private javax.swing.JScrollPane jScrollPanePronto;
    private javax.swing.JLabel lblCadastroTarefas;
    private javax.swing.JLabel lblCadastroUsuarios;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblEmailUsuario;
    private javax.swing.JLabel lblGerenciarTarefas;
    private javax.swing.JLabel lblNomeUsuario;
    private javax.swing.JLabel lblPrioridade;
    private javax.swing.JLabel lblSetor;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloTarefa;
    private javax.swing.JLabel lblTopicoCadastroTarefas;
    private javax.swing.JLabel lblTopicoCadastroUsuario;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtDescricao;
    private javax.swing.JTextField txtEmailUsuario;
    private javax.swing.JTextField txtNomeUsuario;
    private javax.swing.JTextField txtSetor;
    // End of variables declaration//GEN-END:variables
}

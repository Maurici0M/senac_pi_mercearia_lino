package visual_interface;

import conexao.ConexaoBD;
import model.Fabricante;
import model.Telefone;
import dao.DAOFabricante;
import java.awt.Color;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utils.ModalUtil;

public class CadastroFornecedor extends javax.swing.JFrame {

    public DAOFabricante DAOfabricante = new DAOFabricante();

    List<Fabricante> listaFabricante = DAOfabricante.select_all_fabricante();

    public CadastroFornecedor() {
        initComponents();

        setExtendedState(
                CadastroFornecedor.MAXIMIZED_BOTH
        );

        listarFabricantes();
    }

    private int idFabricanteEmEdicao = -1;

    private int idTelefoneEmEdicao = -1;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        PainelLabelInformacao = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        PainelInputDados = new javax.swing.JPanel();
        txt_nome = new javax.swing.JTextField();
        txt_telefone_primario = new javax.swing.JTextField();
        txt_telefone_secundario = new javax.swing.JTextField();
        txt_site = new javax.swing.JTextField();
        PainelTabela = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        t_lista_fabricantes = new javax.swing.JTable();
        btn_excluir = new javax.swing.JButton();
        btn_editar = new javax.swing.JButton();
        btn_salvar = new javax.swing.JButton();
        btn_voltar = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(60, 101, 207));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Cadastro de Fornecedor");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 291, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("NOME:");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("TELEFONE 1:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setText("SITE:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setText("TELEFONE 2:");

        javax.swing.GroupLayout PainelLabelInformacaoLayout = new javax.swing.GroupLayout(PainelLabelInformacao);
        PainelLabelInformacao.setLayout(PainelLabelInformacaoLayout);
        PainelLabelInformacaoLayout.setHorizontalGroup(
            PainelLabelInformacaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLabelInformacaoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PainelLabelInformacaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PainelLabelInformacaoLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        PainelLabelInformacaoLayout.setVerticalGroup(
            PainelLabelInformacaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLabelInformacaoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txt_nome.setToolTipText("Digite o nome do fabricante: ");

        javax.swing.GroupLayout PainelInputDadosLayout = new javax.swing.GroupLayout(PainelInputDados);
        PainelInputDados.setLayout(PainelInputDadosLayout);
        PainelInputDadosLayout.setHorizontalGroup(
            PainelInputDadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txt_nome)
            .addComponent(txt_telefone_primario)
            .addComponent(txt_telefone_secundario)
            .addComponent(txt_site)
        );
        PainelInputDadosLayout.setVerticalGroup(
            PainelInputDadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelInputDadosLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(txt_nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_telefone_primario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_telefone_secundario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_site, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        t_lista_fabricantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "NOME", "TELEFONE", "TELEFONE_2", "SITE"
            }
        ));
        jScrollPane3.setViewportView(t_lista_fabricantes);

        btn_excluir.setBackground(new java.awt.Color(220, 38, 38));
        btn_excluir.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_excluir.setForeground(new java.awt.Color(255, 255, 255));
        btn_excluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iExcluir.png"))); // NOI18N
        btn_excluir.setText("Excluir");
        btn_excluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_excluirActionPerformed(evt);
            }
        });

        btn_editar.setBackground(new java.awt.Color(230, 169, 76));
        btn_editar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_editar.setForeground(new java.awt.Color(255, 255, 255));
        btn_editar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iEditar.png"))); // NOI18N
        btn_editar.setText("Editar");
        btn_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PainelTabelaLayout = new javax.swing.GroupLayout(PainelTabela);
        PainelTabela.setLayout(PainelTabelaLayout);
        PainelTabelaLayout.setHorizontalGroup(
            PainelTabelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PainelTabelaLayout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 523, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PainelTabelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_excluir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_editar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        PainelTabelaLayout.setVerticalGroup(
            PainelTabelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelTabelaLayout.createSequentialGroup()
                .addGap(99, 99, 99)
                .addComponent(btn_excluir)
                .addGap(36, 36, 36)
                .addComponent(btn_editar)
                .addContainerGap(194, Short.MAX_VALUE))
            .addGroup(PainelTabelaLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        btn_salvar.setBackground(new java.awt.Color(22, 163, 74));
        btn_salvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_salvar.setForeground(new java.awt.Color(255, 255, 255));
        btn_salvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iSalvar.png"))); // NOI18N
        btn_salvar.setText("Salvar");
        btn_salvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salvarActionPerformed(evt);
            }
        });

        btn_voltar.setBackground(new java.awt.Color(77, 63, 184));
        btn_voltar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_voltar.setForeground(new java.awt.Color(255, 255, 255));
        btn_voltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        btn_voltar.setText("Voltar");
        btn_voltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_voltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(PainelLabelInformacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(61, 61, 61)
                                .addComponent(btn_voltar)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PainelInputDados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btn_salvar)
                                .addGap(102, 102, 102)))))
                .addContainerGap())
            .addComponent(PainelTabela, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PainelLabelInformacao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PainelInputDados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_salvar)
                    .addComponent(btn_voltar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PainelTabela, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_salvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salvarActionPerformed
        salvarFabricante();
    }//GEN-LAST:event_btn_salvarActionPerformed

    private void btn_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarActionPerformed
        
        atualizarCadastro();
    }//GEN-LAST:event_btn_editarActionPerformed

    private void btn_excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluirActionPerformed
        deletarDadosCadastro();
    }//GEN-LAST:event_btn_excluirActionPerformed

    private void btn_voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_voltarActionPerformed
        renderizaTelaEscolhaCadastro();
    }//GEN-LAST:event_btn_voltarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastroFornecedor().setVisible(true);
            }
        });
    }

    //funcoes criadas
    public void testeConexaco() {

        ConexaoBD connection = new ConexaoBD();

        connection.getConnection();
    }

    public void renderizaTelaEscolhaCadastro() {
        EscolhaCadastro telaTipoCadastro = new EscolhaCadastro();
            
        telaTipoCadastro.setVisible(true);
        
        this.setVisible(false);
    }
    
    public void limparImputs() {
        this.txt_nome.setText("");
        this.txt_site.setText("");
        this.txt_telefone_primario.setText("");
        this.txt_telefone_secundario.setText("");
    }

    public void salvarFabricante() {

        int[] idCapturado = capturarIdTelefone(this.idFabricanteEmEdicao);

        if (this.idFabricanteEmEdicao == -1) {
            Telefone telefone = new Telefone(
                    this.txt_telefone_primario.getText(),
                    this.txt_telefone_secundario.getText()
            );

            Fabricante fabricante = new Fabricante(
                    this.txt_nome.getText(),
                    telefone.getId(),
                    this.txt_site.getText()
            );

            DAOfabricante.insert_dados_fabricante(telefone, fabricante);

        } else {

            Telefone telefone_editado = new Telefone(
                    idCapturado[0],
                    this.txt_telefone_primario.getText(),
                    this.txt_telefone_secundario.getText()
            );

            Fabricante fabricante_editado = new Fabricante(
                    this.idFabricanteEmEdicao,
                    this.txt_nome.getText(),
                    idCapturado[1],
                    this.txt_site.getText()
            );

            this.DAOfabricante.update_dados_fabricante(
                    fabricante_editado,
                    telefone_editado
            );
        }

        //atualiza a tabela apos as alteracoes
        listarFabricantes();
    }

    public void listarFabricantes() {
        //sempre que a lista for chamada, os inputs caso tenham dados serao limpos
        limparImputs();

        //DefaultTableModel tabela = (DefaultTableModel) t_lista_fabricantes.getModel();
        //zera as linhas da tabela para atualziar sem duplicar as informacoes
        //tabela.setNumRows(0);
        
        String[] colunas = {"ID", "Nome", "Telefone", "Telefone_2", "Site"};

        DefaultTableModel modeloBloqueado = new DefaultTableModel(null, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // adiciona a configuracao para nao permitir editar dados diretos na tabela
        t_lista_fabricantes.setModel(modeloBloqueado);

        //esse comando permitira que a consulta realizada atualize a lista local
        this.listaFabricante = DAOfabricante.select_all_fabricante();

        for (Fabricante fabricante : listaFabricante) {
            modeloBloqueado.addRow(new Object[]{
                fabricante.getId(),
                fabricante.getNome(),
                fabricante.getTelefone().getNumero_primario(),
                fabricante.getTelefone().getNumero_secundario(),
                fabricante.getSite()
            });
        }
    }

    public void preencherDadosInputParaEditar(
            String nome,
            String telefone_primario,
            String telefone_secundario,
            String site
    ) {

        this.txt_nome.setText(nome);

        this.txt_site.setText(site);

        this.txt_telefone_primario.setText(telefone_primario);

        this.txt_telefone_secundario.setText(telefone_secundario);
    }

    public int[] capturarIdTelefone(int idFabricante) {
        int idTelefone = -1;

        int fk_id_telefone = -1;

        for (Fabricante fab : listaFabricante) {
            if (idFabricante == this.idFabricanteEmEdicao) {
                //captura o id e guarda na variavel local para gerar o retorno
                idTelefone = fab.getTelefone().getId();

                fk_id_telefone = fab.getFk_id_telefone();
                break;
            }
        }

        return new int[]{
            idTelefone,
            fk_id_telefone
        };
    }

    public void atualizarCadastro() {
        int linhaSelecionada = t_lista_fabricantes.getSelectedRow();

        if (linhaSelecionada == -1) {
            ModalUtil.alerta(
                    this,
                    "Por favor, selecione um fabricante na tabela para editar."
            );

            return;
        }

        this.idFabricanteEmEdicao = (int) t_lista_fabricantes.getValueAt(linhaSelecionada, 0);

        preencherDadosInputParaEditar(
                t_lista_fabricantes.getValueAt(linhaSelecionada, 1).toString(),
                t_lista_fabricantes.getValueAt(linhaSelecionada, 2).toString(),
                t_lista_fabricantes.getValueAt(linhaSelecionada, 3).toString(),
                t_lista_fabricantes.getValueAt(linhaSelecionada, 4).toString()
        );
    }

    public void deletarDadosCadastro() {

        
        int linhaSelecionada = t_lista_fabricantes.getSelectedRow();

        if (linhaSelecionada == -1) {
            ModalUtil.alerta(this, "Por favor, selecione um fabricante na tabela para deletar.");
            return;
        }

        int confirmacaoExclusao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir este fabricante da lista?"
        );

        if (confirmacaoExclusao == JOptionPane.YES_OPTION) {
            this.idFabricanteEmEdicao = (int) t_lista_fabricantes.getValueAt(linhaSelecionada, 0);

            int[] idCapturado = capturarIdTelefone(idFabricanteEmEdicao);

            this.DAOfabricante.delete_dados_fabricante(
                    idCapturado[0],
                    idCapturado[1]
            );
        }

        //atualizara a tabela apos a exclusao
        listarFabricantes();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JPanel PainelInputDados;
    private javax.swing.JPanel PainelLabelInformacao;
    private javax.swing.JPanel PainelTabela;
    private javax.swing.JButton btn_editar;
    private javax.swing.JButton btn_excluir;
    private javax.swing.JButton btn_salvar;
    private javax.swing.JButton btn_voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JTable t_lista_fabricantes;
    private javax.swing.JTextField txt_nome;
    private javax.swing.JTextField txt_site;
    private javax.swing.JTextField txt_telefone_primario;
    private javax.swing.JTextField txt_telefone_secundario;
    // End of variables declaration//GEN-END:variables
}

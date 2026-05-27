package visual_interface;

import dao.DAOEstoque;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Produto;
import utils.CalculosUtil;
import utils.ModalUtil;

public class Estoque extends javax.swing.JFrame {
    int idProdutoEmEdicao = -1;
    
    CalculosUtil calculos = new CalculosUtil();
    
    DAOEstoque DAOestoque = new DAOEstoque();

    List<Produto> listaProdutos = this.DAOestoque.selectAllProdutos();

    public Estoque() {
        initComponents();
        
        setExtendedState(
                Estoque.MAXIMIZED_BOTH
        );

        listarProdutos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        P_CONTAINER = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_lista_produtos = new javax.swing.JTable();
        btn_voltar = new javax.swing.JButton();
        btn_excluir = new javax.swing.JButton();
        btn_editar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_input_nome = new javax.swing.JTextField();
        txt_input_quantidade = new javax.swing.JTextField();
        txt_input_valor_unitario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        box_categoria = new javax.swing.JComboBox<>();
        box_unidade_medida = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txt_input_quantidade_medida = new javax.swing.JTextField();
        btn_excluir1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(198, 225, 238));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Estoque de Produtos");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 393, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        t_lista_produtos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOME", "UNIDADE MEDIDA", "QUANTIDADE MEDIDA", "VALOR UNITÁRIO", "QUANTIDADE", "VALOR TOTAL", "FABRICANTE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(t_lista_produtos);

        btn_voltar.setBackground(new java.awt.Color(0, 102, 204));
        btn_voltar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_voltar.setForeground(new java.awt.Color(255, 255, 255));
        btn_voltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        btn_voltar.setText("Voltar");
        btn_voltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_voltarActionPerformed(evt);
            }
        });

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

        btn_editar.setBackground(new java.awt.Color(0, 102, 102));
        btn_editar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_editar.setForeground(new java.awt.Color(255, 255, 255));
        btn_editar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iEditar.png"))); // NOI18N
        btn_editar.setText("Editar");
        btn_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editarActionPerformed(evt);
            }
        });

        jLabel1.setText("NOME");

        jLabel2.setText("QUANTIDADE");

        jLabel3.setText("VALOR UNITÁRIO");

        txt_input_nome.setText("Detergente");

        txt_input_quantidade.setText("2");

        txt_input_valor_unitario.setText("12,58");

        jLabel4.setText("CATEGORIA");

        jLabel5.setText("UNIDADE DE MEDIDA");

        box_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        box_unidade_medida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setText("QUANTIDADE MEDIDA");

        txt_input_quantidade_medida.setText("500");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(104, 104, 104)
                        .addComponent(txt_input_nome, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING))
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(77, 77, 77)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_input_valor_unitario)
                            .addComponent(txt_input_quantidade, javax.swing.GroupLayout.DEFAULT_SIZE, 292, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(box_categoria, javax.swing.GroupLayout.Alignment.LEADING, 0, 155, Short.MAX_VALUE)
                                .addComponent(box_unidade_medida, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(txt_input_quantidade_medida))))
                .addGap(44, 44, 44))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txt_input_nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_input_quantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(txt_input_valor_unitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(box_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(box_unidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txt_input_quantidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        btn_excluir1.setBackground(new java.awt.Color(22, 163, 74));
        btn_excluir1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_excluir1.setForeground(new java.awt.Color(255, 255, 255));
        btn_excluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iEditar.png"))); // NOI18N
        btn_excluir1.setText("Salvar");
        btn_excluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_excluir1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout P_CONTAINERLayout = new javax.swing.GroupLayout(P_CONTAINER);
        P_CONTAINER.setLayout(P_CONTAINERLayout);
        P_CONTAINERLayout.setHorizontalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                        .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(btn_voltar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btn_excluir1))
                            .addComponent(jScrollPane1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btn_excluir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_editar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        P_CONTAINERLayout.setVerticalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                        .addComponent(btn_voltar)
                        .addGap(28, 28, 28))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                        .addComponent(btn_excluir1)
                        .addGap(18, 18, 18)))
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                        .addComponent(btn_excluir)
                        .addGap(65, 65, 65)
                        .addComponent(btn_editar)
                        .addGap(91, 91, 91))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_voltarActionPerformed
        renderizaTelaInicial();
    }//GEN-LAST:event_btn_voltarActionPerformed

    private void btn_excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluirActionPerformed
        excluirProduto();
    }//GEN-LAST:event_btn_excluirActionPerformed

    private void btn_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarActionPerformed
        editarProduto();
    }//GEN-LAST:event_btn_editarActionPerformed

    private void btn_excluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluir1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_excluir1ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Estoque().setVisible(true);
            }
        });
    }

    public void listarProdutos() {

        String[] colunas = {"ID", "PRODUTO", "FABRICANTE", "UNIDADE MEDIDA", "QUANTIDADE MEDIDA", "ITENS DISPONÍVIS", "VALOR UNITÁRIO", "VALOR TOTAL"};

        DefaultTableModel modeloBloqueado = new DefaultTableModel(null, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // adiciona a configuracao para nao permitir editar dados diretos na tabela
        t_lista_produtos.setModel(modeloBloqueado);
        
        //limpa a lista antes de preencher, para caso haja algo nela nao duplicar os valores
        this.listaProdutos.clear();

        //esse comando permitira que a consulta realizada atualize a lista local
        this.listaProdutos = this.DAOestoque.selectAllProdutos();
        
        for (Produto produto : listaProdutos) {
            modeloBloqueado.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                produto.getFabricante().getNome(),
                produto.getUnidadeMedida(),
                produto.getQuantidade_medida(),
                produto.getEstoque().getQuantidade(),
                produto.getValor_unitario(),
                calculos.formatadorCasasDecimais(
                        produto.getEstoque().getQuantidade() * produto.getValor_unitario(), 
                        2
                ),
            });
            
            System.out.println(produto.getUnidadeMedida());
        }
    }
    
    public void renderizaTelaInicial() {
        Inicio telaInicial = new Inicio();
            
        telaInicial.setVisible(true);
        
        this.setVisible(false);
    }
    
    public int capturaIdEstoque(int id_produto) {
        
        int idEstoqueProduto = -1;
        
        for (Produto produto : listaProdutos) {
            if(this.idProdutoEmEdicao == id_produto) {
                idEstoqueProduto = produto.getEstoque().getId();
                
                break;
            }
        }
        
        return idEstoqueProduto;
        
    }
    
    
    public void excluirProduto() {
        
        int linhaSelecionada = this.t_lista_produtos.getSelectedRow();

        if (linhaSelecionada == -1) {
            ModalUtil.alerta(this, "Por favor, selecione um produto na tabela para deletar.");
            return;
        }

        int confirmacaoExclusao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir este produto do estoque?"
        );
        
        if (confirmacaoExclusao == JOptionPane.YES_OPTION) {
            this.idProdutoEmEdicao = (int) this.t_lista_produtos.getValueAt(linhaSelecionada, 0);

            this.DAOestoque.deletProduto(capturaIdEstoque(this.idProdutoEmEdicao), this.idProdutoEmEdicao);
        }
        
        listarProdutos();
    }
    
    public void editarProduto(){
        atualizarCadastro();
    }
    
     public void preencherDadosInputParaEditar(
            String nome,
            String quantidade,
            String valor_unitario,
            String categoria,
            String unidade_medida,
            String quantidade_medida
    ) {

        this.txt_input_nome.setText(nome);

        this.txt_input_quantidade.setText(quantidade);

        this.txt_input_valor_unitario.setText(valor_unitario);

        this.txt_input_quantidade_medida.setText(quantidade_medida);
        
        
    }
    
    public void atualizarCadastro() {
        int linhaSelecionada = this.t_lista_produtos.getSelectedRow();

        if (linhaSelecionada == -1) {
            ModalUtil.alerta(
                    this,
                    "Por favor, selecione um produto na tabela para editar."
            );

            return;
        }

        this.idProdutoEmEdicao = (int) this.t_lista_produtos.getValueAt(linhaSelecionada, 0);

        preencherDadosInputParaEditar(
                this.t_lista_produtos.getValueAt(linhaSelecionada, 1).toString(),
                this.t_lista_produtos.getValueAt(linhaSelecionada, 5).toString(),
                this.t_lista_produtos.getValueAt(linhaSelecionada, 6).toString(),
                this.t_lista_produtos.getValueAt(linhaSelecionada, 4).toString(),
                this.t_lista_produtos.getValueAt(linhaSelecionada, 3).toString(),
                this.t_lista_produtos.getValueAt(linhaSelecionada, 4).toString()
        );
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel P_CONTAINER;
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JComboBox<String> box_categoria;
    private javax.swing.JComboBox<String> box_unidade_medida;
    private javax.swing.JButton btn_editar;
    private javax.swing.JButton btn_excluir;
    private javax.swing.JButton btn_excluir1;
    private javax.swing.JButton btn_voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JTable t_lista_produtos;
    private javax.swing.JTextField txt_input_nome;
    private javax.swing.JTextField txt_input_quantidade;
    private javax.swing.JTextField txt_input_quantidade_medida;
    private javax.swing.JTextField txt_input_valor_unitario;
    // End of variables declaration//GEN-END:variables
}

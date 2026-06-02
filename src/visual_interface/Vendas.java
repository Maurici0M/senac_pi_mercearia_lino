package visual_interface;

import conexao.ConexaoBD;
import dao.DAOEstoque;
import dao.DAOVendas;
import enums.PaymentType;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import model.Fabricante;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.ItemCarrinho;
import model.Produto;
import utils.CalculosUtil;
import utils.ModalUtil;
import utils.ValidadorNumericoUtil;

public class Vendas extends javax.swing.JFrame {

    double valorVenda = 0;

    int numeroVendaAtual;

    int idProdutoSelecionado = -1;

    ValidadorNumericoUtil validador = new ValidadorNumericoUtil();

    DAOEstoque DAOestoque = new DAOEstoque();

    DAOVendas daoVendas = new DAOVendas();

    List<Produto> listaProdutos = DAOestoque.selectAllProdutos();

    List<ItemCarrinho> listaCarrinho = new ArrayList<>();

    CalculosUtil calculos = new CalculosUtil();

    public Vendas() {
        initComponents();

        setExtendedState(
                MAXIMIZED_BOTH
        );

        zeraLinhasTabela();

        listaProdutos();

        listaCategoriaProduto();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        PainelLateral = new javax.swing.JPanel();
        l_produto = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_excluir = new javax.swing.JButton();
        btn_voltar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        box_nome_produto = new javax.swing.JComboBox<>();
        txt_quantidade = new javax.swing.JTextField();
        box_tipo_pagamento = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_vendas = new javax.swing.JTable();
        btn_concluir = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        l_valor_venda = new javax.swing.JLabel();
        btn_adicionar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(60, 101, 207));
        PainelCabecalho.setForeground(new java.awt.Color(255, 255, 255));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Registrar Venda");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        l_produto.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        l_produto.setText("Produto");

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("Quantidade");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("Tipo Pagamento");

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

        javax.swing.GroupLayout PainelLateralLayout = new javax.swing.GroupLayout(PainelLateral);
        PainelLateral.setLayout(PainelLateralLayout);
        PainelLateralLayout.setHorizontalGroup(
            PainelLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLateralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PainelLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(l_produto, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PainelLateralLayout.setVerticalGroup(
            PainelLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelLateralLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(l_produto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(143, 143, 143)
                .addComponent(btn_excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(170, Short.MAX_VALUE))
        );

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

        box_nome_produto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        box_nome_produto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                box_nome_produtoActionPerformed(evt);
            }
        });

        box_tipo_pagamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(box_nome_produto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_quantidade)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(box_tipo_pagamento, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(box_nome_produto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_quantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(box_tipo_pagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        t_vendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "PRODUTO", "QUANTIDADE", "VALOR UNITÁRIO", "VALOR TOTAL"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(t_vendas);

        btn_concluir.setBackground(new java.awt.Color(22, 163, 74));
        btn_concluir.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_concluir.setForeground(new java.awt.Color(255, 255, 255));
        btn_concluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iSalvar.png"))); // NOI18N
        btn_concluir.setText("Concluir");
        btn_concluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_concluirActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Valor da Venda");

        l_valor_venda.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 487, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_concluir)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(l_valor_venda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(l_valor_venda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_concluir, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btn_adicionar.setBackground(new java.awt.Color(130, 187, 255));
        btn_adicionar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_adicionar.setForeground(new java.awt.Color(255, 255, 255));
        btn_adicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iProdutos.png"))); // NOI18N
        btn_adicionar.setText("Adicionar");
        btn_adicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_adicionarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btn_voltar))
                    .addComponent(PainelLateral, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btn_adicionar)
                        .addContainerGap())
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PainelLateral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                        .addComponent(btn_voltar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_adicionar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_voltarActionPerformed
        renderizaTelaInicial();
    }//GEN-LAST:event_btn_voltarActionPerformed

    private void box_nome_produtoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_box_nome_produtoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_box_nome_produtoActionPerformed

    private void btn_adicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_adicionarActionPerformed
        adicionarProdutos();
    }//GEN-LAST:event_btn_adicionarActionPerformed

    private void btn_concluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_concluirActionPerformed
        cadastrarVenda();
    }//GEN-LAST:event_btn_concluirActionPerformed

    private void btn_excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluirActionPerformed
        removeProduto();
    }//GEN-LAST:event_btn_excluirActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Vendas().setVisible(true);
            }
        });
    }
    
    public void renderizaTelaInicial() {
        Inicio telaInicial = new Inicio();
            
        telaInicial.setVisible(true);
        
        this.setVisible(false);
    }

    public void listaCategoriaProduto() {
        this.box_tipo_pagamento.setModel(new DefaultComboBoxModel(PaymentType.values()));
    }

    public void listaProdutos() {
        DefaultComboBoxModel listaDeDados = new DefaultComboBoxModel();

        for (Produto p : listaProdutos) {
            listaDeDados.addElement(p);

            this.idProdutoSelecionado = p.getId();
        }

        this.box_nome_produto.setModel(listaDeDados);
    }

    public void adicionarProdutos() {

        Produto pSelecionado = (Produto) box_nome_produto.getSelectedItem();
        int qtd = validador.vInteiro(txt_quantidade.getText());

        listaCarrinho.add(new ItemCarrinho(pSelecionado, qtd));

        DefaultTableModel model = (DefaultTableModel) t_vendas.getModel();

        model.addRow(new Object[]{
            pSelecionado.getId(),
            pSelecionado.getNome(),
            qtd,
            pSelecionado.getValor_unitario(),
            pSelecionado.getValor_unitario() * qtd
        });

        valorVenda += pSelecionado.getValor_unitario() * qtd;

        this.l_valor_venda.setText("R$ " + valorVenda);
    }

    public void removeProduto() {
        int linhaSelecionada = t_vendas.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um item para remover!"
            );
            return;
        }

        DefaultTableModel model = (DefaultTableModel) t_vendas.getModel();

        int idProduto = Integer.parseInt(
                model.getValueAt(linhaSelecionada, 0).toString()
        );

        int quantidade = Integer.parseInt(
                model.getValueAt(linhaSelecionada, 2).toString()
        );

        double valorUnitario = Double.parseDouble(
                model.getValueAt(linhaSelecionada, 3).toString());

        // remove da tabela
        model.removeRow(linhaSelecionada);

        // remove da listaCarrinho
        listaCarrinho.removeIf(item
                -> item.getProduto().getId() == idProduto
                && item.getQuantidade() == quantidade
        );

        valorVenda -= valorUnitario * quantidade;

        this.l_valor_venda.setText("R$ " + valorVenda);
    }

    public void zeraLinhasTabela() {
        DefaultTableModel model = (DefaultTableModel) t_vendas.getModel();
        model.setRowCount(0);
    }

    public void finalizarVenda() throws SQLException {

        numeroVendaAtual = (int) (System.currentTimeMillis() / 10000);

        for (ItemCarrinho item : listaCarrinho) {

            this.daoVendas.insertItemVenda(
                    this.numeroVendaAtual,
                    item.getProduto().getId(),
                    item.getQuantidade()
            );
        }

    }

    public void cadastrarVenda() {
        DefaultTableModel model = (DefaultTableModel) t_vendas.getModel();

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Adicione pelo menos um produto antes de finalizar a venda!"
            );
            return;
        } 
        
        else {
            try {
                finalizarVenda();

                JOptionPane.showMessageDialog(
                        this,
                        "Venda realizada com sucesso!"
                );

                zeraLinhasTabela();

            } 
            
            catch (SQLException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao salvar venda: " + e.getMessage()
                );
            }
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JPanel PainelLateral;
    private javax.swing.JComboBox<String> box_nome_produto;
    private javax.swing.JComboBox<String> box_tipo_pagamento;
    private javax.swing.JButton btn_adicionar;
    private javax.swing.JButton btn_concluir;
    private javax.swing.JButton btn_excluir;
    private javax.swing.JButton btn_voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel l_produto;
    private javax.swing.JLabel l_valor_venda;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JTable t_vendas;
    private javax.swing.JTextField txt_quantidade;
    // End of variables declaration//GEN-END:variables
}

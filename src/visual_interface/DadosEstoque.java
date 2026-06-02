package visual_interface;

import dao.DAOEstoque;
import enums.DatePatterns;
import enums.ProductCategory;
import enums.ProductUnitOfMeasure;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Fabricante;
import model.Produto;
import model.Telefone;
import utils.CalculosUtil;
import utils.DateUtil;
import utils.ModalUtil;
import utils.ValidadorNumericoUtil;
import model.Estoque;

public class DadosEstoque extends javax.swing.JFrame {

    int idProdutoEmEdicao = -1;

    CalculosUtil calculos = new CalculosUtil();

    DAOEstoque DAOestoque = new DAOEstoque();

    List<Produto> listaProdutos = this.DAOestoque.selectAllProdutos();

    ValidadorNumericoUtil validador = new ValidadorNumericoUtil();

    LocalDateTime localDateTime = LocalDateTime.now();

    public DadosEstoque() {
        initComponents();

        setExtendedState(
                MAXIMIZED_BOTH
        );

        listarProdutos();

        listaUnidadeMedida();

        listaCategoriaProduto();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_excluir = new javax.swing.JButton();
        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        P_CONTAINER = new javax.swing.JPanel();
        btn_voltar = new javax.swing.JButton();
        btn_salvar = new javax.swing.JButton();
        btn_excluir1 = new javax.swing.JButton();
        btn_editar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_lista_produtos = new javax.swing.JTable();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(60, 101, 207));
        PainelCabecalho.setForeground(new java.awt.Color(255, 255, 255));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Estoque de Produtos");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 357, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        btn_voltar.setBackground(new java.awt.Color(77, 63, 184));
        btn_voltar.setForeground(new java.awt.Color(255, 255, 255));
        btn_voltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        btn_voltar.setText("Voltar");
        btn_voltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_voltarActionPerformed(evt);
            }
        });

        btn_salvar.setBackground(new java.awt.Color(22, 163, 74));
        btn_salvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_salvar.setForeground(new java.awt.Color(255, 255, 255));
        btn_salvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iSalvar.png"))); // NOI18N
        btn_salvar.setText("Atualizar");
        btn_salvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salvarActionPerformed(evt);
            }
        });

        btn_excluir1.setBackground(new java.awt.Color(220, 38, 38));
        btn_excluir1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_excluir1.setForeground(new java.awt.Color(255, 255, 255));
        btn_excluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iExcluir.png"))); // NOI18N
        btn_excluir1.setText("Excluir");
        btn_excluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_excluir1ActionPerformed(evt);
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

        javax.swing.GroupLayout P_CONTAINERLayout = new javax.swing.GroupLayout(P_CONTAINER);
        P_CONTAINER.setLayout(P_CONTAINERLayout);
        P_CONTAINERLayout.setHorizontalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(P_CONTAINERLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(btn_voltar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 357, Short.MAX_VALUE)
                        .addComponent(btn_salvar))
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_excluir1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_editar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        P_CONTAINERLayout.setVerticalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_voltar, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_salvar, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(P_CONTAINERLayout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(btn_excluir1)
                        .addGap(73, 73, 73)
                        .addComponent(btn_editar))
                    .addGroup(P_CONTAINERLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("NOME");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("QUANTIDADE");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setText("VALOR UNITÁRIO");

        txt_input_nome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_input_nomeActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setText("CATEGORIA");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setText("UNIDADE DE MEDIDA");

        box_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        box_categoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                box_categoriaActionPerformed(evt);
            }
        });

        box_unidade_medida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel6.setText("QUANTIDADE MEDIDA");

        txt_input_quantidade_medida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_input_quantidade_medidaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_input_valor_unitario)
                    .addComponent(box_categoria, 0, 482, Short.MAX_VALUE)
                    .addComponent(box_unidade_medida, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_input_quantidade_medida)
                    .addComponent(txt_input_nome)
                    .addComponent(txt_input_quantidade))
                .addContainerGap())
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
                .addContainerGap(46, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(14, 14, 14))
                    .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_voltarActionPerformed
        renderizaTelaInicial();
    }//GEN-LAST:event_btn_voltarActionPerformed

    private void btn_salvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salvarActionPerformed
        salvarFabricante();
    }//GEN-LAST:event_btn_salvarActionPerformed

    private void btn_excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluirActionPerformed

    }//GEN-LAST:event_btn_excluirActionPerformed

    private void btn_excluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_excluir1ActionPerformed
        excluirProduto();
    }//GEN-LAST:event_btn_excluir1ActionPerformed

    private void btn_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarActionPerformed
        editarProduto();
    }//GEN-LAST:event_btn_editarActionPerformed

    private void txt_input_nomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_input_nomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_input_nomeActionPerformed

    private void box_categoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_box_categoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_box_categoriaActionPerformed

    private void txt_input_quantidade_medidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_input_quantidade_medidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_input_quantidade_medidaActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DadosEstoque().setVisible(true);
            }
        });
    }

    public void listaUnidadeMedida() {
        this.box_unidade_medida.setModel(new DefaultComboBoxModel(ProductUnitOfMeasure.values()));
    }

    public void listaCategoriaProduto() {
        this.box_categoria.setModel(new DefaultComboBoxModel(ProductCategory.values()));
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
                ),});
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
            if (this.idProdutoEmEdicao == id_produto) {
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

    public void editarProduto() {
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

    public int capturarIdFabricante(int idProduto) {
        int idFabricante = -1;

        for (Produto produto : listaProdutos) {
            if (idProduto == this.idProdutoEmEdicao) {
                //captura o id e guarda na variavel local para gerar o retorno
                idFabricante = produto.getFk_id_fabricante();
                break;
            }
        }

        return idFabricante;
    }

    public void salvarFabricante() {
        int linhaSelecionada = this.t_lista_produtos.getSelectedRow();

        this.idProdutoEmEdicao = (int) this.t_lista_produtos.getValueAt(linhaSelecionada, 0);

        Estoque estoque = new Estoque(
                idProdutoEmEdicao,
                validador.vInteiro(this.txt_input_quantidade.getText()),
                new Date()
        );

        Produto produto = new Produto(
                this.idProdutoEmEdicao,
                this.txt_input_nome.getText(),
                validador.vDouble(this.txt_input_valor_unitario.getText()),
                this.box_categoria.getSelectedItem().toString(),
                capturarIdFabricante(this.idProdutoEmEdicao),
                this.box_unidade_medida.getSelectedItem().toString(),
                validador.vInteiro(this.txt_input_quantidade_medida.getText())
        );

        produto.setEstoque(estoque);

        this.DAOestoque.updateProduto(produto);

        //atualiza a tabela apos as alteracoes
        listarProdutos();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel P_CONTAINER;
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JComboBox<String> box_categoria;
    private javax.swing.JComboBox<String> box_unidade_medida;
    private javax.swing.JButton btn_editar;
    private javax.swing.JButton btn_excluir;
    private javax.swing.JButton btn_excluir1;
    private javax.swing.JButton btn_salvar;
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

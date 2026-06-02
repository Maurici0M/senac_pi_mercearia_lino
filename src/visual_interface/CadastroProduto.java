package visual_interface;

import dao.DAOFabricante;
import dao.DAOProduto;
import enums.ProductCategory;
import enums.ProductUnitOfMeasure;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import model.Fabricante;
import model.Produto;
import model.Telefone;
import utils.ModalUtil;
import utils.ValidadorNumericoUtil;

public class CadastroProduto extends javax.swing.JFrame {

    public DAOProduto DAOproduto = new DAOProduto();

    public DAOFabricante DAOfabricante = new DAOFabricante();

    List<Fabricante> listaFabricante = DAOfabricante.select_all_fabricante();

    ValidadorNumericoUtil validadorNumerico = new ValidadorNumericoUtil();

    public CadastroProduto() {
        initComponents();

        setExtendedState(
                CadastroFornecedor.MAXIMIZED_BOTH
        );

        carregandoListas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        btn_salvar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        P_INPUTS = new javax.swing.JPanel();
        txt_nome = new javax.swing.JTextField();
        txt_valor_unitario = new javax.swing.JTextField();
        txt_list_fornecedor = new javax.swing.JComboBox<>();
        txt_list_unidade_medida = new javax.swing.JComboBox<>();
        txt_lista_categoria = new javax.swing.JComboBox<>();
        txt_quantidade_medida = new javax.swing.JTextField();
        P_LABELS = new javax.swing.JPanel();
        lNome = new javax.swing.JLabel();
        lValorUnitario = new javax.swing.JLabel();
        lCategoria = new javax.swing.JLabel();
        lUnidadeMedida = new javax.swing.JLabel();
        lFornecedor = new javax.swing.JLabel();
        lFornecedor1 = new javax.swing.JLabel();
        lFornecedor2 = new javax.swing.JLabel();
        txt_quantidade_estoque = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(60, 101, 207));

        lbl_name_page_active.setBackground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Cadastro de Produtos");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 491, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        btn_salvar.setBackground(new java.awt.Color(22, 163, 74));
        btn_salvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_salvar.setForeground(new java.awt.Color(255, 255, 255));
        btn_salvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iSalvar.png"))); // NOI18N
        btn_salvar.setText("Cadastrar");
        btn_salvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salvarActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(77, 63, 184));
        jButton1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        jButton1.setText("Voltar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        txt_list_fornecedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        txt_list_fornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_list_fornecedorActionPerformed(evt);
            }
        });

        txt_list_unidade_medida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        txt_list_unidade_medida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_list_unidade_medidaActionPerformed(evt);
            }
        });

        txt_lista_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        txt_lista_categoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_lista_categoriaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout P_INPUTSLayout = new javax.swing.GroupLayout(P_INPUTS);
        P_INPUTS.setLayout(P_INPUTSLayout);
        P_INPUTSLayout.setHorizontalGroup(
            P_INPUTSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txt_list_fornecedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_quantidade_medida)
            .addComponent(txt_list_unidade_medida, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_lista_categoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txt_valor_unitario)
            .addComponent(txt_nome)
        );
        P_INPUTSLayout.setVerticalGroup(
            P_INPUTSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_INPUTSLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(txt_nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_valor_unitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_lista_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_list_unidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_quantidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_list_fornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        lNome.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lNome.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lNome.setText("NOME");

        lValorUnitario.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lValorUnitario.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lValorUnitario.setText("VALOR UNITÁRIO");

        lCategoria.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lCategoria.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lCategoria.setText("CATEGORIA");

        lUnidadeMedida.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lUnidadeMedida.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lUnidadeMedida.setText("UNIDADE DE MEDIDA");

        lFornecedor.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lFornecedor.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lFornecedor.setText("FORNECEDOR");

        lFornecedor1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lFornecedor1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lFornecedor1.setText("QUANTIDADE MEDIDA");

        lFornecedor2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lFornecedor2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lFornecedor2.setText("QUANTIDADE EM ESTOQUE");

        javax.swing.GroupLayout P_LABELSLayout = new javax.swing.GroupLayout(P_LABELS);
        P_LABELS.setLayout(P_LABELSLayout);
        P_LABELSLayout.setHorizontalGroup(
            P_LABELSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_LABELSLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(P_LABELSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lValorUnitario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lNome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lFornecedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lFornecedor2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lUnidadeMedida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lFornecedor1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lCategoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        P_LABELSLayout.setVerticalGroup(
            P_LABELSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_LABELSLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(lNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lValorUnitario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lCategoria)
                .addGap(18, 18, 18)
                .addComponent(lUnidadeMedida)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor1)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor2)
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(P_LABELS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(P_INPUTS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_quantidade_estoque))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(P_INPUTS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_quantidade_estoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(P_LABELS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_salvar)
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_salvar, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(228, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_salvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salvarActionPerformed
        cadastrarProduto();
    }//GEN-LAST:event_btn_salvarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        renderizaTelaInicial();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txt_list_fornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_list_fornecedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_list_fornecedorActionPerformed

    private void txt_lista_categoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_lista_categoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_lista_categoriaActionPerformed

    private void txt_list_unidade_medidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_list_unidade_medidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_list_unidade_medidaActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastroProduto().setVisible(true);
            }
        });
    }

    public void carregandoListas() {
        listaUnidadeMedida();

        listaCategoriaProduto();

        listaFornecedores();
    }

    public void listaUnidadeMedida() {
        txt_list_unidade_medida.setModel(new DefaultComboBoxModel(ProductUnitOfMeasure.values()));
    }

    public void listaCategoriaProduto() {
        this.txt_lista_categoria.setModel(new DefaultComboBoxModel(ProductCategory.values()));
    }

    public void listaFornecedores() {
        DefaultComboBoxModel listaDeDados = new DefaultComboBoxModel();

        for (Fabricante f : listaFabricante) {
            listaDeDados.addElement(f);
        }

        this.txt_list_fornecedor.setModel(listaDeDados);
    }

    public void limparInputs() {
        this.txt_valor_unitario.setText("");
        this.txt_quantidade_estoque.setText("");
        this.txt_quantidade_medida.setText("");
        this.txt_nome.setText("");
    }

    public void cadastrarProduto() {

        Fabricante fabricanteSelecionado = (Fabricante) this.txt_list_fornecedor.getSelectedItem();
        
        int idFabricante = fabricanteSelecionado.getId();

        //valida se um dos campos numericos nao esta como numerico
        if (!validadorNumerico.vErro(
                this.txt_valor_unitario.getText(),
                this.txt_quantidade_estoque.getText(),
                this.txt_quantidade_medida.getText()
        )) {
            ModalUtil.alerta(this, "Por favor, verifique os campos numéricos e tente novamente!");
        } else {
            Produto produto = new Produto(
                    this.txt_nome.getText(),
                    validadorNumerico.vDouble(this.txt_valor_unitario.getText()),
                    this.txt_lista_categoria.getModel().getSelectedItem().toString(),
                    idFabricante,
                    this.txt_list_unidade_medida.getSelectedItem().toString(),
                    validadorNumerico.vFloat(this.txt_quantidade_medida.getText())
            );
            
            System.out.println("Captura: " + this.txt_list_unidade_medida.getSelectedItem().toString());

            this.DAOproduto.insertDadosProduto(
                    produto,
                    validadorNumerico.vInteiro(this.txt_quantidade_estoque.getText())
            );

            limparInputs();
        }
    }

    public void renderizaTelaInicial() {
        Inicio telaInicial = new Inicio();

        telaInicial.setVisible(true);

        this.setVisible(false);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel P_INPUTS;
    private javax.swing.JPanel P_LABELS;
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JButton btn_salvar;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lCategoria;
    private javax.swing.JLabel lFornecedor;
    private javax.swing.JLabel lFornecedor1;
    private javax.swing.JLabel lFornecedor2;
    private javax.swing.JLabel lNome;
    private javax.swing.JLabel lUnidadeMedida;
    private javax.swing.JLabel lValorUnitario;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JComboBox<String> txt_list_fornecedor;
    private javax.swing.JComboBox<String> txt_list_unidade_medida;
    private javax.swing.JComboBox<String> txt_lista_categoria;
    private javax.swing.JTextField txt_nome;
    private javax.swing.JTextField txt_quantidade_estoque;
    private javax.swing.JTextField txt_quantidade_medida;
    private javax.swing.JTextField txt_valor_unitario;
    // End of variables declaration//GEN-END:variables
}

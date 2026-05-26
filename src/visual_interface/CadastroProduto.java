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
        P_LABELS = new javax.swing.JPanel();
        lNome = new javax.swing.JLabel();
        lValorUnitario = new javax.swing.JLabel();
        lCategoria = new javax.swing.JLabel();
        lUnidadeMedida = new javax.swing.JLabel();
        lFornecedor = new javax.swing.JLabel();
        lFornecedor1 = new javax.swing.JLabel();
        lFornecedor2 = new javax.swing.JLabel();
        P_INPUTS = new javax.swing.JPanel();
        txt_nome = new javax.swing.JTextField();
        txt_valor_unitario = new javax.swing.JTextField();
        txt_list_fornecedor = new javax.swing.JComboBox<>();
        txt_list_unidade_medida = new javax.swing.JComboBox<>();
        txt_lista_categoria = new javax.swing.JComboBox<>();
        txt_quantidade_medida = new javax.swing.JTextField();
        txt_quantidade_estoque = new javax.swing.JTextField();
        btn_salvar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(198, 225, 238));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Cadastro de Produtos");

        javax.swing.GroupLayout PainelCabecalhoLayout = new javax.swing.GroupLayout(PainelCabecalho);
        PainelCabecalho.setLayout(PainelCabecalhoLayout);
        PainelCabecalhoLayout.setHorizontalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(164, 164, 164))
        );
        PainelCabecalhoLayout.setVerticalGroup(
            PainelCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelCabecalhoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lbl_name_page_active)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        lNome.setText("NOME");

        lValorUnitario.setText("VALOR UNITÁRIO");

        lCategoria.setText("CATEGORIA");

        lUnidadeMedida.setText("UNIDADE DE MEDIDA");

        lFornecedor.setText("FORNECEDOR");

        lFornecedor1.setText("QUANTIDADE MEDIDA");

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
                    .addComponent(lFornecedor2, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                    .addComponent(lUnidadeMedida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lFornecedor1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lCategoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        P_LABELSLayout.setVerticalGroup(
            P_LABELSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_LABELSLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lValorUnitario)
                .addGap(18, 18, 18)
                .addComponent(lCategoria)
                .addGap(12, 12, 12)
                .addComponent(lUnidadeMedida)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor1)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor)
                .addGap(18, 18, 18)
                .addComponent(lFornecedor2)
                .addGap(22, 22, 22))
        );

        txt_list_fornecedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        txt_list_fornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_list_fornecedorActionPerformed(evt);
            }
        });

        txt_list_unidade_medida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txt_lista_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout P_INPUTSLayout = new javax.swing.GroupLayout(P_INPUTS);
        P_INPUTS.setLayout(P_INPUTSLayout);
        P_INPUTSLayout.setHorizontalGroup(
            P_INPUTSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_INPUTSLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(P_INPUTSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_nome)
                    .addComponent(txt_valor_unitario)
                    .addComponent(txt_list_fornecedor, 0, 494, Short.MAX_VALUE)
                    .addComponent(txt_list_unidade_medida, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_lista_categoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_quantidade_medida)
                    .addComponent(txt_quantidade_estoque, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        P_INPUTSLayout.setVerticalGroup(
            P_INPUTSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_INPUTSLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(txt_nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_valor_unitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_lista_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_list_unidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_quantidade_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_list_fornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_quantidade_estoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_salvar.setBackground(new java.awt.Color(198, 225, 238));
        btn_salvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_salvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iSalvar.png"))); // NOI18N
        btn_salvar.setText("Cadastrar");
        btn_salvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salvarActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(198, 225, 238));
        jButton1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        jButton1.setText("Voltar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(P_LABELS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(P_INPUTS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_salvar)
                        .addGap(18, 18, 18))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(P_LABELS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(P_INPUTS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_salvar)
                    .addComponent(jButton1))
                .addContainerGap(41, Short.MAX_VALUE))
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

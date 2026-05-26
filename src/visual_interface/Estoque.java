package visual_interface;

import dao.DAOEstoque;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.Produto;
import utils.CalculosUtil;

public class Estoque extends javax.swing.JFrame {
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
                .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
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
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOME", "VALOR UNITÁRIO", "QUANTIDADE", "VALOR TOTAL", "FABRICANTE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(t_lista_produtos);

        btn_voltar.setBackground(new java.awt.Color(198, 225, 238));
        btn_voltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVoltar.png"))); // NOI18N
        btn_voltar.setText("Voltar");
        btn_voltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_voltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout P_CONTAINERLayout = new javax.swing.GroupLayout(P_CONTAINER);
        P_CONTAINER.setLayout(P_CONTAINERLayout);
        P_CONTAINERLayout.setHorizontalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(btn_voltar)
                .addContainerGap(556, Short.MAX_VALUE))
        );
        P_CONTAINERLayout.setVerticalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap(123, Short.MAX_VALUE)
                .addComponent(btn_voltar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(14, 14, 14))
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

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Estoque().setVisible(true);
            }
        });
    }

    public void listarProdutos() {

        String[] colunas = {"ID", "PRODUTO", "FABRICANTE", "VALOR UNITÁRIO", "QUANTIDADE DISPONÍVEL", "VALOR TOTAL"};

        DefaultTableModel modeloBloqueado = new DefaultTableModel(null, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // adiciona a configuracao para nao permitir editar dados diretos na tabela
        t_lista_produtos.setModel(modeloBloqueado);

        //esse comando permitira que a consulta realizada atualize a lista local
        this.listaProdutos = this.DAOestoque.selectAllProdutos();

        for (Produto produto : listaProdutos) {
            modeloBloqueado.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                produto.getFabricante().getNome(),
                produto.getValor_unitario(),
                produto.getEstoque().getQuantidade(),
                calculos.formatadorCasasDecimais(
                        produto.getEstoque().getQuantidade() * produto.getValor_unitario(), 
                        2
                ),
            });
        }
    }
    
    public void renderizaTelaInicial() {
        Inicio telaInicial = new Inicio();
            
        telaInicial.setVisible(true);
        
        this.setVisible(false);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel P_CONTAINER;
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JButton btn_voltar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JTable t_lista_produtos;
    // End of variables declaration//GEN-END:variables
}

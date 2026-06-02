package visual_interface;

import dao.DAOFaturamento;
import dao.DAOVendas;
import java.util.Arrays;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.Produto;
import model.Venda;
import utils.CalculosUtil;

public class Faturamento extends javax.swing.JFrame {
    
    DAOFaturamento dFaturamento = new DAOFaturamento();
    
    List<Venda> listaVendas;
    
    CalculosUtil calculos = new CalculosUtil();

    public Faturamento() {
        initComponents();
        
        listaVendas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelCabecalho = new javax.swing.JPanel();
        lbl_name_page_active = new javax.swing.JLabel();
        PainelContainer = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_vendas = new javax.swing.JTable();
        btn_voltar = new javax.swing.JButton();
        l_txt_faturamento = new javax.swing.JLabel();
        txt_valor_faturamento = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelCabecalho.setBackground(new java.awt.Color(60, 101, 207));
        PainelCabecalho.setForeground(new java.awt.Color(255, 255, 255));

        lbl_name_page_active.setBackground(new java.awt.Color(61, 70, 74));
        lbl_name_page_active.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_name_page_active.setForeground(new java.awt.Color(255, 255, 255));
        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Controle de Faturamento");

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

        l_txt_faturamento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        l_txt_faturamento.setText("Faturamento Total");

        txt_valor_faturamento.setText("R$ 0,00");

        javax.swing.GroupLayout PainelContainerLayout = new javax.swing.GroupLayout(PainelContainer);
        PainelContainer.setLayout(PainelContainerLayout);
        PainelContainerLayout.setHorizontalGroup(
            PainelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(PainelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_voltar)
                .addGap(505, 505, 505)
                .addGroup(PainelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(l_txt_faturamento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_valor_faturamento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(35, 35, 35))
        );
        PainelContainerLayout.setVerticalGroup(
            PainelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelContainerLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PainelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PainelContainerLayout.createSequentialGroup()
                        .addGap(0, 16, Short.MAX_VALUE)
                        .addComponent(btn_voltar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PainelContainerLayout.createSequentialGroup()
                        .addComponent(l_txt_faturamento, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_valor_faturamento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PainelCabecalho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PainelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PainelCabecalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PainelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_voltarActionPerformed
        renderizaTelaInicial();
    }//GEN-LAST:event_btn_voltarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Faturamento().setVisible(true);
            }
        });
    }
    
    public void renderizaTelaInicial() {
        Inicio telaInicial = new Inicio();
            
        telaInicial.setVisible(true);
        
        this.setVisible(false);
    }
    
    public void listaVendas() {
       
        listarProdutos();
    }
    
    public void listarProdutos() {

        String[] colunas = {
            "DATA VENDA",
            "NÚMERO VENDA", 
            "FABRICANTE", 
            "PRODUTO", 
            "CATEGORIA", 
            "VALOR UNITÁRIO", 
            "VALOR TOTAL"
        };

        DefaultTableModel modeloBloqueado = new DefaultTableModel(null, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // adiciona a configuracao para nao permitir editar dados diretos na tabela
        t_vendas.setModel(modeloBloqueado);
        
        //limpa a lista antes de preencher, para caso haja algo nela nao duplicar os valores
        //this.listaVendas.clear();
        
        //preenche a lista
        this.listaVendas = dFaturamento.selectAllVendas();

        for (Venda venda : listaVendas) {
            modeloBloqueado.addRow(new Object[]{
                venda.getData(),
                venda.getNumeroVenda(),
                venda.getFabricante().getNome(),
                venda.getProduto().getNome(),
                venda.getProduto().getCategoria(),
                venda.getProduto().getValor_unitario(),
                calculos.formatadorCasasDecimais(
                venda.getEstoque().getQuantidade() * venda.getProduto().getValor_unitario(), 
                        2
                ),
                
            }
                    
            );
            
            this.txt_valor_faturamento.setText("R$ " );
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PainelCabecalho;
    private javax.swing.JPanel PainelContainer;
    private javax.swing.JButton btn_voltar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel l_txt_faturamento;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JTable t_vendas;
    private javax.swing.JLabel txt_valor_faturamento;
    // End of variables declaration//GEN-END:variables
}

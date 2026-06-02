package visual_interface;

import enums.DatePatterns;
import formatters.DateFormatter;

public class Inicio extends javax.swing.JFrame {
    
    DateFormatter formatador = new DateFormatter();
    
    public Inicio() {
        initComponents();
        
        setExtendedState(
            CadastroFornecedor.MAXIMIZED_BOTH
        );
    
        l_data_hora.setText(formatador.dateTimeFormatter(DatePatterns.DATA_HORA_E_SEGUNDOS));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        P_CONTAINER = new javax.swing.JPanel();
        P_CONTAINER_MSG_INICIAL = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_vendas = new javax.swing.JButton();
        btn_cadastro = new javax.swing.JButton();
        btn_estoque = new javax.swing.JButton();
        btn_faturamento = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        l_data_hora = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        P_CONTAINER_MSG_INICIAL.setBackground(new java.awt.Color(60, 101, 207));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mercearia Lino");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Seja bem-vindo!");

        javax.swing.GroupLayout P_CONTAINER_MSG_INICIALLayout = new javax.swing.GroupLayout(P_CONTAINER_MSG_INICIAL);
        P_CONTAINER_MSG_INICIAL.setLayout(P_CONTAINER_MSG_INICIALLayout);
        P_CONTAINER_MSG_INICIALLayout.setHorizontalGroup(
            P_CONTAINER_MSG_INICIALLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINER_MSG_INICIALLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(P_CONTAINER_MSG_INICIALLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        P_CONTAINER_MSG_INICIALLayout.setVerticalGroup(
            P_CONTAINER_MSG_INICIALLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINER_MSG_INICIALLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        btn_vendas.setBackground(new java.awt.Color(77, 63, 184));
        btn_vendas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_vendas.setForeground(new java.awt.Color(255, 255, 255));
        btn_vendas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iVendas.png"))); // NOI18N
        btn_vendas.setText("Vendas");
        btn_vendas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btn_vendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_vendasActionPerformed(evt);
            }
        });

        btn_cadastro.setBackground(new java.awt.Color(154, 154, 255));
        btn_cadastro.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_cadastro.setForeground(new java.awt.Color(255, 255, 255));
        btn_cadastro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iCadastro.png"))); // NOI18N
        btn_cadastro.setText("Cadastro");
        btn_cadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cadastroActionPerformed(evt);
            }
        });

        btn_estoque.setBackground(new java.awt.Color(0, 0, 204));
        btn_estoque.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_estoque.setForeground(new java.awt.Color(255, 255, 255));
        btn_estoque.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iEstoque.png"))); // NOI18N
        btn_estoque.setText("Estoque");
        btn_estoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_estoqueActionPerformed(evt);
            }
        });

        btn_faturamento.setBackground(new java.awt.Color(230, 169, 76));
        btn_faturamento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btn_faturamento.setForeground(new java.awt.Color(255, 255, 255));
        btn_faturamento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/iFaturamento.png"))); // NOI18N
        btn_faturamento.setText("Faturamento");
        btn_faturamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_faturamentoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("O que deseja acessar agora?");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Selecione uma das opções ao lado:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 307, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        l_data_hora.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        l_data_hora.setText("20/05/2026 18:32");

        javax.swing.GroupLayout P_CONTAINERLayout = new javax.swing.GroupLayout(P_CONTAINER);
        P_CONTAINER.setLayout(P_CONTAINERLayout);
        P_CONTAINERLayout.setHorizontalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(P_CONTAINER_MSG_INICIAL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(P_CONTAINERLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, P_CONTAINERLayout.createSequentialGroup()
                                .addGap(0, 112, Short.MAX_VALUE)
                                .addComponent(l_data_hora, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(btn_estoque, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btn_cadastro, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                        .addComponent(btn_vendas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(btn_faturamento))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        P_CONTAINERLayout.setVerticalGroup(
            P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(P_CONTAINERLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(P_CONTAINER_MSG_INICIAL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(P_CONTAINERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(P_CONTAINERLayout.createSequentialGroup()
                        .addComponent(l_data_hora)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                        .addComponent(btn_vendas, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_cadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_estoque, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(btn_faturamento, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(P_CONTAINER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(P_CONTAINER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 56, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_cadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cadastroActionPerformed
       renderizaTelaCadastro();
    }//GEN-LAST:event_btn_cadastroActionPerformed

    private void btn_vendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_vendasActionPerformed
        renderizaTelaVendas();
    }//GEN-LAST:event_btn_vendasActionPerformed

    private void btn_estoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_estoqueActionPerformed
        renderizaTelaEstoque();
    }//GEN-LAST:event_btn_estoqueActionPerformed

    private void btn_faturamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_faturamentoActionPerformed
        renderizaTelaFaturamento();
    }//GEN-LAST:event_btn_faturamentoActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Inicio().setVisible(true);
            }
        });
    }
    
    public void renderizaTelaFaturamento() {
        Faturamento telaFaturamento = new Faturamento();
            
        telaFaturamento.setVisible(true);
        
        this.setVisible(false);
    }
    
    public void renderizaTelaVendas() {
        Vendas telaVendas = new Vendas();
            
        telaVendas.setVisible(true);
        
        this.setVisible(false);
    }
    
    public void renderizaTelaCadastro() {
        EscolhaCadastro telaCadastro = new EscolhaCadastro();
            
        telaCadastro.setVisible(true);
        
        this.setVisible(false);
    }
    
    public void renderizaTelaEstoque() {
        DadosEstoque telaEstoque = new DadosEstoque();
            
        telaEstoque.setVisible(true);
        
        this.setVisible(false);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel P_CONTAINER;
    private javax.swing.JPanel P_CONTAINER_MSG_INICIAL;
    private javax.swing.JButton btn_cadastro;
    private javax.swing.JButton btn_estoque;
    private javax.swing.JButton btn_faturamento;
    private javax.swing.JButton btn_vendas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel l_data_hora;
    // End of variables declaration//GEN-END:variables
}

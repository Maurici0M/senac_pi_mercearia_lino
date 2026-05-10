package visual_interface;

import conexao.ConexaoBD;
import enums.DatePatterns;
import formatters.DateFormatter;

public class HomeComponent extends javax.swing.JPanel {

    private final DateFormatter formatter = new DateFormatter();

    public final String txtNamePage = "Página Inicial";

    public final String txtTitlePage = formatter.dateTimeFormatter(
            DatePatterns.DATA
    );

    public final String[] btnNames = {
        "Produtos",
        "Vendas",
        "Estoque"
    };

    private void renamedTextsPage() {
        // configurando o valor das mensagens iniciais da pagina
        this.lbl_name_page_active.setText(
                this.txtNamePage
        );

        this.lbl_txt_title_page.setText(
                this.txtTitlePage
        );
    }

    private void renamedButtons() {

        this.btn_primary.setText(
                btnNames[0]
        );

        this.btn_secondary.setText(
                btnNames[1]
        );

        this.btn_tertiary.setText(
                btnNames[2]
        );
    }

    public void testeConexaco() {

       ConexaoBD connection = new ConexaoBD();
       
       connection.getConnection();

    }

    public HomeComponent() {
        initComponents();

        this.renamedTextsPage();

        this.renamedButtons();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_primary = new javax.swing.JButton();
        btn_secondary = new javax.swing.JButton();
        btn_tertiary = new javax.swing.JButton();
        lbl_name_page_active = new javax.swing.JLabel();
        lbl_txt_title_page = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        btn_primary.setText("BTN Primary");
        btn_primary.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_primaryActionPerformed(evt);
            }
        });

        btn_secondary.setText("BTN Secondary");
        btn_secondary.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_secondaryActionPerformed(evt);
            }
        });

        btn_tertiary.setText("BTN Tertiary");

        lbl_name_page_active.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name_page_active.setText("Nome da Página");

        lbl_txt_title_page.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_txt_title_page.setText("Mensagem de Boas-Vindas");

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btn_primary, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_secondary, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_tertiary, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1))
                    .addComponent(lbl_txt_title_page, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                    .addComponent(lbl_name_page_active, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_name_page_active)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_txt_title_page)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 103, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btn_primary)
                        .addGap(18, 18, 18)
                        .addComponent(btn_secondary)
                        .addGap(18, 18, 18)
                        .addComponent(btn_tertiary)
                        .addGap(29, 29, 29))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addContainerGap())))
        );

        lbl_txt_title_page.getAccessibleContext().setAccessibleName("titulo_da_pagina");
        lbl_txt_title_page.getAccessibleContext().setAccessibleDescription("");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_secondaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_secondaryActionPerformed

    }//GEN-LAST:event_btn_secondaryActionPerformed

    private void btn_primaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_primaryActionPerformed
        this.testeConexaco();
    }//GEN-LAST:event_btn_primaryActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        System.out.print(0);

    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_primary;
    private javax.swing.JButton btn_secondary;
    private javax.swing.JButton btn_tertiary;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel lbl_name_page_active;
    private javax.swing.JLabel lbl_txt_title_page;
    // End of variables declaration//GEN-END:variables
}

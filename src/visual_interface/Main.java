package visual_interface;

import javax.swing.JPanel;

public class Main extends javax.swing.JFrame {
    
    private void switchScreen(JPanel componentPage) {
        this.getContentPane().setLayout(new java.awt.BorderLayout());
        this.getContentPane().add(componentPage, java.awt.BorderLayout.CENTER);

        this.getContentPane().revalidate();
        this.getContentPane().repaint();
    }
    
    private void initHomeComponent() {
        HomeComponent homeComponent = new HomeComponent();
        
        switchScreen(
                homeComponent
        );
    }

    public Main() {
        initComponents();
        
        // fará com que ao abrir a aplicacao, a tela inicial já seja carregada
        this.initHomeComponent();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 897, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 460, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

package visual_interface;

public class Main {
    
    //chamara a pagina inicial
    public static void iniciarAplicacao() {
        Inicio inicio = new Inicio();
            
        inicio.setVisible(true);
    }
    
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(()-> {
            iniciarAplicacao();
        });
    }
}

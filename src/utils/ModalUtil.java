package utils;

import javax.swing.JOptionPane;
import java.awt.Component;

public class ModalUtil {
    
    public static void sucesso(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(
            pai, 
            mensagem, 
            "Sucesso", 
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    
    public static void erro(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(
            pai, 
            mensagem, 
            "Erro", 
            JOptionPane.ERROR_MESSAGE
        );
    }

    
    public static void alerta(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(
            pai, 
            mensagem, 
            "Aviso", 
            JOptionPane.WARNING_MESSAGE
        );
    }
    
    
}

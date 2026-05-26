package utils;

public class ValidadorNumericoUtil extends javax.swing.JFrame {

    public double vDouble(String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            //ModalUtil.alerta(this, "Verifique os campos numéricos e tente cadastrar novamente!");
            return -1.0;
        }
    }

    public int vInteiro(String texto) {
        try {
            return Integer.parseInt(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            //ModalUtil.alerta(this, "Verifique os campos numéricos e tente cadastrar novamente!");
            return -1;
        }
    }

    public float vFloat(String texto) {
        try {
            return Float.parseFloat(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            //ModalUtil.alerta(this, "Verifique os campos numéricos e tente cadastrar novamente!");
            return -1;
        }
    }

    public boolean vErro(String... campos) {
        
        for (String texto : campos) {
            if (texto == null || texto.trim().isEmpty()) {
                return false;
            }

            try {
                double valor = Double.parseDouble(texto.trim().replace(",", "."));

                if (valor <= 0) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

}

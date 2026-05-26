package utils;

import java.util.Locale;

public class CalculosUtil {
    
    public String formatadorCasasDecimais(Double valor, int nCasas) {
        
        //deixar essa linha para evitar que trave a aplicacao por null pointer
        if(valor < 0 || valor == null) {
            valor = 0.0;
        }
        
        String regra = "%." + nCasas + "f";
        
        return 
                String.format(
                        new Locale("pt", "BR"), 
                        regra, 
                        valor
                ).trim();
    }
    
}

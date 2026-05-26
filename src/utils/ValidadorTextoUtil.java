
package utils;


public class ValidadorTextoUtil {
    
    public boolean validaString(String txt) {
        
        if(txt.isEmpty() || txt.length() < 3) {
            return false;
        } else {
            return true;
        }
    }
    
}

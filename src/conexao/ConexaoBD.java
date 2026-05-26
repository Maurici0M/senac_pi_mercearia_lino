package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import utils.ModalUtil;

public class ConexaoBD extends javax.swing.JFrame {
    public Connection getConnection () {
        try {
            String endereco = "jdbc:mysql://localhost:3306/db_mercearia_lino";
            String usuario = "db_senac_pi";
            String senha = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conectar = DriverManager.getConnection(endereco, usuario, senha);
            
            System.out.println("Conexão realizada com sucesso!");
            
            return 
                conectar;
        }
        
        catch (Exception e){
            System.out.println("Erro ao se conectar! " + e);
            
            ModalUtil.erro(
                    this, 
                    "Erro ao se conectar ao BD! ::( Verifique os dados de entrada ao servidos."
            );
        }
        
        return null;
    }
  
}

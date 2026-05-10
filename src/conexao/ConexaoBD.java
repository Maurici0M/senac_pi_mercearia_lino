package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBD {
    public Connection getConnection () {
        try {
            String endereco = "jdbc:mysql://localhost:3307/db_mercearia_lino";
            String usuario = "root";
            String senha = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conectar = DriverManager.getConnection(endereco, usuario, senha);
            
            System.out.println("Conexão realizada com sucesso!");
            
            return 
                    conectar;
            
        }
        
        catch (Exception e){
            System.out.println("Erro ao se conectar! " + e);
        }
        
        return null;
    }
  
}

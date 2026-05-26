package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Estoque;
import model.Fabricante;
import model.Produto;
import model.Telefone;

public class DAOEstoque {
    
    private ConexaoBD conexao;
    private Connection sqlConnection;

    public DAOEstoque() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }
    
    public List<Produto> selectAllProdutos() {
        
        String sqlSelectProdutos = 
                "SELECT * FROM produto AS p " + 
                "INNER JOIN estoque AS e " + 
                "INNER JOIN fabricante AS f " +
                "WHERE p.id = e.fk_id_produto;";
        
        List<Produto> listaProdutos = new ArrayList<Produto>();
        
        try {
            PreparedStatement stmlListaFabricante = this.sqlConnection.prepareStatement(
                    sqlSelectProdutos
            );

            ResultSet rs = stmlListaFabricante.executeQuery();
            
            while (rs.next()) {

                Produto produto = new Produto(
                        rs.getInt("p.id"),
                        rs.getString("p.nome"),
                        rs.getDouble("p.valor_unitario"),
                        rs.getString("p.categoria"),
                        rs.getFloat("p.quantidade_medida")
                );
                
                
                Estoque estoque = new Estoque(
                        rs.getInt("e.id"),
                        rs.getInt("e.fk_id_produto"),
                        rs.getInt("e.quantidade"),
                        rs.getDate("e.data_vencimento"),
                        rs.getDate("e.data_atualizacao")
                );
                
                Fabricante fabricante = new Fabricante(
                        rs.getString("f.nome"),
                        rs.getString("f.site")
                );
                
                //adicionando os dados de estoque no produto para eles ficarem disponiveis na lista
                produto.setEstoque(estoque);
                
                produto.setFabricante(fabricante);
                
                listaProdutos.add(produto);
            }
            
            rs.close();
        }
        
        catch(SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }
        
        for(Produto produto: listaProdutos) {
            System.out.println("Teste: " + produto.getNome());
            
            System.out.println("Teste: " + produto.getId());
        }
        
        return listaProdutos;
    }
    
}

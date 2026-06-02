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
import model.Venda;

public class DAOFaturamento {
    private ConexaoBD conexao;
    private Connection sqlConnection;
    
    public DAOFaturamento() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }


    public List<Venda> selectAllVendas() {
        String sqlSelectVendas = 
                "SELECT * " +
                /*+
                "v.numero_venda AS numero_venda, " 
                +
                "f.nome AS fabricante, " 
                +
                "p.nome AS produto, " 
                +
                "p.categoria AS categoria, " 
                +
                "e.quantidade AS quantidade, " 
                +
                "p.valor_unitario AS valor_unitario " 
                +*/
                "FROM venda AS v " 
                +
                "INNER JOIN produto AS p " 
                +
                "INNER JOIN FABRICANTE AS f " 
                +
                "INNER JOIN estoque AS e " 
                +
                "WHERE f.id = p.fk_id_fabricante " 
                +
                "AND v.fk_id_produto AND e.fk_id_produto = p.id;";
        
        List<Venda> listaVendas = new ArrayList<>();
        
        try {
            PreparedStatement stmlListaVendas = this.sqlConnection.prepareStatement(
                    sqlSelectVendas
            );

            ResultSet rs = stmlListaVendas.executeQuery();

            while (rs.next()) {
                
                Venda venda = new Venda(
                        rs.getInt("v.id"),
                        rs.getInt("v.numero_venda"),
                        rs.getInt("v.fk_id_produto"),
                        rs.getInt("v.quantidade"),
                        rs.getDate("v.data_venda")
                );

                Produto produto = new Produto(
                        rs.getInt("p.id"),
                        rs.getString("p.nome"),
                        rs.getDouble("p.valor_unitario"),
                        rs.getString("p.categoria"),
                        rs.getInt("p.fk_id_fabricante"),
                        rs.getString("p.unidade_medida"),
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
                        rs.getInt("f.id"),
                        rs.getString("f.nome"),
                        rs.getString("f.site")
                );

                //adicionando os dados para eles ficarem disponiveis na lista
                venda.setEstoque(estoque);

                venda.setFabricante(fabricante);
                
                venda.setProduto(produto);

                listaVendas.add(venda);
            }

            rs.close();
        } 
        
        catch (SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }

        return listaVendas;
        
    }
    
}

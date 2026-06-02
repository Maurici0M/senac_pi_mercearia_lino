package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Date;
import utils.ModalUtil;

public class DAOVendas extends javax.swing.JFrame {

    private ConexaoBD conexao;
    private Connection sqlConnection;

    public DAOVendas() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }

    public void insertItemVenda(int numeroVenda, int idProduto, int qtd) throws SQLException {
        String sqlVenda = "INSERT INTO venda(data_venda, numero_venda, fk_id_produto, quantidade) VALUES (?, ?, ?, ?)";
        String sqlEstoque = "UPDATE estoque SET quantidade = quantidade - ? WHERE fk_id_produto = ?";

        Date data = new Date();
        
        
        try (
                PreparedStatement psVenda = sqlConnection.prepareStatement(sqlVenda);
                PreparedStatement psEstoque = sqlConnection.prepareStatement(sqlEstoque)
            ) {
            
            sqlConnection.setAutoCommit(false);
            
            psVenda.setDate(1, new java.sql.Date(data.getTime()));
            psVenda.setInt(2, numeroVenda);
            psVenda.setInt(3, idProduto);
            psVenda.setInt(4, qtd);
            psVenda.executeUpdate();

            psEstoque.setInt(1, qtd);
            psEstoque.setInt(2, idProduto);
            psEstoque.executeUpdate();
            
            sqlConnection.commit();
        } 
        
        catch(SQLException e) {
             System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
            
            ModalUtil.erro(
                    this,
                    "Ops! Houve um erro ao cadastrar a Venda. Tente novamente, e caso persista, reporte o erro."
            );
        }
    }

    public void selectVendas() {
    
    }
}

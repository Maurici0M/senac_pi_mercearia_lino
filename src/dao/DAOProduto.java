package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import model.Produto;
import utils.ModalUtil;

public class DAOProduto extends javax.swing.JFrame {
    private ConexaoBD conexao;
    private Connection sqlConnection;
    LocalDateTime dataAtual = LocalDateTime.now();
    
    public DAOProduto() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }
    
    public void insertDadosProduto(Produto produto, int quantidade_produto) {
        
        String sqlInsertDadosProduto = 
                "INSERT INTO produto(nome, valor_unitario, categoria, fk_id_fabricante, unidade_medida, quantidade_medida) " +
                " VALUES (?, ?, ?, ?, ?, ?) ;";
        
        String sqlInsertDadosEstoque = 
                "INSERT INTO estoque(fk_id_produto, quantidade, data_vencimento, data_atualizacao) "
                +
                "VALUES (?, ?, ?, ?) ;";

        try {
            sqlConnection.setAutoCommit(false);
            
            PreparedStatement stmlProduto = this.sqlConnection.prepareStatement(
                    sqlInsertDadosProduto,
                    Statement.RETURN_GENERATED_KEYS
            );
            
            stmlProduto.setString(1, produto.getNome());
            stmlProduto.setDouble(2, produto.getValor_unitario());
            stmlProduto.setString(3, produto.getCategoria().toString());
            stmlProduto.setInt(4, produto.getFk_id_fabricante());
            stmlProduto.setString(5, produto.getUnidadeMedida().toString());
            stmlProduto.setDouble(6, produto.getQuantidade_medida());
            
            stmlProduto.executeUpdate();
            
            // capturando o ID gerado que foi auto_incrementado
            ResultSet rs = stmlProduto.getGeneratedKeys();

            int idProduto = -1;

            if (rs.next()) {
                idProduto = rs.getInt(1);
                System.out.println("Sucesso ao capturar o ID do telefone: " + idProduto);
            } 
            
            else {
                throw new SQLException("Falha ao obter ID do telefone.");
            }
            
            
            
            PreparedStatement stmlEstoque = this.sqlConnection.prepareStatement(
                sqlInsertDadosEstoque
            );
            
            stmlEstoque.setInt(1, idProduto);
            stmlEstoque.setInt(2, quantidade_produto);
            stmlEstoque.setDate(3, null);
            stmlEstoque.setObject(4, this.dataAtual);
            
            stmlEstoque.executeUpdate();
            
            
            sqlConnection.commit();
            
            ModalUtil.sucesso(
                    this,
                    "Produto cadastrado com sucesso! :)"
            );
        }
        
        catch(SQLException e) {
             System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
            
            ModalUtil.erro(
                    this,
                    "Ops! Houve um erro ao cadastrar o Produto. Tente novamente, e caso persista, reporte o erro."
            );
        }
    }
    
    public void deleteDadosProduto( ) {
        String sqlDeleteProduto = "DELETE FROM produto WHERE id = ?;";
        
        
        
    }
    
}

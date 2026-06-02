package dao;

import conexao.ConexaoBD;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import model.Fabricante;
import model.Telefone;
import utils.ModalUtil;

public class DAOFabricante extends javax.swing.JFrame {

    private ConexaoBD conexao;
    private Connection sqlConnection;

    public DAOFabricante() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }

    public void insert_dados_fabricante(
            Telefone telefone,
            Fabricante fabricante
    ) {
        String sqlInsertTelefone = "INSERT INTO telefone " + "(numero_primario, numero_secundario)" + " VALUES(?, ?)";

        String sqlInsertFabricante = "INSERT INTO fabricante" + "(nome, fk_id_telefone, site)" + "VALUES(?, ?, ?)";

        try {
            //dados do telefone
            sqlConnection.setAutoCommit(false);

            PreparedStatement stmlTelefone = this.sqlConnection.prepareStatement(
                    sqlInsertTelefone,
                    Statement.RETURN_GENERATED_KEYS
            );

            stmlTelefone.setString(1, telefone.getNumero_primario());
            stmlTelefone.setString(2, telefone.getNumero_secundario());

            stmlTelefone.executeUpdate();

            // capturando o ID gerado que foi auto_incrementado
            ResultSet rs = stmlTelefone.getGeneratedKeys();

            int idTelefone;

            if (rs.next()) {
                idTelefone = rs.getInt(1);
                System.out.println("Sucesso ao capturar o ID do telefone: " + idTelefone);
            } else {
                throw new SQLException("Falha ao obter ID do telefone.");
            }

            stmlTelefone.close();

            //inserindo os dados do fabricante
            PreparedStatement stmlFabricante = sqlConnection.prepareStatement(sqlInsertFabricante);

            stmlFabricante.setString(1, fabricante.getNome());
            stmlFabricante.setInt(2, idTelefone);
            stmlFabricante.setString(3, fabricante.getSite());

            stmlFabricante.executeUpdate();
            stmlFabricante.close();

            sqlConnection.commit();

            System.out.println("Dados completos do fabricante adicionados com sucesso!");

            System.out.println("Sucesso ao enviar os dados!");
            
            ModalUtil.sucesso(
                    this,
                    "Fabricante cadastrado com sucesso! :)"
            );
        } 
        
        catch (SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }

    }

    public List<Fabricante> select_all_fabricante() {
        String sqlSelectFabricante
                = "SELECT fabricante.id, fabricante.nome, fabricante.site, fabricante.fk_id_telefone, telefone.id, telefone.numero_primario, telefone.numero_secundario "
                + "FROM fabricante "
                + "INNER JOIN telefone ON fabricante.fk_id_telefone = telefone.id ORDER BY fabricante.id DESC;";

        List<Fabricante> listaFabricante = new ArrayList();

        try {
            PreparedStatement stmlListaFabricante = this.sqlConnection.prepareStatement(
                    sqlSelectFabricante
            );

            ResultSet rs = stmlListaFabricante.executeQuery();

            while (rs.next()) {
                Telefone telefone = new Telefone(
                        rs.getInt("id"),
                        rs.getString("numero_primario"),
                        rs.getString("numero_secundario")
                );

                Fabricante fabricante = new Fabricante(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("fk_id_telefone"),
                        rs.getString("site")
                );

                fabricante.setTelefone(telefone);

                listaFabricante.add(fabricante);
            }

            rs.close();

            stmlListaFabricante.close();

        } catch (SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }

        return listaFabricante;
    }

    public void update_dados_fabricante(
            Fabricante fabricante,
            Telefone telefone
    ) {
        String sqlUpdateDados
                = "UPDATE fabricante, telefone "
                + "SET fabricante.nome = ?, "
                + "telefone.numero_primario = ?, "
                + "telefone.numero_secundario = ?, "
                + "fabricante.site = ? "
                + "WHERE fabricante.fk_id_telefone = telefone.id AND fabricante.id = ?;";

        try {
            PreparedStatement stmlAtualizarDados = this.sqlConnection.prepareStatement(
                    sqlUpdateDados
            );
            
            stmlAtualizarDados.setString(1, fabricante.getNome());
            stmlAtualizarDados.setString(2, telefone.getNumero_primario());
            stmlAtualizarDados.setString(3, telefone.getNumero_secundario());
            stmlAtualizarDados.setString(4, fabricante.getSite());
            stmlAtualizarDados.setInt(5, fabricante.getId());
            
            stmlAtualizarDados.execute();
            
            ModalUtil.sucesso(
                    this, 
                    "Cadastro do Fabricante atualizado com sucesso! :)"
            );
            
            stmlAtualizarDados.close();
            
        } catch (SQLException e) {
            ModalUtil.erro(
                    this, 
                    "Erro ao enviar os dados no MYSQL! :( "
            );
            
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }
    }
    
    public void delete_dados_fabricante(int idFabricante, int idTelefone) {
        String sqlDeleteFabricante = 
                "DELETE FROM fabricante " 
                + 
                "WHERE fabricante.id = ?;";
        
        String sqlDeleteTelefone = 
                "DELETE FROM telefone " 
                + 
                "WHERE telefone.id = ?;";
        
        String sqlDeleteProduto = 
                "DELETE FROM produto " 
                + 
                "WHERE fk_id_fabricante = ?";

        try {
            this.sqlConnection.setAutoCommit(false);
            
            //deletando todos os produtos atrelados ao fabricante para nao travar o comando sql
            PreparedStatement stmlDeletarProdutosFabricante = this.sqlConnection.prepareStatement(
                    sqlDeleteProduto
            );
            
            stmlDeletarProdutosFabricante.setInt(1, idFabricante);
            stmlDeletarProdutosFabricante.executeUpdate();
            
            //deletando fabricante para nao bugar na chave estrangeira
            PreparedStatement stmlDeletarDadosFabricante = this.sqlConnection.prepareStatement(
                    sqlDeleteFabricante
            );
            
            stmlDeletarDadosFabricante.setInt(1, idFabricante);
            stmlDeletarDadosFabricante.executeUpdate();
            
            
            //deletando telefone do fabricante
            PreparedStatement stmlDeletarDadosTelefone = this.sqlConnection.prepareStatement(
                    sqlDeleteTelefone
            );
            
            stmlDeletarDadosTelefone.setInt(1, idTelefone);
            stmlDeletarDadosTelefone.executeUpdate();
            
            //fechando as conexoes
            this.sqlConnection.commit();
            this.sqlConnection.setAutoCommit(true);
            
            ModalUtil.sucesso(
                    this, 
                    "Dados do Fabricante deletados com sucesso! Caso queira, poderar cadastrá-lo novamente. :)"
            );
            
        }
        
        catch(SQLException e) {
            ModalUtil.erro(
                    this, 
                    "Mil desculpas! Ocorreu um erro ao excluir os dados. Por favor, tente novamente, e se persistir, reporte esse erro."
            );
            
            System.out.println("erro: " + e.getMessage());
        }
    }

}

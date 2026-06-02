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
import utils.ModalUtil;

public class DAOEstoque extends javax.swing.JFrame {

    private ConexaoBD conexao;
    private Connection sqlConnection;

    public DAOEstoque() {
        this.conexao = new ConexaoBD();
        this.sqlConnection = this.conexao.getConnection();
    }

    public List<Produto> selectAllProdutos() {

        String sqlSelectProdutos
                = "SELECT * FROM produto AS p "
                + "INNER JOIN estoque AS e ON p.id = e.fk_id_produto "
                + "INNER JOIN fabricante AS f ON p.fk_id_fabricante = f.id ORDER BY p.nome ASC; ";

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
                        rs.getString("f.nome"),
                        rs.getString("f.site")
                );

                //adicionando os dados de estoque no produto para eles ficarem disponiveis na lista
                produto.setEstoque(estoque);

                produto.setFabricante(fabricante);

                listaProdutos.add(produto);
            }

            rs.close();
        } catch (SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());
        }

        for (Produto produto : listaProdutos) {
            System.out.println("Teste: " + produto.getNome());

            System.out.println("Teste: " + produto.getId());
        }

        return listaProdutos;
    }

    public void deletProduto(int id_estoque, int id_produto) {

        String sqlDeleteEstoque = "DELETE FROM estoque WHERE id = ?";
        String sqlDeleteProduto = "DELETE FROM produto WHERE id = ?";

        try {
            sqlConnection.setAutoCommit(false);

            PreparedStatement stmlEstoque = this.sqlConnection.prepareStatement(
                    sqlDeleteEstoque
            );

            stmlEstoque.setInt(1, id_estoque);

            stmlEstoque.execute();

            PreparedStatement stmlProduto = this.sqlConnection.prepareStatement(
                    sqlDeleteProduto
            );

            stmlProduto.setInt(1, id_produto);

            stmlProduto.executeUpdate();

            sqlConnection.commit();

            ModalUtil.sucesso(
                    this,
                    "Produto removido do estoque com sucesso! :)"
            );
        } catch (SQLException e) {
            System.out.println("Erro ao enviar os dados no MYSQL! :( " + e.getMessage());

            ModalUtil.erro(
                    this,
                    "Ops! Houve um erro ao excluir o Produto. Tente novamente, e caso persista, reporte o erro."
            );
        }
    }

    public void updateProduto(Produto produto) {
        String sqlUpdateDados = "UPDATE produto p, estoque e "
                + "SET p.nome = ?, "
                + "p.valor_unitario = ?, "
                + "p.categoria = ?, "
                + "p.unidade_medida = ?, "
                + "p.quantidade_medida = ?, "
                + "e.quantidade = ?, "
                + "e.data_atualizacao = ? "
                + "WHERE p.id = e.fk_id_produto AND p.id = ?;";

        try {
            PreparedStatement stmlAtualizarDados = this.sqlConnection.prepareStatement(
                    sqlUpdateDados
            );

            stmlAtualizarDados.setString(1, produto.getNome());
            stmlAtualizarDados.setDouble(2, produto.getValor_unitario());
            stmlAtualizarDados.setString(3, produto.getCategoria());
            stmlAtualizarDados.setString(4, produto.getUnidadeMedida());
            stmlAtualizarDados.setFloat(5, produto.getQuantidade_medida()); // Ajustado
            stmlAtualizarDados.setInt(6, produto.getEstoque().getQuantidade()); // Ajustado
            stmlAtualizarDados.setDate(7, new java.sql.Date(produto.getEstoque().getDataAtualizacao().getTime())); // Ajustado
            stmlAtualizarDados.setInt(8, produto.getId()); // O WHERE final

            stmlAtualizarDados.executeUpdate();

            ModalUtil.sucesso(
                    this,
                    "Estoque atualizado com sucesso! :)"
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

}

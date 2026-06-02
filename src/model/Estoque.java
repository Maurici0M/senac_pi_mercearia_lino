package model;

import java.util.Date;

public class Estoque {

    private int id;
    private int fk_id_produto;
    private int quantidade;
    private Date data_vencimento;
    private Date dataAtualizacao;
    
    private Fabricante fabricante;

    //CONSTRUTOR
    public Estoque(
            int id, 
            int fk_id_produto, 
            int quantidade,
            Date data_vencimento, 
            Date dataAtualizacao
    ) {
        this.id = id;
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
        this.data_vencimento = data_vencimento;
        this.dataAtualizacao = dataAtualizacao;
    }
    
    public Estoque(
            int fk_id_produto, 
            int quantidade,
            Date dataAtualizacao
    ) {
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
        this.dataAtualizacao = dataAtualizacao;
    }

    //GETTER
    public Fabricante getFabricante() {
        return fabricante;
    }
    
    public int getId() {
        return id;
    }

    public int getFk_id_produto() {
        return fk_id_produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Date getData_vencimento() {
        return data_vencimento;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    //SETTER
    public Fabricante setFabricante(Fabricante fabricante) {
        return this.fabricante = fabricante;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setFk_id_produto(int fk_id_produto) {
        this.fk_id_produto = fk_id_produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setData_vencimento(Date data_vencimento) {
        this.data_vencimento = data_vencimento;
    }

    public void setDataAtualizacao(Date dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

}

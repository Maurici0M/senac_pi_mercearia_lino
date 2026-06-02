package model;

import java.util.Date;

public class Venda {

    private int id;
    private int fk_id_produto;
    private int quantidade;
    private int numero_venda;
    private Date data_venda;
    
    private Produto produto;
    private Estoque estoque;
    private Fabricante fabricante;

    //CONSTRUTOR
    public Venda(int id, int fk_id_produto, int quantidade) {
        this.id = id;
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
    }
    
    public Venda(int id, int numero_venda, int fk_id_produto, int quantidade) {
        this.numero_venda = numero_venda;
        this.id = id;
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
    }
    
    public Venda(
            int id, 
            int numero_venda, 
            int fk_id_produto, 
            int quantidade,
            Date data_venda
    ) {
        this.numero_venda = numero_venda;
        this.id = id;
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
        this.data_venda = data_venda;
    }

    //GETTER
    public int getId() {
        return id;
    }
    
    public int getNumeroVenda() {
        return this.numero_venda;
    }

    public int getFk_id_produto() {
        return fk_id_produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
    
    public Date getData() {
        return this.data_venda;
    }
    
    public Produto getProduto() {
        return this.produto;
    }
    
    public Estoque getEstoque() {
        return this.estoque;
    }
    
    public Fabricante getFabricante(){
        return this.fabricante;
    }

    //SETTER
    public void setId(int id) {
        this.id = id;
    }
    
    public int setNumeroVenda(int nVenda) {
        return this.numero_venda = nVenda;
    }

    public void setFk_id_produto(int fk_id_produto) {
        this.fk_id_produto = fk_id_produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    
    public Date setData(Date data) {
        return this.data_venda = data;
    }
    
    public Produto setProduto(Produto produto) {
        return this.produto = produto;
    }
    
    public Estoque setEstoque(Estoque estoque) {
        return this.estoque = estoque;
    }
    
    public Fabricante setFabricante(Fabricante fabricante){
        return this.fabricante = fabricante;
    }

}

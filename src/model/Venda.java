package model;

public class Venda {

    private int id;
    private int fk_id_produto;
    private int quantidade;

    //CONSTRUTOR
    public Venda(int id, int fk_id_produto, int quantidade) {
        this.id = id;
        this.fk_id_produto = fk_id_produto;
        this.quantidade = quantidade;
    }

    //GETTER
    public int getId() {
        return id;
    }

    public int getFk_id_produto() {
        return fk_id_produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    //SETTER
    public void setId(int id) {
        this.id = id;
    }

    public void setFk_id_produto(int fk_id_produto) {
        this.fk_id_produto = fk_id_produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

}

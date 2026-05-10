package model;

import enums.ProductCategory;
import enums.ProductUnitOfMeasure;

public class Produto {

    private int id;
    private String nome;
    private double valor_unitario;
    private ProductCategory categoria;
    private int fk_id_fabricante;
    private ProductUnitOfMeasure unidade_medida;
    private float quantidade_medida;

    //Construtor PADRAO Exposto
    public Produto() {
    
    }
    
    //Construtor PREENCHIDO
    public Produto(
            int id, 
            String nome, 
            double valor_unitario,
            ProductCategory categoria, 
            float quantidade_medida
    ) {
        this.id = id;
        this.nome = nome;
        this.valor_unitario = valor_unitario;
        this.categoria = categoria;
        this.quantidade_medida = quantidade_medida;
    }

    //Getters
    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public double getValor_unitario() {
        return this.valor_unitario;
    }

    public ProductCategory getCategoria() {
        return this.categoria;
    }

    public float quantidade_medida() {
        return this.quantidade_medida;
    }

    //Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor_unitario(double valor_unitario) {
        this.valor_unitario = valor_unitario;
    }

    public void setCategoria(ProductCategory categoria) {
        this.categoria = categoria;
    }

    public void setQuantidade_medida(float quantidade_medida) {
        this.quantidade_medida = quantidade_medida;
    }

}

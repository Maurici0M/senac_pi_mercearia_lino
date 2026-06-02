package model;

import enums.ProductCategory;
import enums.ProductUnitOfMeasure;

public class Produto {

    private int id;
    private String nome;
    private double valor_unitario;
    private String categoria;
    private int fk_id_fabricante;
    private String unidade_medida;
    private float quantidade_medida;

    private Estoque estoque;

    private Fabricante fabricante;

    //Construtor PADRAO Exposto
    public Produto() {

    }

    //Construtor PREENCHIDO
    public Produto(
            int id,
            String nome,
            double valor_unitario,
            String categoria,
            float quantidade_medida
    ) {
        this.id = id;
        this.nome = nome;
        this.valor_unitario = valor_unitario;
        this.categoria = categoria;
        this.quantidade_medida = quantidade_medida;
    }

    public Produto(
            String nome,
            double valor_unitario,
            String categoria,
            int fk_id_fabricante,
            String unidade_medida,
            float quantidade_medida
    ) {
        this.nome = nome;
        this.valor_unitario = valor_unitario;
        this.categoria = categoria;
        this.fk_id_fabricante = fk_id_fabricante;
        this.unidade_medida = unidade_medida;
        this.quantidade_medida = quantidade_medida;
    }

    public Produto(
            int id,
            String nome,
            double valor_unitario,
            String categoria,
            int fk_id_fabricante,
            String unidade_medida,
            float quantidade_medida
    ) {
        this.id = id;
        this.nome = nome;
        this.valor_unitario = valor_unitario;
        this.categoria = categoria;
        this.fk_id_fabricante = fk_id_fabricante;
        this.unidade_medida = unidade_medida;
        this.quantidade_medida = quantidade_medida;
    }

    //Getters
    public Fabricante getFabricante() {
        return fabricante;
    }

    public Estoque getEstoque() {
        return this.estoque;
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getUnidadeMedida() {
        return this.unidade_medida;
    }

    public double getValor_unitario() {
        return this.valor_unitario;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public float getQuantidade_medida() {
        return this.quantidade_medida;
    }

    public int getFk_id_fabricante() {
        return this.fk_id_fabricante;
    }

    //Setters
    public Fabricante setFabricante(Fabricante fabricante) {
        return this.fabricante = fabricante;
    }

    public Estoque setEstoque(Estoque estoque) {
        return this.estoque = estoque;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor_unitario(double valor_unitario) {
        this.valor_unitario = valor_unitario;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setQuantidade_medida(float quantidade_medida) {
        this.quantidade_medida = quantidade_medida;
    }

    public int setFk_id_fabricante(int id) {
        return this.fk_id_fabricante = id;
    }

    public String setUnidadeMedida(String unidade_medida) {
        return this.unidade_medida = unidade_medida;
    }

    @Override
    public String toString() {
        return this.nome; // O ComboBox usará isso para exibir na interface
    }

}

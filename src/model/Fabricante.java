package model;

public class Fabricante {

    private int id;
    private String nome;
    private int fk_id_telefone;
    private String site;

    private Telefone telefone;

    //CONSTRUTOR
    public Fabricante() {

    }

    public Fabricante(int id, String nome, String site) {
        this.id = id;
        this.nome = nome;
        this.site = site;
    }

    public Fabricante(int id, String nome, int fk_id_telefone, String site) {
        this.id = id;
        this.nome = nome;
        this.fk_id_telefone = fk_id_telefone;
        this.site = site;
    }

    public Fabricante(String nome, int fk_id_telefone, String site) {
        this.nome = nome;
        this.fk_id_telefone = fk_id_telefone;
        this.site = site;
    }

    public Fabricante(String nome, String site) {
        this.nome = nome;
        this.site = site;
    }

    //GETTER
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getFk_id_telefone() {
        return fk_id_telefone;
    }

    public String getSite() {
        return site;
    }

    public Telefone getTelefone() {
        return telefone;
    }

    //SETTER
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setFk_id_telefone(int fk_id_telefone) {
        this.fk_id_telefone = fk_id_telefone;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public void setTelefone(Telefone telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return this.nome; // Isso faz o ComboBox mostrar o nome na tela, mas guardar o objeto inteiro por trás
    }

}

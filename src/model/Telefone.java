package model;

public class Telefone {

    private int id;
    private String numero_primario;
    private String numero_secundario;

    //CONSTRUTOR
    public Telefone() {

    }

    public Telefone(int id, String numero_primario, String numero_secundario) {
        this.id = id;
        this.numero_primario = numero_primario;
        this.numero_secundario = numero_secundario;
    }

    public Telefone(String numero_primario, String numero_secundario) {
        this.numero_primario = numero_primario;
        this.numero_secundario = numero_secundario;
    }

    public Telefone(String numero_primario) {
        this.numero_primario = numero_primario;
    }

    //GETTER
    public int getId() {
        return id;
    }

    public String getNumero_primario() {
        return numero_primario;
    }

    public String getNumero_secundario() {
        return numero_secundario;
    }

    //SETTER
    public void setId(int id) {
        this.id = id;
    }

    public void setNumero_primario(String numero_primario) {
        this.numero_primario = numero_primario;
    }

    public void setNumero_secundario(String numero_secundario) {
        this.numero_secundario = numero_secundario;
    }

}

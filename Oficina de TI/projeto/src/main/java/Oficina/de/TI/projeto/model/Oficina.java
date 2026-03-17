package Oficina.de.TI.projeto.model;

public class Oficina {

    private int id;
    private String tipo;
    private String marca;
    private String defeito;

    public Oficina(int id, String tipo, String marca, String defeito) {
        this.id = id;
        this.tipo = tipo;
        this.marca = marca;
        this.defeito = defeito;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getDefeito() {
        return defeito;
    }

    public void setDefeito(String defeito) {
        this.defeito = defeito;
    }
}
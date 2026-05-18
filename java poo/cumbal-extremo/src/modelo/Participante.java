package modelo;

public class Participante {

    private String nombreCompleto;
    private String documento;
    private int edad;
    private double peso;
    private double valorSeguro;

    public Participante(String nombreCompleto, String documento, int edad, double peso, double valorSeguro) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.edad = edad;
        this.peso = peso;
        this.valorSeguro = valorSeguro;
    }


    public String getNombreCompleto() { return nombreCompleto; }
    public String getDocumento()      { return documento; }
    public int getEdad()              { return edad; }
    public double getPeso()           { return peso; }
    public double getValorSeguro()    { return valorSeguro; }


}

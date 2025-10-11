package classes;

public class Carro {
    private String marca;
    private String modelo;
    private int anoDeLancamento;

    // Construtor que recebe os dados no momento da criação
    public Carro(String marca, String modelo, int anoDeLancamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoDeLancamento = anoDeLancamento;
    }

    public void mostrarDados() {
        System.out.println("Marca: " + marca + "\nModelo: " + modelo + "\nAno de Lançamento: " + anoDeLancamento);
    }
}

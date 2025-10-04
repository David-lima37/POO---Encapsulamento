package classes;

public class Moto {
    private String marca;
    private String modelo;
    private String cor;
    private int anoDeLancamento;

    public void setMarca(String marca) {this.marca = marca;}
    public String getMarca() {return marca;}

    public void setModelo(String modelo) {this.modelo = modelo;}
    public String getModelo() {return modelo;}

    public void setCor(String cor) {this.cor = cor;}
    public String getCor() {return cor;}

    public void setAnoDeLancamento(int anoDeLancamento) {this.anoDeLancamento = anoDeLancamento;}
    public int getAnodeLancamento() {return anoDeLancamento;}




    public void Ronco() {
        System.out.println( "Cortando de giro: VRUMM VRUUUUMMMMMM!!!!");
    }

    public void mostrarDados() {
        System.out.println("Marca: " + marca + "\nModelo: " + modelo + "\nAnoDeLançamento: " + anoDeLancamento);
    }
}

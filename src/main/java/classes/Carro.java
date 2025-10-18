package classes;

public class Carro extends Automovel {

    // Construtor
    public Carro(String nome, String marca, String modelo, int anoDeLancamento) {
        super(nome, marca, modelo, anoDeLancamento);
    }

    @Override
    public void emitirSom() {
        System.out.println("Ronco do Carro: Vroom Vroom!");
    }
}

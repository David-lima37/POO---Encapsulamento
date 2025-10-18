package classes;

public class Moto extends Automovel {

    // Construtor
    public Moto(String nome, String marca, String modelo, int anoDeLancamento) {
        super(nome, marca, modelo, anoDeLancamento);
    }

    @Override
    public void emitirSom() {
        System.out.println("Ronco da Moto: Vroom Vroom!");
    }


}

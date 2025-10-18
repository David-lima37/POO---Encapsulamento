package classes;

abstract class Automovel {

    private String nome;
    private String marca;
    private String modelo;
    private int anoDeLancamento;

    // Construtor
    public Automovel(String nome, String marca, String modelo, int anoDeLancamento) {
        this.nome = nome;
        this.marca = marca;
        this.modelo = modelo;
        this.anoDeLancamento = anoDeLancamento;
    }

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    // Método para exibir dados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano de Lançamento: " + anoDeLancamento);
    }

    public abstract void emitirSom();
}


package classes;

import java.util.ArrayList;
import java.util.Scanner;

public class Iniciar {
    private Scanner sc = new Scanner(System.in);

    // Listas de carros, motos e cachorros
    private ArrayList<Moto> listaMotos = new ArrayList<>();
    private ArrayList<Carro> listaCarros = new ArrayList<>();

    // Construtor que inicializa dados de exemplo
    public Iniciar() {
        // Inicializar objetos e adicionar às listas de exemplo

        Moto motoca = new Moto("Motoca 1", "Honda", "CB500", 2011);
        Moto motoca1 = new Moto("Motoca 2", "Yamaha", "MT09", 2019);

        listaMotos.add(motoca);
        listaMotos.add(motoca1);

        Carro kart = new Carro("Carro 1", "Bmw", "M3", 2024);
        listaCarros.add(kart);
    }

    // Menu de opções
    public void menu() {
        int opcao;
        do {
            System.out.println("\nEscolha uma opção: ");
            System.out.println("1 - Mostrar Cachorros");
            System.out.println("2 - Mostrar Motos");
            System.out.println("3 - Mostrar Carros");
            System.out.println("4 - Adicionar Carro");
            System.out.println("5 - Adicionar Moto");
            System.out.println("99 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();  // Consumir a linha após o número da opção

            switch (opcao) {
                case 1:
                    mostrarCachorros();
                    break;
                case 2:
                    mostrarMotos();
                    break;
                case 3:
                    mostrarCarros();
                    break;
                case 4:
                    adicionarCarro();
                    break;
                case 5:
                    adicionarMoto();
                    break;
                case 99:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 99);
    }

    // Mostrar os cachorros cadastrados
    private void mostrarCachorros() {
        if (listaCachorros.isEmpty()) {
            System.out.println("Nenhum cachorro cadastrado.");
        } else {
            for (Cachorro c : listaCachorros) {
                c.mostrarDados();
            }
        }
    }

    // Mostrar as motos cadastradas
    private void mostrarMotos() {
        if (listaMotos.isEmpty()) {
            System.out.println("Nenhuma moto cadastrada.");
        } else {
            for (Moto m : listaMotos) {
                m.emitirSom();
                m.exibirDados();
            }
        }
    }

    // Mostrar os carros cadastrados
    private void mostrarCarros() {
        if (listaCarros.isEmpty()) {
            System.out.println("Nenhum carro cadastrado.");
        } else {
            for (Carro c : listaCarros) {
                c.emitirSom();
                c.exibirDados();
            }
        }
    }

    // Adicionar um novo carro
    private void adicionarCarro() {
        System.out.println("\nDigite as informações do novo Carro:");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Ano de Lançamento: ");
        int anoDeLancamento = sc.nextInt();
        sc.nextLine();  // Consumir a linha após o número

        Carro novoCarro = new Carro(nome, marca, modelo, anoDeLancamento);
        listaCarros.add(novoCarro);

        System.out.println("Novo Carro Adicionado com Sucesso!");
    }

    // Adicionar uma nova moto
    private void adicionarMoto() {
        System.out.println("\nDigite as informações da nova Moto:");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Ano de Lançamento: ");
        int anoDeLancamento = sc.nextInt();
        sc.nextLine();  // Consumir a linha após o número

        Moto novaMoto = new Moto(nome, marca, modelo, anoDeLancamento);
        listaMotos.add(novaMoto);

        System.out.println("Nova Moto Adicionada com Sucesso!");
    }
}

package classes;

import java.util.Scanner;

public class Iniciar {
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcao;
        do {
            System.out.println("\nEscolha uma opção: ");
            System.out.println("1 - Cachorros");
            System.out.println("2 - Motos");
            System.out.println("3 - Carros");
            System.out.println("99 - Sair");
            opcao = sc.nextInt();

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
                case 99:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 00);
    }

    private void mostrarCachorros() {
        Cachorro dog1 = new Cachorro();
        dog1.setNome("dog1");
        dog1.setIdade(12);
        dog1.setRaca("Chow-Chow");

        Cachorro dog2 = new Cachorro();
        dog2.setNome("Dog 2");
        dog2.setIdade(7);
        dog2.setRaca("Rottweiler");

        dog1.mostrarDados();
        dog2.mostrarDados();
    }

    private void mostrarMotos() {
        Moto motoca = new Moto();
        motoca.setMarca("Honda");
        motoca.setModelo("CB500");
        motoca.setCor("Vermelho e Azul");
        motoca.setAnoDeLancamento(2011);

        Moto motoca1 = new Moto();
        motoca1.setMarca("Yamaha");
        motoca1.setModelo("MT09");
        motoca1.setCor("Preta e Azul Ciano");
        motoca1.setAnoDeLancamento(2019);

        motoca.Ronco();
        motoca.mostrarDados();

        motoca1.Ronco();
        motoca1.mostrarDados();
    }

    private void mostrarCarros() {
        Carro kart = new Carro("Bmw", "M3", 2024);
        kart.mostrarDados();
    }
}

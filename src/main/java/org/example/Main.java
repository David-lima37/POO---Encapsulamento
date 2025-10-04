package org.example;
import classes.Iniciar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int op;

            Iniciar iniciar = new Iniciar();
            Scanner sc = new Scanner(System.in);

        do{
            System.out.println("Escoha a opção desejada: ");
            System.out.println("1- Cachorro \n2- Motos \n99 - Encerrar sessão");
            op = sc.nextInt();

            if (op == 1 || op == 2) {
                iniciar.opcao = op;
                iniciar.menu();

            } else {
                System.out.println("Você não escolheu nenhuma opção válida");
            }
        } while (op != 99);


    }
}

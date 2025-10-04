package classes;
import java.util.Scanner;
import classes.Cachorro;

public class Iniciar {
    public int opcao;
    public void menu(){

        if (opcao == 1) {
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
        }else{
            if (opcao == 2) {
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
        }
    }
}

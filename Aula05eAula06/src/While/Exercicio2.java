package While;

//Jùlia Bitencourt Santos
import java.util.Scanner;
public class Exercicio2 {
    public static void main (String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numeros, contador, pares, impares;
        contador = 0;
        pares = 0;
        impares = 0;


        while (contador < 10) {
            contador++;
            System.out.println("Digite um número inteiro: " + contador);
            numeros = entrada.nextInt();

            if (numeros % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

        }

        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);

        entrada.close();
    }
}
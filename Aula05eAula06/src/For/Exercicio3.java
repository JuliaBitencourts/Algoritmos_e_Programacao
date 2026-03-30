package For;
//Júlia Bitencourt Santos
import java.util.Scanner;

public class Exercicio3 {
    public static void main (String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número inteiro:");
        int numero = entrada.nextInt();

        for (int cont = 1; cont <= numero; cont++) {
            System.out.println(cont);
        }

        entrada.close();
    }
}
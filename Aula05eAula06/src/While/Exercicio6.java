package While;

//Jùlia Bitencourt Santos
import java.util.Scanner;
public class Exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int contador = 1;
        int numero, menor = 0;

        while (contador <= 10) {
            System.out.print("Digite um número inteiro positivo: ");
            numero = entrada.nextInt();

            if (contador == 1) {
                menor = numero;
            } else {
                if (numero < menor) {
                    menor = numero;
                }
            }

            contador++;
        }
        System.out.println("O menor número é: " + menor);
        entrada.close();
    }
}
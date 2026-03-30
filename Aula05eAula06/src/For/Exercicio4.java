package For;
//Júlia Bitencourt Santos
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double altura, somaAltura = 0;
        int idade, contador = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Digite a idade: ");
            idade = entrada.nextInt();

            System.out.print("Digite a altura: ");
            altura = entrada.nextDouble();

            if (idade > 50) {
                somaAltura += altura;
                contador++;
            }
        }

        if (contador > 0) {
            double media = somaAltura / contador;
            System.out.println("Média das alturas: " + media);
        } else {
            System.out.println("Não há pessoas com mais de 50 anos.");
        }

        entrada.close();
    }
}
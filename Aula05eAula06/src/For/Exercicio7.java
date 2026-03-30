package For;
//Júlia Bitencourt Santos
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int contMaior50 = 0;
        int contEntre10e20 = 0;
        int contPeso40 = 0;

        double somaAltura = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Idade: ");
            int idade = entrada.nextInt();

            System.out.print("Altura: ");
            double altura = entrada.nextDouble();

            System.out.print("Peso: ");
            double peso = entrada.nextDouble();

            if (idade > 50) {
                contMaior50++;
            }

            if (idade >= 10 && idade <= 20) {
                somaAltura += altura;
                contEntre10e20++;
            }

            if (peso < 40) {
                contPeso40++;
            }
        }

        double mediaAltura = 0;
        if (contEntre10e20 > 0) {
            mediaAltura = somaAltura / contEntre10e20;
        }

        double porcentagem = (contPeso40 * 100.0) / 10;

        System.out.println("Pessoas com mais de 50 anos: " + contMaior50);
        System.out.println("Média das alturas (10 a 20 anos): " + mediaAltura);
        System.out.println("Porcentagem com menos de 40kg: " + porcentagem + "%");

        entrada.close();
    }
}
package While;

//Jùlia Bitencourt Santos
import java.util.Scanner;
public class Exercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int contador = 1;
        int semObesidade = 0;

        while (contador <= 10) {
            System.out.print("Digite o peso (kg): ");
            double peso = entrada.nextDouble();

            System.out.print("Digite a altura (m): ");
            double altura = entrada.nextDouble();

            double imc = peso / (altura * altura);

            if (imc >= 18.5 && imc <= 24.9) {
                semObesidade++;
            }

            contador++;
        }
        System.out.println("Quantidade de pessoas com IMC normal: " + semObesidade);
        entrada.close();
    }
}

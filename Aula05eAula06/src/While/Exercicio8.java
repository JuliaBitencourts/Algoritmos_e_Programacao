package While;

//Jùlia Bitencourt Santos
import java.util.Scanner;
public class Exercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int aluno = 1;

        while (aluno <= 5) {
            double nota1, nota2;

            do {
                System.out.print("Digite a primeira nota do aluno " + aluno + ": ");
                nota1 = entrada.nextDouble();

                if (nota1 < 0 || nota1 > 10) {
                    System.out.println("Nota inválida! Digite novamente.");
                }
            } while (nota1 < 0 || nota1 > 10);

            do {
                System.out.print("Digite a segunda nota do aluno " + aluno + ": ");
                nota2 = entrada.nextDouble();

                if (nota2 < 0 || nota2 > 10) {
                    System.out.println("Nota inválida! Digite novamente.");
                }
            } while (nota2 < 0 || nota2 > 10);

            double media = (nota1 + nota2) / 2;

            System.out.println("Média do aluno " + aluno + ": " + media);

            aluno++;
        }
        entrada.close();
    }
}
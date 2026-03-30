package For;
//Júlia Bitencourt Santos
import java.util.Scanner;

public class Exercicio5 {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        int reprovados = 0;
        int exame = 0;
        int aprovados = 0;
        double somaMedia = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Aluno " + i);

            System.out.print("Digite a primeira nota: ");
            double nota1 = entrada.nextDouble();

            System.out.print("Digite a segunda nota: ");
            double nota2 = entrada.nextDouble();

            double media = (nota1 + nota2)/2;
            System.out.println("Média " + media);

            if (media <= 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (media > 3 && media < 7) {
                System.out.println("EXAME");
                exame++;
            } else {
                System.out.println("APROVADO");
                aprovados++;
            }
             somaMedia += media;
             System.out.println();
            }
        double mediaClasse = somaMedia / 6;

        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.println("Média da classe: " + mediaClasse);

        entrada.close();
    }
}


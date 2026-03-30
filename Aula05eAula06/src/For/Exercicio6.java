package For;
//Júlia Bitencourt Santos
import java.util.Scanner;

public class Exercicio6 {
    public static void main (String[] args){

        Scanner entrada = new Scanner(System.in);

        int voto = 0;
        int c1 = 0, c2 = 0, c3 = 0, c4 =0;
        int nulos = 0, brancos = 0;

        System.out.println("****VOTE****");
        System.out.println("1,2,3 ou 4 - Voto para o respectivo candidato");
        System.out.println("5 - Voto nulo");
        System.out.println("6 - Voto em branco");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Eleitor " + i);
            System.out.print("Digite seu voto:");
            voto = entrada.nextInt();

            switch (voto) {
                case 1: c1++; break;
                case 2: c2++; break;
                case 3: c3++; break;
                case 4: c4++; break;
                case 5: nulos++; break;
                case 6: brancos++; break;
                default:
                    System.out.println("Voto inválido!");
            }
        }

        int total = 10;

        double percNulos = (nulos * 100.0) / total;
        double percBrancos = (brancos * 100.0) / total;

        System.out.println("Candidato 1: " + c1);
        System.out.println("Candidato 2: " + c2);
        System.out.println("Candidato 3: " + c3);
        System.out.println("Candidato 4: " + c4);
        System.out.println("Nulos: " + nulos);
        System.out.println("Brancos: " + brancos);
        System.out.println("Percentual Nulos: " + percNulos + "%");
        System.out.println("Percentual Brancos: " + percBrancos + "%");


        entrada.close();
    }
}


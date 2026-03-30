package While;

//Jùlia Bitencourt Santos
import java.util.Scanner;
public class Exercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int codigo, quantidade;
        double total = 0;

        do {
            System.out.print("Digite o código (0 para sair): ");
            codigo = entrada.nextInt();

            if (codigo != 0) {
                System.out.print("Digite a quantidade: ");
                quantidade = entrada.nextInt();

                switch (codigo) {
                    case 100:
                        total += 1.20 * quantidade;
                        break;
                    case 101:
                        total += 1.30 * quantidade;
                        break;
                    case 102:
                        total += 1.50 * quantidade;
                        break;
                    case 103:
                        total += 1.20 * quantidade;
                        break;
                    case 104:
                        total += 1.30 * quantidade;
                        break;
                    case 105:
                        total += 1.00 * quantidade;
                        break;
                    default:
                        System.out.println("Código inválido!");
                }
            }

        } while (codigo != 0);

        System.out.println("Total a pagar: R$ " + total);
        entrada.close();
    }
}
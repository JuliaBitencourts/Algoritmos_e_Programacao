package While;

//Jùlia Bitencourt Santos
public class Exercicio5 {
    public static void main(String[] args) {

        int contador = 0;
        int resultado = 0;

        do{
            contador++;
            resultado = 5 * contador;
            System.out.println("5 x " + contador + " = "
                    + resultado);
        }
        while (contador <= 9);
    }
}
package pagina41.itemJ;

import java.util.Scanner;

public class L02J {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("numero: ");
        int numero = entrada.nextInt();
        if (numero >= 1 && numero <= 9) {
            System.out.println("O valor está na faixa permitida");
        } else {
            System.out.println("O valor está fora da faixa permitida");
        }
    }
}

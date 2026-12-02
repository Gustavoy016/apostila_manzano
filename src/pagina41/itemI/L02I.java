package pagina41.itemI;

import java.util.Scanner;

public class L02I {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("numero: ");
        int numero = entrada.nextInt();
        if (numero % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
    }
}

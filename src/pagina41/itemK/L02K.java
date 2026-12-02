package pagina41.itemK;

import java.util.Scanner;

public class L02K {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("numero: ");
        int numero = entrada.nextInt();
        if (numero <= 3) {
            System.out.println(numero);
        }
    }
}

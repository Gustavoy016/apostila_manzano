package pagina41.itemB;

import java.util.Scanner;

public class L02B {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("numero: ");
        int numero = entrada.nextInt();
        long modulo = numero;
        if (modulo < 0) {
            modulo *= -1;
        }
        System.out.println("Módulo: " + modulo);
    }
}

package pagina66.itemB;

import java.util.Scanner;

public class L05B {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número da tabuada: ");
        int numero = entrada.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (long) numero * i);
        }
    }
}

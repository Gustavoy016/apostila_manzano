package pagina46.itemA;

import java.util.Scanner;

public class L03A {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número da tabuada: ");
        int numero = entrada.nextInt();
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (long) numero * i);
            i++;
        }
    }
}

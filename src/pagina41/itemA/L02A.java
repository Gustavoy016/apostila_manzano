package pagina41.itemA;

import java.util.Scanner;

public class L02A {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("a: ");
        int a = entrada.nextInt();
        System.out.print("b: ");
        int b = entrada.nextInt();
        long diferenca = (long) a - b;
        if (diferenca < 0) {
            diferenca = -diferenca;
        }
        System.out.println("Diferença: " + diferenca);
    }
}

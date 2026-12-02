package pagina41.itemG;

import java.util.Scanner;

public class L02G {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("a: ");
        int a = entrada.nextInt();
        System.out.print("b: ");
        int b = entrada.nextInt();
        System.out.print("c: ");
        int c = entrada.nextInt();
        System.out.print("d: ");
        int d = entrada.nextInt();
        System.out.println("Números divisíveis por 2 e por 3:");
        if (a % 2 == 0 && a % 3 == 0) {
            System.out.println(a);
        }
        if (b % 2 == 0 && b % 3 == 0) {
            System.out.println(b);
        }
        if (c % 2 == 0 && c % 3 == 0) {
            System.out.println(c);
        }
        if (d % 2 == 0 && d % 3 == 0) {
            System.out.println(d);
        }
    }
}

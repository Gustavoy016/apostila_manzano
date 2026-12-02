package pagina25.itemG;

import java.util.Scanner;

public class L01G {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Inteiro A: ");
        long a = entrada.nextInt();
        System.out.print("Inteiro B: ");
        long b = entrada.nextInt();
        System.out.print("Inteiro C: ");
        long c = entrada.nextInt();
        System.out.print("Inteiro D: ");
        long d = entrada.nextInt();

        System.out.println("A + B: " + (a + b));
        System.out.println("A + C: " + (a + c));
        System.out.println("A + D: " + (a + d));
        System.out.println("B + C: " + (b + c));
        System.out.println("B + D: " + (b + d));
        System.out.println("C + D: " + (c + d));
        System.out.println("A * B: " + (a * b));
        System.out.println("A * C: " + (a * c));
        System.out.println("A * D: " + (a * d));
        System.out.println("B * C: " + (b * c));
        System.out.println("B * D: " + (b * d));
        System.out.println("C * D: " + (c * d));

        entrada.close();
    }
}


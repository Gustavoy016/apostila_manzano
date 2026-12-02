package pagina41.itemH;

import java.util.Scanner;

public class L02H {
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
        System.out.print("e: ");
        int e = entrada.nextInt();
        int maior = a;
        int menor = a;
        maior = Math.max(maior, b);
        menor = Math.min(menor, b);
        maior = Math.max(maior, c);
        menor = Math.min(menor, c);
        maior = Math.max(maior, d);
        menor = Math.min(menor, d);
        maior = Math.max(maior, e);
        menor = Math.min(menor, e);
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}

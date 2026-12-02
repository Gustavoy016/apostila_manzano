package pagina25.itemF;

import java.util.Scanner;

public class L01F {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Valor de A: ");
        String a = entrada.nextLine();
        System.out.print("Valor de B: ");
        String b = entrada.nextLine();

        String auxiliar = a;
        a = b;
        b = auxiliar;

        System.out.println("A: " + a);
        System.out.println("B: " + b);

        entrada.close();
    }
}


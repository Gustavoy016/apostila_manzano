package pagina25.itemI;

import java.util.Scanner;

public class L01I {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro inteiro: ");
        long a = entrada.nextInt();
        System.out.print("Segundo inteiro: ");
        long b = entrada.nextInt();

        long diferenca = a - b;
        long quadrado = diferenca * diferenca;

        System.out.println("Quadrado da diferença: " + quadrado);

        entrada.close();
    }
}


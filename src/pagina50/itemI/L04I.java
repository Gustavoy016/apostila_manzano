package pagina50.itemI;

import java.util.Scanner;

public class L04I {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int menor = 0;
        int maior = 0;
        int quantidade = 0;
        int numero;
        do {
            System.out.print("Inteiro (negativo encerra): ");
            numero = entrada.nextInt();
            if (numero >= 0) {
                if (quantidade == 0 || numero < menor) {
                    menor = numero;
                }
                if (quantidade == 0 || numero > maior) {
                    maior = numero;
                }
                quantidade++;
            }
        } while (numero >= 0);
        if (quantidade > 0) {
            System.out.println("Maior: " + maior);
            System.out.println("Menor: " + menor);
        } else {
            System.out.println("Nenhum valor informado.");
        }
    }
}

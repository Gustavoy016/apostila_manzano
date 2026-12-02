package pagina50.itemJ;

import java.util.Scanner;

public class L04J {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("dividendo: ");
        int dividendo = entrada.nextInt();
        System.out.print("divisor: ");
        int divisor = entrada.nextInt();
        if (divisor == 0) {
            System.out.println("Divisão por zero indefinida.");
            return;
        }
        long restante = Math.abs((long) dividendo);
        long passo = Math.abs((long) divisor);
        long quociente = 0;
        if (restante >= passo) {
            do {
                restante -= passo;
                quociente++;
            } while (restante >= passo);
        }
        if ((dividendo < 0) != (divisor < 0)) {
            quociente = -quociente;
        }
        System.out.println("Quociente: " + quociente);
    }
}

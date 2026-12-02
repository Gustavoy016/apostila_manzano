package pagina46.itemF;

import java.util.Scanner;
import java.util.Locale;

public class L03F {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("base: ");
        double base = entrada.nextDouble();
        System.out.print("Expoente inteiro: ");
        int expoente = entrada.nextInt();
        if (base == 0 && expoente < 0) {
            System.out.println("Zero não admite expoente negativo.");
            return;
        }
        double potencia = 1;
        long repeticoes = Math.abs((long) expoente);
        long i = 0;
        while (i < repeticoes) {
            potencia *= base;
            i++;
        }
        if (expoente < 0) {
            potencia = 1 / potencia;
        }
        System.out.println("Potência: " + potencia);
    }
}

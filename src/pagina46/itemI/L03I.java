package pagina46.itemI;

import java.util.Scanner;
import java.util.Locale;

public class L03I {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        double soma = 0;
        int i = 1;
        while (i <= 10) {
            System.out.print("valor: ");
            double valor = entrada.nextDouble();
            soma += valor;
            i++;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + soma / 10);
    }
}

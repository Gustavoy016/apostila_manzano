package pagina25.itemJ;

import java.util.Locale;
import java.util.Scanner;

public class L01J {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Cotação de 1 dólar em reais: ");
        double cotacao = entrada.nextDouble();
        System.out.print("Quantidade de dólares: ");
        double dolares = entrada.nextDouble();

        double reais = cotacao * dolares;

        System.out.printf(entrada.locale(), "Valor em reais: %.2f%n", reais);

        entrada.close();
    }
}


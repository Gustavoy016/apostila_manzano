package pagina25.itemA;

import java.util.Locale;
import java.util.Scanner;

public class L01A {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Temperatura em Celsius: ");
        double celsius = entrada.nextDouble();

        double fahrenheit = (9 * celsius + 160) / 5;

        System.out.printf(entrada.locale(), "Fahrenheit: %.2f%n", fahrenheit);

        entrada.close();
    }
}


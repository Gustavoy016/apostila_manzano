package pagina25.itemB;

import java.util.Locale;
import java.util.Scanner;

public class L01B {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Temperatura em Fahrenheit: ");
        double fahrenheit = entrada.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;

        System.out.printf(entrada.locale(), "Celsius: %.2f%n", celsius);

        entrada.close();
    }
}


package pagina25.itemC;

import java.util.Locale;
import java.util.Scanner;

public class L01C {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Raio da lata em cm: ");
        double raio = entrada.nextDouble();
        System.out.print("Altura em cm: ");
        double altura = entrada.nextDouble();

        double volume = Math.PI * raio * raio * altura;

        System.out.printf(entrada.locale(), "Volume em cm³: %.2f%n", volume);

        entrada.close();
    }
}


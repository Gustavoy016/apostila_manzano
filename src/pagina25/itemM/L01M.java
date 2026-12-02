package pagina25.itemM;

import java.util.Scanner;
import java.util.Locale;

public class L01M {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("a: ");
        double a = entrada.nextDouble();
        System.out.print("b: ");
        double b = entrada.nextDouble();
        System.out.print("c: ");
        double c = entrada.nextDouble();
        double soma = a + b + c;
        System.out.println("Quadrado da soma: " + soma * soma);
    }
}

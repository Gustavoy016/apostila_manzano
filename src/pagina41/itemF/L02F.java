package pagina41.itemF;

import java.util.Scanner;
import java.util.Locale;

public class L02F {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("a: ");
        double a = entrada.nextDouble();
        System.out.print("b: ");
        double b = entrada.nextDouble();
        System.out.print("c: ");
        double c = entrada.nextDouble();
        if (a > b) {
            double auxiliar = a;
            a = b;
            b = auxiliar;
        }
        if (b > c) {
            double auxiliar = b;
            b = c;
            c = auxiliar;
        }
        if (a > b) {
            double auxiliar = a;
            a = b;
            b = auxiliar;
        }
        System.out.println(a + ", " + b + ", " + c);
    }
}

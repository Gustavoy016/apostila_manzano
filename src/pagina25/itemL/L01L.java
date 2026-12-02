package pagina25.itemL;

import java.util.Scanner;
import java.util.Locale;

public class L01L {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("a: ");
        double a = entrada.nextDouble();
        System.out.print("b: ");
        double b = entrada.nextDouble();
        System.out.print("c: ");
        double c = entrada.nextDouble();
        System.out.println("Soma dos quadrados: " + (a * a + b * b + c * c));
    }
}

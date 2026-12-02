package pagina41.itemE;

import java.util.Scanner;
import java.util.Locale;

public class L02E {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("a: ");
        double a = entrada.nextDouble();
        System.out.print("b: ");
        double b = entrada.nextDouble();
        System.out.print("c: ");
        double c = entrada.nextDouble();
        if (a == 0) {
            System.out.println("A equação não é de segundo grau.");
        } else {
            double delta = b * b - 4 * a * c;
            if (delta < 0) {
                System.out.println("Sem raízes reais.");
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Raízes: " + x1 + " e " + x2);
            }
        }
    }
}

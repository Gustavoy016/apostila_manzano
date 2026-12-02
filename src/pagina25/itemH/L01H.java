package pagina25.itemH;

import java.util.Locale;
import java.util.Scanner;

public class L01H {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Comprimento em cm: ");
        double comprimento = entrada.nextDouble();
        System.out.print("Largura em cm: ");
        double largura = entrada.nextDouble();
        System.out.print("Altura em cm: ");
        double altura = entrada.nextDouble();

        double volume = comprimento * largura * altura;

        System.out.printf(entrada.locale(), "Volume em cm³: %.2f%n", volume);

        entrada.close();
    }
}


package pagina25.itemE;

import java.util.Locale;
import java.util.Scanner;

public class L01E {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Valor original em reais: ");
        double valor = entrada.nextDouble();
        System.out.print("Taxa de juros por mês (%): ");
        double taxa = entrada.nextDouble();
        System.out.print("Meses em atraso: ");
        double meses = entrada.nextDouble();

        double juros = valor * taxa / 100 * meses;
        double prestacao = valor + juros;

        System.out.printf(entrada.locale(), "Prestação em reais: %.2f%n", prestacao);

        entrada.close();
    }
}


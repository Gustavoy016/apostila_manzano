package pagina25.itemK;

import java.util.Scanner;
import java.util.Locale;

public class L01K {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Preço de um dólar em reais: ");
        double cotacao = entrada.nextDouble();
        System.out.print("Valor disponível em reais: ");
        double reais = entrada.nextDouble();
        if (cotacao > 0) {
            System.out.printf("Dólares: %.2f%n", reais / cotacao);
        } else {
            System.out.println("A cotação deve ser positiva.");
        }
    }
}

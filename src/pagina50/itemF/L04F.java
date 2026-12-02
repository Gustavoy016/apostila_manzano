package pagina50.itemF;

import java.util.Scanner;
import java.util.Locale;

public class L04F {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        int quantidade = 0;
        double soma = 0;
        double valor;
        do {
            System.out.print("Valor (negativo encerra): ");
            valor = entrada.nextDouble();
            if (valor >= 0) {
                soma += valor;
                quantidade++;
            }
        } while (valor >= 0);
        System.out.println("Soma: " + soma);
        System.out.println("Quantidade: " + quantidade);
        if (quantidade > 0) {
            System.out.println("Média: " + soma / quantidade);
        } else {
            System.out.println("Sem valores para calcular a média.");
        }
    }
}

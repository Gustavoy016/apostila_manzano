package pagina46.itemK;

import java.util.Scanner;
import java.util.Locale;

public class L03K {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        double total = 0;
        String resposta = "SIM";
        while (resposta.equalsIgnoreCase("SIM")) {
            System.out.print("Nome do cômodo: ");
            String nome = entrada.nextLine();
            System.out.print("Largura (m): ");
            double largura = entrada.nextDouble();
            System.out.print("Comprimento (m): ");
            double comprimento = entrada.nextDouble();
            double area = largura * comprimento;
            total += area;
            System.out.println(nome + ": " + area + " m²");
            entrada.nextLine();
            System.out.print("Calcular outro cômodo (SIM/NAO)? ");
            resposta = entrada.nextLine().trim();
        }
        System.out.println("Área total: " + total + " m²");
    }
}

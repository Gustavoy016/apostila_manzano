package pagina25.itemD;

import java.util.Locale;
import java.util.Scanner;

public class L01D {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("Tempo da viagem em horas: ");
        double tempo = entrada.nextDouble();
        System.out.print("Velocidade média em km/h: ");
        double velocidade = entrada.nextDouble();

        double distancia = tempo * velocidade;
        double litros = distancia / 12;

        System.out.printf(entrada.locale(), "Tempo em horas: %.2f%n", tempo);
        System.out.printf(entrada.locale(), "Velocidade média em km/h: %.2f%n", velocidade);
        System.out.printf(entrada.locale(), "Distância em km: %.2f%n", distancia);
        System.out.printf(entrada.locale(), "Litros usados: %.2f%n", litros);

        entrada.close();
    }
}


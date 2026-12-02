package pagina41.itemD;

import java.util.Scanner;
import java.util.Locale;

public class L02D {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.forLanguageTag("pt-BR"));

        System.out.print("nota1: ");
        double nota1 = entrada.nextDouble();
        System.out.print("nota2: ");
        double nota2 = entrada.nextDouble();
        System.out.print("nota3: ");
        double nota3 = entrada.nextDouble();
        System.out.print("nota4: ");
        double nota4 = entrada.nextDouble();
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        if (media >= 7) {
            System.out.println("Aprovado. Média: " + media);
        } else {
            System.out.print("Nota do exame: ");
            double exame = entrada.nextDouble();
            double finalAluno = (media + exame) / 2;
            if (finalAluno >= 5) {
                System.out.println("Aprovado em exame. Média: " + finalAluno);
            } else {
                System.out.println("Reprovado. Média: " + finalAluno);
            }
        }
    }
}

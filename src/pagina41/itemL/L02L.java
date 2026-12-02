package pagina41.itemL;

import java.util.Scanner;

public class L02L {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome completo: ");
        String nome = entrada.nextLine();
        System.out.print("Sexo (M/F): ");
        String sexo = entrada.nextLine();
        if (sexo.equalsIgnoreCase("M")) {
            System.out.println("Ilmo Sr. " + nome);
        } else if (sexo.equalsIgnoreCase("F")) {
            System.out.println("Ilma Sra. " + nome);
        } else {
            System.out.println("Informe M ou F.");
        }
    }
}

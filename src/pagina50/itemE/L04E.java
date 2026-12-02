package pagina50.itemE;

import java.util.Scanner;
import java.math.BigInteger;

public class L04E {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        BigInteger soma = BigInteger.ZERO;
        int i = 1;
        do {
            int numero;
            do {
                System.out.print("Inteiro não negativo: ");
                numero = entrada.nextInt();
            } while (numero < 0);
            BigInteger fatorial = BigInteger.ONE;
            if (numero >= 2) {
                int fator = 2;
                do {
                    fatorial = fatorial.multiply(BigInteger.valueOf(fator));
                    fator++;
                } while (fator <= numero);
            }
            soma = soma.add(fatorial);
            i++;
        } while (i <= 15);
        System.out.println("Soma dos fatoriais: " + soma);
    }
}

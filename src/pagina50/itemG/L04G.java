package pagina50.itemG;

public class L04G {
    public static void main(String[] args) {
        int numero = 1;
        do {
            int fatorial = 1;
            int fator = 1;
            do {
                fatorial *= fator;
                fator++;
            } while (fator <= numero);
            System.out.println(numero + "! = " + fatorial);
            numero += 2;
        } while (numero <= 10);
    }
}

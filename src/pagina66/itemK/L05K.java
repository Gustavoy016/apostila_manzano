package pagina66.itemK;

public class L05K {
    public static void main(String[] args) {
        for (int numero = 1; numero <= 10; numero += 2) {
            int fatorial = 1;
            for (int fator = 1; fator <= numero; fator++) {
                fatorial *= fator;
            }
            System.out.println(numero + "! = " + fatorial);
        }
    }
}

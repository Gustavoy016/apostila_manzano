package pagina46.itemC;

public class L03C {
    public static void main(String[] args) {
        int soma = 0;
        int n = 2;
        while (n <= 500) {
            soma += n;
            n += 2;
        }
        System.out.println("Soma: " + soma);
    }
}

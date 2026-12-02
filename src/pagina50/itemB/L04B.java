package pagina50.itemB;

public class L04B {
    public static void main(String[] args) {
        int soma = 0;
        int n = 2;
        do {
            soma += n;
            n += 2;
        } while (n <= 500);
        System.out.println("Soma: " + soma);
    }
}

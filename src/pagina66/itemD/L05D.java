package pagina66.itemD;

public class L05D {
    public static void main(String[] args) {
        int soma = 0;
        for (int n = 2; n <= 500; n += 2) {
            soma += n;
        }
        System.out.println("Soma: " + soma);
    }
}

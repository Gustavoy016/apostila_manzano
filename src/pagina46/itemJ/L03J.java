package pagina46.itemJ;

public class L03J {
    public static void main(String[] args) {
        int soma = 0;
        int quantidade = 0;
        int n = 50;
        while (n <= 70) {
            soma += n;
            quantidade++;
            n += 2;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + (double) soma / quantidade);
    }
}

package pagina50.itemC;

public class L04C {
    public static void main(String[] args) {
        int n = 1;
        do {
            if (n % 4 == 0) {
                System.out.println(n);
            }
            n++;
        } while (n < 200);
    }
}

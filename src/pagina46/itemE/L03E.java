package pagina46.itemE;

public class L03E {
    public static void main(String[] args) {
        int potencia = 1;
        int expoente = 0;
        while (expoente <= 15) {
            System.out.println("3 elevado a " + expoente + " = " + potencia);
            potencia *= 3;
            expoente++;
        }
    }
}

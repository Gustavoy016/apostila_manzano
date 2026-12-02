package pagina66.itemG;

public class L05G {
    public static void main(String[] args) {
        int potencia = 1;
        for (int expoente = 0; expoente <= 15; expoente++) {
            System.out.println("3 elevado a " + expoente + " = " + potencia);
            potencia *= 3;
        }
    }
}

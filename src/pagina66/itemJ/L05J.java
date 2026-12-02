package pagina66.itemJ;

public class L05J {
    public static void main(String[] args) {
        for (int celsius = 10; celsius <= 100; celsius += 10) {
            int fahrenheit = (9 * celsius + 160) / 5;
            System.out.println(celsius + " °C = " + fahrenheit + " °F");
        }
    }
}

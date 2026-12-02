package pagina46.itemH;

public class L03H {
    public static void main(String[] args) {
        int celsius = 10;
        while (celsius <= 100) {
            int fahrenheit = (9 * celsius + 160) / 5;
            System.out.println(celsius + " °C = " + fahrenheit + " °F");
            celsius += 10;
        }
    }
}

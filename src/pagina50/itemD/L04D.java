package pagina50.itemD;

import java.math.BigDecimal;

public class L04D {
    public static void main(String[] args) {
        BigDecimal graos = BigDecimal.ONE;
        BigDecimal total = BigDecimal.ZERO;
        int casa = 1;
        do {
            total = total.add(graos);
            graos = graos.add(graos);
            casa++;
        } while (casa <= 64);
        System.out.println("Total de grãos: " + total);
    }
}

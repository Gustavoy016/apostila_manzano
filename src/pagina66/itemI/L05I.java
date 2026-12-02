package pagina66.itemI;

public class L05I {
    public static void main(String[] args) {
        int atual = 1;
        int seguinte = 1;
        for (int termo = 1; termo <= 15; termo++) {
            System.out.println(atual);
            int soma = atual + seguinte;
            atual = seguinte;
            seguinte = soma;
        }
    }
}

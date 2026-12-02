package pagina46.itemG;

public class L03G {
    public static void main(String[] args) {
        int atual = 1;
        int seguinte = 1;
        int termo = 1;
        while (termo <= 15) {
            System.out.println(atual);
            int soma = atual + seguinte;
            atual = seguinte;
            seguinte = soma;
            termo++;
        }
    }
}

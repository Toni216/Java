// Sin ejecutarlo, di qué pasa con este código y por qué:
// Luego arréglalo para que imprima total y el último valor de extra.
public class Main {
    public static void main(String[] args) {
        int total = 0;
        for (int i = 0; i < 3; i++) {
            int extra = i * 2;
            total += extra;
            if (i == 2) {
                System.out.println(total);
                System.out.println(extra);
            }
        }
//        System.out.println(total); // imprime total, es decir, 6.
//        System.out.println(extra); // extra está dentro de un for, no lo ve e imprime error.
//        System.out.println(i); // lo mismo.
    }
}
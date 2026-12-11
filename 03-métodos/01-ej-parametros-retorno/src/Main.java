/**
 * Crea un metodo calcularMedia que reciba tres notas (double) y devuelva la media.
 * Desde main, llámalo con tres notas e imprime el resultado con 2 decimales (printf).
 *
 * Después, escribe un comentario en el código señalando qué son los parámetros
 * y qué son los argumentos en tu ejemplo.
 */
public class Main {
    public static void main(String[] args) {
        System.out.printf("%.2f%n", media(1,2,3)); // y aquí los argumentos
        System.out.printf("%.2f%n", media(7,8,9));
        System.out.printf("%.2f%n", media(4,5,6));
    }

    static double media(double nota1, double nota2, double nota3) { // aquí están los parámetros
        double notaMedia;
        return notaMedia = (nota1 + nota2 + nota3) / 3;
    }
}
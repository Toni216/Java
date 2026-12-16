/**
 * Crea tres versiones de un método area:
 *
 * una para un cuadrado (lado),
 * una para un rectángulo (base y altura),
 * una para un círculo, pero ojo: un círculo también recibe
 * un solo número (el radio), igual que el cuadrado.
 * Piensa cómo resolverlo sin cambiar el nombre del método o,
 * si concluyes que no se puede, explica por qué en un comentario y propón una alternativa.
 *
 * Bonus: intenta crear dos métodos que solo se diferencien en el tipo de retorno
 * y copia el error del compilador en un comentario.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println(area(2));
        System.out.println(area(2, 3));
        System.out.println(area(5.0)); // creo que la única forma es especificando aquí.

    }

    static int area(int lado) {
        return lado * lado;
    }
    static int area(int base, int altura) {
        return base * altura;
    }
    static double area(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }
    // No sé como, me haría falta una explicación.
}
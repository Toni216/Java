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
        area(2);
        area(2, 3);
        area(5);
    }

    static void area(int lado) {
        System.out.println(lado * lado);
    }
    static void area(int base, int altura) {
        System.out.println(base * altura);
    }
    static void area(double radio) {
        System.out.println(Math.PI * Math.pow(radio, 2));
    }
}
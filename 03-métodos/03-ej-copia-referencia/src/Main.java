import com.sun.tools.jconsole.JConsoleContext;

/**
 * Crea estos dos métodos:
 *
 * duplicar(int numero) → multiplica numero por 2 dentro del método (sin return).
 * duplicarTodos(int[] numeros) → multiplica por 2 cada elemento del array (sin return).
 * En main:
 *
 * Crea un int y un int[].
 * Imprímelos.
 * Llama a cada método.
 * Imprímelos otra vez.
 * Antes de ejecutar, escribe en un comentario qué crees que saldrá.
 * Luego compruébalo y explica con tus palabras por qué pasa.
 */
public class Main {
    public static void main(String[] args) {
        int numeroSinDup = 5;
        duplicar(numeroSinDup);
        duplicar(numeroSinDup);
        duplicar(numeroSinDup);
        int[] numeros = {1, 2, 3, 4, 5};
        duplicarTodos(numeros);
        duplicarTodos(numeros);
        duplicarTodos(numeros);
    }

    static void duplicar(int numero) { // yo creo que esto simplemente multiplicará el mismo número y no cambiará
        System.out.println(numero * 2);
    }

    static void duplicarTodos(int[] numeros) { // esto al apuntar a otro sitio si que cambia.
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] *= 2;
            System.out.println(numeros[i]);
        }
    }
}
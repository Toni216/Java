import com.sun.tools.jconsole.JConsoleContext;

import java.util.Arrays;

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
        System.out.println(numeroSinDup);
        duplicar(numeroSinDup);
        System.out.println(numeroSinDup);
        duplicar(numeroSinDup);
        System.out.println(numeroSinDup);
        duplicar(numeroSinDup);
        System.out.println(numeroSinDup);
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(numeros));
        duplicarTodos(numeros);
        System.out.println(Arrays.toString(numeros));
        duplicarTodos(numeros);
        System.out.println(Arrays.toString(numeros));
        duplicarTodos(numeros);
        System.out.println(Arrays.toString(numeros));
    }

    static void duplicar(int numero) { // esto simplemente multiplica el mismo número y no cambia
        numero *= 2;
    }

    static void duplicarTodos(int[] numeros) { // esto apunta a la dirección de cada puesto en el array, por lo que irá cambiando cada vez que se multiplique
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] *= 2;
        }
    }
}
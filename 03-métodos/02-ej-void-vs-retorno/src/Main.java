/**
 * Crea dos métodos:
 * mostrarMod(String nombre, String version) → no devuelve nada, solo imprime: Mod: Don't Go Too Far (v1.2.0)
 * formatearMod(String nombre, String version) → devuelve ese mismo texto como String.
 * En main, usa los dos.
 * Pregunta para responder en un comentario: ¿cuál de los dos es más reutilizable y por qué?
 * El más reutilizable es el formatearMod, ya que devuelve los valores.
 * (Pista: piensa en qué pasaría si mañana quieres guardar el texto en un archivo en vez de imprimirlo.)
 */
public class Main {
    public static void main(String[] args) {
        mostrarMod("Don't Go Too Far", "1.2.0");
        System.out.println(formatearMod("Don't Go Too Far", "1.2.0"));
    }

    static void mostrarMod(String nombre, String version) {
        System.out.println(nombre + " (v" + version + ")");
    }

    static String formatearMod(String nombre, String version) {
        return nombre + " (v" + version + ")";
    }
}
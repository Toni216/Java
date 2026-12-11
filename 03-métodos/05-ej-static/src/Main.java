import java.util.Scanner;

/**
 * Crea un método sin static llamado saludar() que imprima "Hola desde CipolloLand".
 *
 * Intenta llamarlo directamente desde main. Lee el error del compilador y cópialo en un comentario.
 * java: non-static method saludar() cannot be referenced from a static context
 *
 * Arréglalo de dos formas distintas (una en cada versión del código o comentando una de ellas).
 * Pista para la segunda forma: la clase en la que estás también se puede usar para crear un objeto con new.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = new Saludar();
        System.out.println(s);
    }

    void Saludar() {
        System.out.println("Hola desde CipolloLand");
    }
}

// No sé como hacerlo, no lo he dado.
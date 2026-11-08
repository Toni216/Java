import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int claveCorrecta = 1234;

        System.out.println("Ingrese la contraseña por favor:");
        int contraseña = sc.nextInt();

        if ( contraseña == claveCorrecta) {
            System.out.println("Acceso concedido.");
        } else {
            System.out.println("Acceso denegado.");
        }
    }
}
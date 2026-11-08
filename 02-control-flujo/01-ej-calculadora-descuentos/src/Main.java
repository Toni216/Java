import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el precio del producto");
        double precioProducto = sc.nextDouble();
        System.out.println("Ingrese el descuento");
        double descuento = sc.nextDouble();

        double precioFinal = precioProducto - ( precioProducto * descuento / 100 );

        System.out.println("El precio final con descuento es: " + precioFinal);
    }
}
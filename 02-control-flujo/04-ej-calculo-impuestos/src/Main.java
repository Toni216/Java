import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su salario anual");
        int salario = sc.nextInt();

        double tasaImpuesto;
        if (salario < 10000) {
            tasaImpuesto = 0.05;
        } else if (salario < 30000) {
            tasaImpuesto = 0.10;
        } else if (salario < 60000) {
            tasaImpuesto = 0.20;
        } else {
            tasaImpuesto = 0.30;
        }

        double pagar = (double)salario * tasaImpuesto;
        System.out.println("El impuesto a pagar es " + pagar);
    }
}
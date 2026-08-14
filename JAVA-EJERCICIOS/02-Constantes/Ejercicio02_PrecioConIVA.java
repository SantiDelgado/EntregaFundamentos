import java.util.Scanner;

public class Ejercicio02_PrecioConIVA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double IVA = 0.19;

        System.out.println("=== PRECIO CON IVA ===");

        System.out.print("Precio del producto: $");
        double precio = sc.nextDouble();

        double valorIVA = precio * IVA;
        double precioFinal = precio + valorIVA;

        System.out.println("Valor del IVA: $" + valorIVA);
        System.out.println("Precio final: $" + precioFinal);

        sc.close();
    }
}
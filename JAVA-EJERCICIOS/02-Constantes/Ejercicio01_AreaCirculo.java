import java.util.Scanner;

public class Ejercicio01_AreaCirculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double PI = 3.1416;

        System.out.println("=== AREA DE UN CIRCULO ===");

        System.out.print("Ingrese el radio: ");
        double radio = sc.nextDouble();

        double area = PI * radio * radio;

        System.out.println("El área del círculo es: " + area);

        sc.close();
    }
}
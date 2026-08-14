import java.util.Scanner;

public class Ejercicio01_MenuOperaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU DE OPERACIONES ===");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Primer número: ");
                double a = sc.nextDouble();
                System.out.print("Segundo número: ");
                double b = sc.nextDouble();
                System.out.println("Resultado: " + (a + b));
            } else if (opcion == 2) {
                System.out.print("Primer número: ");
                double a = sc.nextDouble();
                System.out.print("Segundo número: ");
                double b = sc.nextDouble();
                System.out.println("Resultado: " + (a - b));
            } else if (opcion == 3) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción inválida.");
            }

        } while (opcion != 3);

        sc.close();
    }
}
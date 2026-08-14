import java.util.Scanner;

public class Ejercicio02_MenuOpciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MENU ===");
        System.out.println("1. Saludar");
        System.out.println("2. Mostrar mensaje");
        System.out.println("3. Salir");

        System.out.print("Seleccione una opción: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("¡Hola! Bienvenido al programa.");
                break;
            case 2:
                System.out.println("Java permite construir programas de muchas formas.");
                break;
            case 3:
                System.out.println("Programa finalizado.");
                break;
            default:
                System.out.println("Opción inválida.");
        }

        sc.close();
    }
}
import java.util.Scanner;

public class Ejercicio01_DatosEstudiante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== DATOS DEL ESTUDIANTE ===");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.print("Estatura en metros: ");
        double estatura = sc.nextDouble();

        System.out.print("¿Es estudiante? (true/false): ");
        boolean estudiante = sc.nextBoolean();

        System.out.println("\n--- Información ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Estatura: " + estatura + " m");
        System.out.println("Es estudiante: " + estudiante);

        sc.close();
    }
}
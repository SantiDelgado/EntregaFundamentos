import java.util.Scanner;

public class Ejercicio01_Calificacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la nota (0.0 - 5.0): ");
        double nota = sc.nextDouble();

        if (nota >= 4.5) {
            System.out.println("Excelente");
        } else if (nota >= 4.0) {
            System.out.println("Muy bueno");
        } else if (nota >= 3.0) {
            System.out.println("Aceptable");
        } else {
            System.out.println("Debe mejorar");
        }

        sc.close();
    }
}
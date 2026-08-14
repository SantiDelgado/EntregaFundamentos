import java.util.Scanner;

public class Ejercicio03_KilometrosAMillas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double FACTOR_MILLA = 0.621371;

        System.out.println("=== KILOMETROS A MILLAS ===");

        System.out.print("Ingrese kilómetros: ");
        double kilometros = sc.nextDouble();

        double millas = kilometros * FACTOR_MILLA;

        System.out.println(kilometros + " km equivalen a " + millas + " millas.");

        sc.close();
    }
}
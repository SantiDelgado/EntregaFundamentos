import java.util.Scanner;

public class Ejercicio03_AprobadoReprobado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la nota final (0.0 - 5.0): ");
        double nota = sc.nextDouble();

        if (nota >= 3.0) {
            System.out.println("Aprobado.");
        } else {
            System.out.println("Reprobado.");
        }

        sc.close();
    }
}
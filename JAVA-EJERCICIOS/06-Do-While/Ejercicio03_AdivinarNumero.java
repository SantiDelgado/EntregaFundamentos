import java.util.Scanner;

public class Ejercicio03_AdivinarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numeroSecreto = 7;
        int intento;

        System.out.println("=== JUEGO DE ADIVINAR ===");
        System.out.println("Adivina el número secreto entre 1 y 10.");

        do {
            System.out.print("Ingrese su intento: ");
            intento = sc.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("El número secreto es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número secreto es menor.");
            }

        } while (intento != numeroSecreto);

        System.out.println("¡Correcto! Adivinaste el número.");

        sc.close();
    }
}
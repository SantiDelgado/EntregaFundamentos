import java.util.Scanner;

public class Ejercicio02_NumeroPositivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Ingrese un número positivo: ");
            numero = sc.nextInt();

            if (numero <= 0) {
                System.out.println("El número debe ser positivo.");
            }
        } while (numero <= 0);

        System.out.println("Número válido: " + numero);

        sc.close();
    }
}
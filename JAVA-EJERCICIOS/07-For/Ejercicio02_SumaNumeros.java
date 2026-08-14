import java.util.Scanner;

public class Ejercicio02_SumaNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números desea sumar?: ");
        int cantidad = sc.nextInt();

        double suma = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            double numero = sc.nextDouble();
            suma += numero;
        }

        System.out.println("La suma total es: " + suma);

        sc.close();
    }
}
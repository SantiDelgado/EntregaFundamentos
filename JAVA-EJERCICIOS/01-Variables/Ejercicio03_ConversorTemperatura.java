import java.util.Scanner;

public class Ejercicio03_ConversorTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONVERSOR DE TEMPERATURA ===");

        System.out.print("Temperatura en Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperatura en Fahrenheit: " + fahrenheit);

        sc.close();
    }
}
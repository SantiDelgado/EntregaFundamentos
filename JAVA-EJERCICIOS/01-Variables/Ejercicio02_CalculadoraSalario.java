import java.util.Scanner;

public class Ejercicio02_CalculadoraSalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA DE SALARIO ===");

        System.out.print("Salario por hora: ");
        double salarioHora = sc.nextDouble();

        System.out.print("Horas trabajadas: ");
        int horas = sc.nextInt();

        double salarioTotal = salarioHora * horas;

        System.out.println("Salario total: $" + salarioTotal);

        sc.close();
    }
}
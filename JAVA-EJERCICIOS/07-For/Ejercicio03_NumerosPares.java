import java.util.Scanner;

public class Ejercicio03_NumerosPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número límite: ");
        int limite = sc.nextInt();

        System.out.println("Números pares:");

        for (int i = 1; i <= limite; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}
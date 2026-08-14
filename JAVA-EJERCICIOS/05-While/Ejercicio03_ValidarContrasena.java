import java.util.Scanner;

public class Ejercicio03_ValidarContrasena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final String CONTRASENA_CORRECTA = "java123";
        String contrasena = "";

        while (!contrasena.equals(CONTRASENA_CORRECTA)) {
            System.out.print("Ingrese la contraseña: ");
            contrasena = sc.nextLine();

            if (!contrasena.equals(CONTRASENA_CORRECTA)) {
                System.out.println("Contraseña incorrecta. Intente nuevamente.");
            }
        }

        System.out.println("Acceso permitido.");

        sc.close();
    }
}
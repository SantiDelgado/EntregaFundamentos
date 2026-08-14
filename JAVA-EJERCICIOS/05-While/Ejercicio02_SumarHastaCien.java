public class Ejercicio02_SumarHastaCien {
    public static void main(String[] args) {
        int numero = 1;
        int suma = 0;

        while (numero <= 100) {
            suma += numero;
            numero++;
        }

        System.out.println("La suma de los números del 1 al 100 es: " + suma);
    }
}
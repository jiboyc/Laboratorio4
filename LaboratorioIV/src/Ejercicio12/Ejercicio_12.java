package Ejercicio12;
import java.util.Scanner;
public class Ejercicio_12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Menú:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        if (opcion == 1) {
            System.out.println("Resultado de la suma: " + (num1 + num2));
        } else if (opcion == 2) {
            System.out.println("Resultado de la resta: " + (num1 - num2));
        } else {
            System.out.println("Opción inválida");
        }
        scanner.close();
    }
}
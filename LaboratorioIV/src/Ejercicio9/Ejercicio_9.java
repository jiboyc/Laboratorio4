package Ejercicio9;
import java.util.Scanner;
public class Ejercicio_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.print("Ingrese el tercer número: ");
        double num3 = scanner.nextDouble();
        double mayor = Math.max(num1, Math.max(num2, num3));
        System.out.println("El número mayor es: " + mayor);
        scanner.close();
    }
}

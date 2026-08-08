package Ejercicio7;
import java.util.Scanner;
public class Ejercicio_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Ingrese un número: ");
            int numero = scanner.nextInt();
            System.out.println("Número válido: " + numero);
        } catch (Exception e) {
            System.out.println("Error: debe ingresar un número entero.");
        } finally {
            scanner.close();
        }
    }
}
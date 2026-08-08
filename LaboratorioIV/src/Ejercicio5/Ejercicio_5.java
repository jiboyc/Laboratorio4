package Ejercicio5;
import java.util.Scanner;
public class Ejercicio_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Ingrese su edad: ");
            int edad = scanner.nextInt();
            if (edad <= 0) {
                throw new IllegalArgumentException("La edad debe ser mayor a 0.");
            }
            System.out.println("Edad válida: " + edad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: debe ingresar un número entero.");
        } finally {
            scanner.close();
        }
    }
}
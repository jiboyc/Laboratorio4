package Ejercicio6;
import java.util.Scanner;
public class Ejercicio_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Ingrese el primer número: ");
            double num1 = scanner.nextDouble();
            System.out.print("Ingrese el segundo número: ");
            double num2 = scanner.nextDouble();
            if (num2 == 0) {
                throw new ArithmeticException("No se puede dividir entre 0.");
            }
            double resultado = num1 / num2;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: debe ingresar números válidos.");
        } finally {
            scanner.close();
        }
    }
}
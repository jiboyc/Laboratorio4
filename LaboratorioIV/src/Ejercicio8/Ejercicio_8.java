package Ejercicio8;
public class Ejercicio_8 {
    public static void main(String[] args) {
        double[] notas = {85.5, 90.0, 78.5, 88.0, 92.5};
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        double promedio = suma / notas.length;
        System.out.println("Notas ingresadas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
        System.out.println("Promedio: " + promedio);
    }
}

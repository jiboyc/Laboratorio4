package Ejercicio4;
public class Ejercicio_4 {
    public static void main(String[] args) {
        Material libro = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        Material revista = new Revista("National Geographic", "Varios", 120);
        System.out.println("Información del material:");
        libro.mostrarInformacion();
        System.out.println();
        revista.mostrarInformacion();
    }
}
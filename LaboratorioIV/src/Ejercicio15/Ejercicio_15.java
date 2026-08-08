package Ejercicio15;
public class Ejercicio_15 {
    public static void main(String[] args) {
        try {
            Empleado tiempoCompleto = new EmpleadoTiempoCompleto("Ana", 2500.0);
            Empleado porHoras = new EmpleadoPorHoras("Luis", 20.0, 40);
            System.out.println("Empleado a tiempo completo:");
            tiempoCompleto.mostrarDetalles();
            System.out.println();
            System.out.println("Empleado por horas:");
            porHoras.mostrarDetalles();
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}
package Ejercicio15;
public abstract class Empleado {
    protected String nombre;
    public Empleado(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }
    public abstract double calcularPago();
    public abstract void mostrarDetalles();
}

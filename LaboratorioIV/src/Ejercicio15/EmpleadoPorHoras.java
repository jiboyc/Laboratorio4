package Ejercicio15;
public class EmpleadoPorHoras extends Empleado {
    private final double precioHora;
    private final int horasTrabajadas;
    public EmpleadoPorHoras(String nombre, double precioHora, int horasTrabajadas) {
        super(nombre);
        if (precioHora <= 0) {
            throw new IllegalArgumentException("El precio por hora debe ser mayor a 0.");
        }
        if (horasTrabajadas <= 0) {
            throw new IllegalArgumentException("Las horas trabajadas deben ser mayores a 0.");
        }
        this.precioHora = precioHora;
        this.horasTrabajadas = horasTrabajadas;
    }
    @Override
    public double calcularPago() {
        return precioHora * horasTrabajadas;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: Por horas");
        System.out.println("Pago por horas: Q" + calcularPago());
    }
}

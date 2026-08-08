package Ejercicio15;

public class EmpleadoTiempoCompleto extends Empleado {
    private final double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, double salarioMensual) {
        super(nombre);
        if (salarioMensual <= 0) {
            throw new IllegalArgumentException("El salario mensual debe ser mayor a 0.");
        }
        this.salarioMensual = salarioMensual;
    }
    @Override
    public double calcularPago() {
        return salarioMensual;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: Tiempo completo");
        System.out.println("Pago mensual: Q" + calcularPago());
    }
}

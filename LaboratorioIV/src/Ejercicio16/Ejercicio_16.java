package Ejercicio16;
public class Ejercicio_16 {
    public static void main(String[] args) {
        Producto productoFisico = new ProductoFisico("Laptop", 1200.0, 2.5);
        Producto productoDigital = new ProductoDigital("Software", 99.99, "descarga inmediata");
        System.out.println("Producto físico:");
        productoFisico.mostrarDetalles();

        System.out.println("\nProducto digital:");
        productoDigital.mostrarDetalles();
    }
}
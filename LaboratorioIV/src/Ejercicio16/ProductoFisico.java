package Ejercicio16;
public class ProductoFisico extends Producto {
    private double peso;
    public ProductoFisico(String nombre, double precio, double peso) {
        super(nombre, precio);
        this.peso = peso;
    }
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("Tipo: Físico");
        System.out.println("Peso: " + peso + " kg");
    }
}

package Ejercicio16;
public class ProductoDigital extends Producto {
    private String tipoEntrega;
    public ProductoDigital(String nombre, double precio, String tipoEntrega) {
        super(nombre, precio);
        this.tipoEntrega = tipoEntrega;
    }
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("Tipo: Digital");
        System.out.println("Entrega: " + tipoEntrega);
    }
}

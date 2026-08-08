package Ejercicio2;
public class Moto extends Vehiculo {
    private boolean tieneMaletero;
    public Moto(String marca, String modelo, int año, boolean tieneMaletero) {
        super(marca, modelo, año);
        this.tieneMaletero = tieneMaletero;
    }
    public boolean isTieneMaletero() {
        return tieneMaletero;
    }
    public void setTieneMaletero(boolean tieneMaletero) {
        this.tieneMaletero = tieneMaletero;
    }
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Maletero: " + (tieneMaletero ? "Sí" : "No"));
    }
}

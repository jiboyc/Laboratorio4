package Ejercicio4;
public class Revista extends Material {
    private int numero;
    public Revista(String titulo, String autor, int numero) {
        super(titulo, autor);
        this.numero = numero;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Revista");
        System.out.println("Número: " + numero);
    }
}

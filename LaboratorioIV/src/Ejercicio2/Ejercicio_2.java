package Ejercicio2;
public class Ejercicio_2 {
    public static void main(String[] args) {
        Vehiculo carro = new Carro("Toyota", "Corolla", 2023, 4);
        Vehiculo moto = new Moto("Honda", "CBR500", 2024, true);
        System.out.println("Datos del carro:");
        carro.mostrarDatos();
        System.out.println();
        System.out.println("Datos de la moto:");
        moto.mostrarDatos();
    }
}
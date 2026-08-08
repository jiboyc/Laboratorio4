package Ejercicio1;
public class Ejercicio_1 {
    public static void main(String[] args) {
        Animal perro = new Perro("Max");
        Animal gato = new Gato("Milo");
        System.out.println("Comportamiento polimórfico:");
        perro.hacerSonido();
        gato.hacerSonido();
    }
}
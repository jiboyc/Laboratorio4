package Ejercicio3;
public class Ejercicio_3 {
    public static void main(String[] args) {
        Pago pagoTarjeta = new PagoTarjeta(150.50);
        Pago pagoEfectivo = new PagoEfectivo(80.00);
        System.out.println("Procesando pagos....");
        pagoTarjeta.procesarPago();
        pagoEfectivo.procesarPago();
    }
}
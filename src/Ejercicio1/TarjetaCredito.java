package Ejercicio1;

public class TarjetaCredito {
    private String numero;
    private double limite;

    public TarjetaCredito(String numero, double limite) {
        this.numero = numero;
        this.limite = limite;
    }

    public  void infoTarjeta(){
        IO.println("-> Tarjeta Nro: " + numero + " | Limite: $" + limite);
    }
}

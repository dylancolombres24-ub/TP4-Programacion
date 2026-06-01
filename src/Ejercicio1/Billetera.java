package Ejercicio1;

import java.util.ArrayList;

class Billetera {
    private ArrayList<Cuenta> cuentas;
    private ArrayList<TarjetaCredito> tarjetasAsociadas;

    public Billetera(double saldoPesos, double saldoDolares) {
        this.cuentas = new ArrayList<>();
        this.tarjetasAsociadas = new ArrayList<>();

        cuentas.add(new CuentaPesos(saldoPesos));
        cuentas.add(new CuentaDolares(saldoDolares));
    }

    public void asociarTarjeta(TarjetaCredito tarjeta){
        tarjetasAsociadas.add(tarjeta);
        IO.println("Tarjeta vinculada exitosamente a la billetera.");
    }

    public ArrayList<TarjetaCredito> desvincularTarjetas() {
        ArrayList<TarjetaCredito> aMigrar = new ArrayList<>(this.tarjetasAsociadas);
        this.tarjetasAsociadas.clear();
        return aMigrar;
    }

    public double calcularSaldoConsolidadoEnPesos(double cotizacionDolar) {
        double total = 0;
        for (Cuenta c : cuentas) {
            if (c.getMoneda().equals("USD")){
                total += c.getSaldo() * cotizacionDolar;
            } else {
                total += c.getSaldo();
            }
        }
        return total;
    }

    public void mostrarEstado() {
        IO.println("\n--- ESTADO DE LA BILLETERA ---");
        for (Cuenta c : cuentas) {
            IO.println("-> Cuenta en " + c.getMoneda() + ": $" + c.getSaldo());
        }

        IO.println("Tarjetas vinculadas:");
        if (tarjetasAsociadas.isEmpty()) IO.println("     Ninguna");
        for (TarjetaCredito t : tarjetasAsociadas) t.infoTarjeta();
    }
}

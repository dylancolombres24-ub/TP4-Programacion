package Ejercicio1;

abstract class Cuenta {
    protected String moneda;
    protected double saldo;

    public Cuenta(String moneda, double saldoInicial) {
        this.moneda = moneda;
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getMoneda() {
        return moneda;
    }
}

class CuentaPesos extends Cuenta {
    public CuentaPesos(double saldoInicial) {
        super("ARS", saldoInicial);
    }
}

class CuentaDolares extends Cuenta {
    public CuentaDolares(double saldoInicial) {
        super("USD", saldoInicial);
    }
}

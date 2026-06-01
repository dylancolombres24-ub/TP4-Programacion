package Ejercicio1;

import java.util.ArrayList;

class Usuario {
    private String nombre;
    private Billetera billetera;

    public Usuario(String nombre, double pesosIniciales, double dolaresIniciales) {
        this.nombre = nombre;
        this.billetera = new Billetera(pesosIniciales, dolaresIniciales);
    }

    public Billetera getBilletera() {
        return billetera;
    }

    public ArrayList<TarjetaCredito> eliminarUsuario() {
        IO.println("\n[SISTEMA] Eliminando al usuario: " + nombre);
        IO.println("[SISTEMA] Detruyendo billetera global...");
        IO.println("[SISTEMA] Destruyendo Cuenta Pesos y Cuenta Dolares...");

        ArrayList<TarjetaCredito> tarjetasSalvadas = billetera.desvincularTarjetas();
        this.billetera = null;
        IO.println("[SISTEMA] Usuario eliminado. Cuentas destruidas.");
        return tarjetasSalvadas;
    }
}

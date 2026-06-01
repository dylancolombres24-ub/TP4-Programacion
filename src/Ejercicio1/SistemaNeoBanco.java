package Ejercicio1;

import java.util.ArrayList;

public class SistemaNeoBanco {
    void main() {
        TarjetaCredito visaTomas = new TarjetaCredito("4517-XXXX-XXXX-1122", 500000);
        Usuario Tomas = new Usuario("Tomas Ferreyra", 150000, 400);

        Tomas.getBilletera().asociarTarjeta(visaTomas);
        Tomas.getBilletera().mostrarEstado();

        double total = Tomas.getBilletera().calcularSaldoConsolidadoEnPesos(1000);
        IO.println("\nSaldo total consolidado en ARS: $" + total);

        ArrayList<TarjetaCredito> tarjetasMigradas = Tomas.eliminarUsuario();

        IO.println("\n--- VERIFICACION POST-DESTRUCION ---");
        IO.println("Las siguientes tarjetas sobrevivieron al cierre y pueden migrar:");
        for (TarjetaCredito t : tarjetasMigradas) {
            t.infoTarjeta();
        }
    }
}

package Ejercicio3;

import java.util.ArrayList;

class TrenAzucarero {
    private String idTren;
    private String locomotora;
    private HojaRuta hojaRuta;
    private ArrayList<VagonCañero> vagones;

    public TrenAzucarero(String idTren, String locomotora, String codigoViaje, String destino) {
        this.idTren = idTren;
        this.locomotora = locomotora;
        this.vagones = new ArrayList<>();
        this.hojaRuta = new HojaRuta(codigoViaje, destino);
    }

    public void engancharVagon(VagonCañero vagon) {
        this.vagones.add(vagon);
        IO.println("[LOGISTICA] Vagon " + vagon.getIdVagon() + " enganchando al Tren " + idTren);
    }

    public ArrayList<VagonCañero> desengancharTodosLosVagones() {
        IO.println("[LOGISTICA] Desenganchando flota de vagones del Tren " + idTren + "...");
        ArrayList<VagonCañero> vagonesLiberados = new ArrayList<>(this.vagones);
        this.vagones.clear();
        return vagonesLiberados;
    }

    public double calcularCapacidadTotalToneladas() {
        double capacidadTotal = 0;
        for (VagonCañero v : vagones) {
            capacidadTotal += v.getCapacidadToneladas();
        }
        return capacidadTotal;
    }

    public void estadoDelTren() {
        IO.println("\n=== ESTADO DEL TREN AZUCARERO: " + idTren + " ===");
        IO.println("-> Locomotora: " + locomotora);
        if (hojaRuta != null) {
            hojaRuta.mostrarDetallesRuta();
        } else {
            IO.println("-> [ALERTA] Tren sin Hoja de Ruta activa (Cancelado).");
        }

        IO.println("-> Cantidad de Vagones Enganchados: " + vagones.size());
        IO.println("-> Carga Total Disponible: " + calcularCapacidadTotalToneladas() + " Toneladas de Zafra.");
    }

    public ArrayList<VagonCañero> cancelarViaje() {
        IO.println("\n[AVISO CENTRAL] ¡VIAJE CANCELADO para el Tren " + idTren + "!");
        IO.println("[SISTEMA] Destruyendo y anulando la Hoja de Ruta por perdida de validez tecnica...");

        this.hojaRuta = null;

        return desengancharTodosLosVagones();
    }
}

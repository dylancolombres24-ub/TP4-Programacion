package Ejercicio3;

import java.util.ArrayList;

public class SisemaLogisticaAzucar {
    void main() {
        VagonCañero v1 = new VagonCañero("VAG-01", 30.5);
        VagonCañero v2 = new VagonCañero("VAG-02", 28.0);
        VagonCañero v3 = new VagonCañero("VAG-03", 35.0);

        TrenAzucarero trenZafra1= new TrenAzucarero("TREN-NORTE---04", "General Motors GT22", "HR-2026-ZAFRA", "Ingenio Concepcion");

        IO.println("=== PREPARANDO LOGISTICA DE CARGA ===");
        trenZafra1.engancharVagon(v1);
        trenZafra1.engancharVagon(v2);
        trenZafra1.engancharVagon(v3);

        trenZafra1.estadoDelTren();

        ArrayList<VagonCañero> vagonesDisponiblesParaReasignar = trenZafra1.cancelarViaje();

        trenZafra1.estadoDelTren();

        IO.println("\n=== PATIO DE MANIOBRAS (VAGONES DISPONIBLES) ===");
        IO.println("Vagones listos para ser asignados a un nuevo convoy:");
        for (VagonCañero v : vagonesDisponiblesParaReasignar) {
            IO.println("-> Vagon ID: " + v.getIdVagon() + " | Capacidad: " + v.getCapacidadToneladas() + " Tns.");
        }
    }
}

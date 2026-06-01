package Ejercicio5;

import java.util.ArrayList;

public class SistemaEsports {
    void main() {
        Jugador j1 = new Jugador("Coldzera", "In-Game Leader", 24500);
        Jugador j2 = new Jugador("FalleN", "Awper", 28100);

        Equipo equipoMIBR = new Equipo("MIBR (Made in Brazil)");

        IO.println("=== MERCADO DE PASES E-SPORTS ===");
        equipoMIBR.ficharJugador(j1);
        equipoMIBR.ficharJugador(j2);

        IO.println("\n=== CRONICA DEL TORNEO ===");
        equipoMIBR.ganarTorneo("Intel Extreme Masters (IEM) Katowice");
        equipoMIBR.ganarTorneo("ESL Pro League");

        equipoMIBR.mostrarPerfilEquipo();

        ArrayList<Jugador> mercadoAgentesLibres = equipoMIBR.disolverEquipo();

        IO.println("\n=== PANEL DE AGENTES LIBRES ===");
        IO.println("Jugadores que conservan sus estadisticas individuales y buscan club:");
        for (Jugador al : mercadoAgentesLibres) {
            IO.println("-> Agente Libre: " + al.getNickname() + " listo para negociar contrato");
        }
    }
}

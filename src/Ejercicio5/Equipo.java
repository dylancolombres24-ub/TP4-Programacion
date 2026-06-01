package Ejercicio5;

import java.util.ArrayList;

class Equipo {
    private String nombreEquipo;
    private HistorialTrofeos vitrina;
    private ArrayList<Jugador> roster;

    public Equipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
        this.roster = new ArrayList<>();
        this.vitrina = new HistorialTrofeos();
    }

    public void ficharJugador(Jugador j) {
        this.roster.add(j);
        IO.println("[FICHAJE] " + j.getNickname() + " se unio a " + nombreEquipo);
    }

    public void ganarTorneo(String torneo) {
        IO.println("[CAMPEONES] " + nombreEquipo + " ha ganado la " + torneo + "!");
        this.vitrina.registrarPremio(torneo);
    }

    public void mostrarPerfilEquipo() {
        IO.println("\n=== PERFIL DE ESCUADRA: " + nombreEquipo + " ===");
        IO.println("     Roster Activo:");
        for (Jugador j : roster) {
            j.mostrarEstadisticas();
        }
        vitrina.mostrarVitrina();
    }

    public ArrayList<Jugador> disolverEquipo() {
        IO.println("\n[FEDERACON] ¡Disolviendo juridicamente al equipo " + nombreEquipo + "!");
        IO.println("[SISTEMA] Destruyendo historial de vitrinas de la entidad activa...");

        this.vitrina = null;

        IO.println("[SITEMAS] Liberando jugadores al mercado de pases...");
        ArrayList<Jugador> agentesLibres = new ArrayList<>(this.roster);
        this.roster.clear();

        IO.println("[SITEMA] La escuadra " + nombreEquipo + " ha dejado de existir oficialmente.");
        return agentesLibres;
    }
}

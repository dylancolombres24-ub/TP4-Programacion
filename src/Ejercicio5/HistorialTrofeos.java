package Ejercicio5;

import java.util.ArrayList;

class HistorialTrofeos {
    private ArrayList<String> trofeos;

    public HistorialTrofeos() {
        this.trofeos = new ArrayList<>();
    }

    public void mostrarVitrina() {
        IO.println("    Vitrina de Premios:");
        if (trofeos.isEmpty()) {
            IO.println("           * Sin trofeos oficiales registrados.");
        } else {
            for (String t : trofeos) {
                IO.println("        * copa: " + t);
            }
        }
    }

    public void registrarPremio(String torneo) {

    }
}

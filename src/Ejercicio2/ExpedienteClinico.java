package Ejercicio2;

import java.util.ArrayList;

class ExpedienteClinico {
    private ArrayList<EntradaMedica> entradas;

    public ExpedienteClinico() {
        this.entradas = new ArrayList<>();
    }

    public void nuevaConsulta(String fecha, String diagnostico, String receta, Medico medico) {
        EntradaMedica nuevaEntrada = new EntradaMedica(fecha, diagnostico, receta, medico.getNombre());
        this.entradas.add(nuevaEntrada);
    }

    public void generarReporteHistorico () {
        if (entradas.isEmpty()) {
            IO.println("     Expediente vacio (sin consultas registradas).");
            return;
        }

        for (EntradaMedica entrada : entradas) {
            entrada.imprimirEntrada();
        }
    }

}

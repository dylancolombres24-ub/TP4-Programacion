package Ejercicio6;

import java.util.ArrayList;

class Serie {
    private String tituloSerie;
    private String genero;
    private ArrayList<Temporada> temporadas;

    public Serie(String tituloSerie, String genero) {
        this.tituloSerie = tituloSerie;
        this.genero = genero;
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(int nroTemporada) {
        Temporada nuevaTemporada = new Temporada(nroTemporada);
        this.temporadas.add(nuevaTemporada);
    }

    public Temporada getTemporada(int nroTemporada) {
        for (Temporada t : temporadas) {
            if (t.getNumeroTemporada() == nroTemporada) return t;
        }
        return null;
    }

    public int calcularDuracionTotalSerieMinutos() {
        int acumuladorMinutos = 0;
        for (Temporada t : temporadas) {
            acumuladorMinutos += t.calcularDuracionTemporadaMinutos();
        }
        return acumuladorMinutos;
    }

    public void mostrarFichaCatalogo() {
        IO.println("\n=== CATALOGO STREAMING ===");
        IO.println("SERE: " + tituloSerie + " | Genero: " + genero);
        IO.println("DURACION TOTAL: " + calcularDuracionTotalSerieMinutos() + " minutos.");
        for (Temporada t : temporadas) {
            t.mostrarTemporada();
        }
    }

    public void darDeBajaserie() {
        IO.println("\n[CATALOGO] Retirando los derechos de distribucion de: " + tituloSerie);
        IO.println("[SISTEMA] Purgando temporadas y episodios asociados en cascada..." );

        this.temporadas = null;

        IO.println("[SISTEMA] Archivos multimedia borrados del servidor. Limpieza finalizada.");
    }
}

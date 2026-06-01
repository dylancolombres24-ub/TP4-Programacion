package Ejercicio6;

import java.util.ArrayList;

class Temporada {
    private int numeroTemporada;
    private ArrayList<Episodio> episodios;

    public Temporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
        this.episodios = new ArrayList<>();
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void agregarEpisodio(String titulo, int numero, int duracionMinutos) {
        Episodio nuevoEpisodio = new Episodio(titulo, numero, duracionMinutos);
        this.episodios.add(nuevoEpisodio);
    }

    public Episodio getEpisodio(int numero) {
        for (Episodio e : episodios) {
            if (e.getDuracionMinutos() == numero) return e;
        }
        return episodios.get(numero - 1);
    }

    public int calcularDuracionTemporadaMinutos() {
        int minutosTotales = 0;
        for (Episodio e : episodios) {
            minutosTotales += e.getDuracionMinutos();
        }
        return minutosTotales;
    }

    public void mostrarTemporada() {
        IO.println("      -> Temporada " + numeroTemporada + " (" + calcularDuracionTemporadaMinutos() + " minutos totales");
        for (Episodio e : episodios) {
            e.mostrarDetallesEpisodio();
        }
    }
}

package Ejercicio6;

import java.util.ArrayList;

class Episodio {
    private String titulo;
    private int numero;
    private int duracionMinutos;
    private ArrayList<Actor> elenco;

    public Episodio(String titulo, int numero, int duracinMinutos) {
        this.titulo = titulo;
        this.numero = numero;
        this.duracionMinutos = duracinMinutos;
        this.elenco = new ArrayList<>();
    }
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void asociarActor(Actor actor) {
        this.elenco.add(actor);
    }

    public void mostrarDetallesEpisodio() {
        IO.println("      - Ep " + numero + ": " + titulo + "( " + duracionMinutos + " min | Elenco: ");
        if (elenco.isEmpty()) {
            IO.println("No especificado");
        } else {
            for (int i = 0; i < elenco.size(); i++) {
                IO.print(elenco.get(i).getNombreArtistico() + (i == elenco.size() - 1 ? "" : ", "));
            }
            IO.println();
        }

    }
}

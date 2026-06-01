package Ejercicio6;

public class SistemaStreaming {
    void main() {
        Actor actor1 = new Actor("Bryan Cranston", "Walther White");
        Actor actor2 = new Actor("Aaron Paul", "Jesse Pinkman");

        Serie breakingBad = new Serie("Breaking Bad", "Drama/Suspenso");

        breakingBad.agregarTemporada(1);

        Temporada temp1 = breakingBad.getTemporada(1);
        temp1.agregarEpisodio("Pilot", 1, 58);
        temp1.agregarEpisodio("Cat'ssss in the bag...", 2, 48);

        temp1.getEpisodio(1).asociarActor(actor1);
        temp1.getEpisodio(1).asociarActor(actor2);
        temp1.getEpisodio(2).asociarActor(actor1);

        breakingBad.mostrarFichaCatalogo();

        breakingBad.darDeBajaserie();

        IO.println("\n=== SINDICATO DE ACTORES ===");
        IO.println("Los artistas siguen registrados en el sistema global");
        IO.println("-> Actor: " + actor1.getNombreArtistico());
        IO.println("-> Actor: " + actor2.getNombreArtistico());
    }
}

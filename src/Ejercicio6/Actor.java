package Ejercicio6;

class Actor {
    private String nombreReal;
    private String nombreArtistico;

    public Actor(String nombreReal, String nombreArtistico) {
        this.nombreReal = nombreReal;
        this.nombreArtistico = nombreArtistico;
    }

    public String getNombreArtistico() {
        return nombreArtistico;
    }
}

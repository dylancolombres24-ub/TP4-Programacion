package Ejercicio3;

class VagonCañero {
    private String idVagon;
    private double capacidadToneladas;

    public VagonCañero(String idVagon, double capacidadToneladas) {
        this.idVagon = idVagon;
        this.capacidadToneladas = capacidadToneladas;
    }

    public double getCapacidadToneladas() {
        return capacidadToneladas;
    }

    public String getIdVagon() {
        return idVagon;
    }
}

package Ejercicio4;

class Mobiliario {
    private String idMueble;
    private String tipo;

    public Mobiliario(String idMueble, String tipo) {
        this.idMueble = idMueble;
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return tipo + " (ID: " + idMueble + ")";
    }
}

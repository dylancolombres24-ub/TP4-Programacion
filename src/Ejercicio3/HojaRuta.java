package Ejercicio3;

class HojaRuta {
    private String codigoViaje;
    private String ingenioDestino;

    public HojaRuta(String codigoViaje, String ingenioDestino) {
        this.codigoViaje = codigoViaje;
        this.ingenioDestino = ingenioDestino;
    }

    public void mostrarDetallesRuta() {
        IO.println("-> Hoja de Ruta [" + codigoViaje + "] con Destino a: " + ingenioDestino);
    }
}

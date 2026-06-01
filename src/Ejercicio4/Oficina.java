package Ejercicio4;

import java.util.ArrayList;

class Oficina {
    private String nroOficina;
    private int capacidadPersonas;
    private boolean disponible;
    private ArrayList<Mobiliario> inventarioMobiliario;

    public Oficina(String nroOficina, int capacidadPersonas) {
        this.nroOficina = nroOficina;
        this.capacidadPersonas = capacidadPersonas;
        this.disponible = true;
        this.inventarioMobiliario = new ArrayList<>();
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getNroOficina() {
        return nroOficina;
    }

    public void asignarMueble(Mobiliario mueble) {
        this.inventarioMobiliario.add(mueble);
    }

    public ArrayList<Mobiliario> vaciarMobiliarioPorRemodelacion() {
        IO.println("[REMODELACION] Vaciando Mobilario de la oficina " + nroOficina + "...");
        ArrayList<Mobiliario> depositoTemporal = new ArrayList<>(this.inventarioMobiliario);
        this.inventarioMobiliario.clear();
        return depositoTemporal;
    }

    public void mostrarDetallesOficinaa() {
        IO.println("     -> Oficina Nro: " + nroOficina + " | Capacidad: " + capacidadPersonas + " pers.");
        IO.println("     Mobiliario asignado:");
        if (inventarioMobiliario.isEmpty()) {
            IO.println("       * Ninguno (vacia por remodelacion)");
        } else {
            for (Mobiliario m : inventarioMobiliario) {
                IO.println("       * " + m.getDescripcion());
            }
        }
    }
}

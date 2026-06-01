package Ejercicio4;

import java.util.ArrayList;

class Edificio {
    private String nombreEdificio;
    private String ciudad;
    private ArrayList<Oficina> oficinas;

    public Edificio(String nombreEdificio, String ciudad) {
        this.nombreEdificio = nombreEdificio;
        this.ciudad = ciudad;
        this.oficinas = new ArrayList<>();
    }

    public void agregarOficina(String nro, int capacidad) {
        Oficina nuevaOficina = new Oficina(nro, capacidad);
        this.oficinas.add(nuevaOficina);
    }

    public Oficina getOficina(String nro) {
        for (Oficina o : oficinas) {
            if (o.getNroOficina().equals(nro)) return o;
        }
        return null;
    }

    public void listarOficinasDisponbles() {
        IO.println("\n=== OFICINAS DISPONIBLES EN EDIFICOS: " + nombreEdificio + " (" + ciudad + ") ===");
        boolean hayDisponibes = false;
        for (Oficina o : oficinas) {
            if (o.isDisponible()) {
                o.mostrarDetallesOficinaa();
                hayDisponibes = true;
            }
        }
        if (!hayDisponibes) IO.println("  No hay oficinas disponibles en este momento.");
    }

    public void demolerEdificio() {
        IO.println("\n[URBANISMO] Cerrando y demoliendo el Edificio: " + nombreEdificio);
        IO.println("[SISTEMA] Destruyendo estructuras de todas las oficinas internas...");

        this.oficinas = null;

        IO.println("[SISEMA] Edificio destruido. Las oficinas dejaron de existir.");
    }
}

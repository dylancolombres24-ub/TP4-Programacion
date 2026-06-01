package Ejercicio7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Facultad {
    private String nombre;
    private List<Carrera> carreras;

    public Facultad(String nombre) {
        this.nombre = nombre;
        this.carreras = new ArrayList<>();
    }

    public void abrirCarrera(String nombreCarrera, String añoPlan) {
        Carrera nuevaCarrera = new Carrera(nombreCarrera, añoPlan);
        this.carreras.add(nuevaCarrera);
    }

    public List<Carrera> getCarreras() {
        return Collections.unmodifiableList(carreras);
    }

    public String getNombre() {
        return nombre;
    }
}


package Ejercicio7;

import java.util.ArrayList;
import java.util.List;

public class Docente {
    private String legajo;
    private String nombre;
    private List<Materia> materiasAsignadas;
    private static final int MAX_HORAS_PERMITIDAS = 40;

    public Docente(String legajo, String nombre) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.materiasAsignadas = new ArrayList<>();
    }

    public boolean asignarMateria(Materia materia) {
        int cargaActual = calcularCargaHorariaActual();
        if (cargaActual + materia.getCargaHorariaSemanal() <= MAX_HORAS_PERMITIDAS) {
            this.materiasAsignadas.add(materia);
            return true;
        }
        return false;
    }

    public int calcularCargaHorariaActual() {
        return materiasAsignadas.stream().mapToInt(Materia::getCargaHorariaSemanal).sum();
    }

    public String getNombre() { return nombre; }
    public String getLegajo() { return legajo; }
}


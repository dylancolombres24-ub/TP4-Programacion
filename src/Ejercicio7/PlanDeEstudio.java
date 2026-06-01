package Ejercicio7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PlanDeEstudio {
    private String añoContrato;
    private List<Materia> materias;

    public PlanDeEstudio(String añoContrato) {
        this.añoContrato = añoContrato;
        this.materias = new ArrayList<>();
    }

    public void agregarMateria(Materia materia) {
        if (materia != null) {
            this.materias.add(materia);
        }
    }

    public int calcularCargaHorariaTotal() {
        return materias.stream().mapToInt(Materia::getCargaHorariaSemanal).sum();
    }


    public List<Materia> getMaterias() {
        return Collections.unmodifiableList(materias);
    }

    public String getAñoContrato() {
        return añoContrato;
    }
}


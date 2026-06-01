package Ejercicio7;

class Carrera {
    private String nombre;
    private PlanDeEstudio planDeEstudio;

    public Carrera(String nombre, String añoPlan) {
        this.nombre = nombre;
        this.planDeEstudio = new PlanDeEstudio(añoPlan);
    }

    public String getNombre() { return nombre; }

    public PlanDeEstudio getPlanDeEstudio() {
        return this.planDeEstudio;
    }

    public boolean validarEstructuraCarrera() {
        return !planDeEstudio.getMaterias().isEmpty() && planDeEstudio.calcularCargaHorariaTotal() >= 4;
    }
}


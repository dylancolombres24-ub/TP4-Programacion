package Ejercicio2;

class EntradaMedica {
    private String fecha;
    private String diagnostico;
    private String receta;
    private String nombreMedico;

    EntradaMedica(String fecha, String diagnostico, String receta, String nombreMedico) {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.receta = receta;
        this.nombreMedico = nombreMedico;
    }

    public void imprimirEntrada() {
        IO.println("[" + fecha + "] Atendido por: " + nombreMedico);
        IO.println("    Diagnostico: " + diagnostico);
        IO.println("    Receta: " + receta);
        IO.println("---------------------------------------------------");
    }
}

package Ejercicio2;

class Paciente {
    private String dni;
    private String nombre;
    private ExpedienteClinico expediente;

    public Paciente(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
        this.expediente = new ExpedienteClinico();
    }

    public ExpedienteClinico getExpediente() {
        return expediente;
    }

    public String getNombre() {
        return nombre;
    }

    public void darDeBajaDelSistema() {
        IO.println("\n[SISTEMA DE PRIVACIDAD] Dando de baja al paciente: " + nombre);
        IO.println("[SISTEMA DE PRIVACIDAD] Eliminando Expediente Clinico de forma segura...");
        IO.println("[SISTEMA DE PRIVACIDAD] Purgando todas las Entradas Medicas asociadas...");

        this.expediente = null;
        IO.println("[SISTEMA DE PRIVACIDAD] Paciente destruido por completo del hospital.");
    }
}

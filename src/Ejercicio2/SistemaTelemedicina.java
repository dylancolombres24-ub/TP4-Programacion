package Ejercicio2;

public class SistemaTelemedicina {
    void main(){
        Medico drAguirrez = new Medico("M.N. 12345", "Carlos Aguirrez", "Cardiologo");
        Medico draGimenez = new Medico("M.N. 67890", "Ana Gimenez", "Neurlogia");

        Paciente paciente = new Paciente("40.111.222", "Mariano Victoria");

        IO.println("=== REGISTRANDO CONSULTAS (TELEMEDICINA) ===");

        paciente.getExpediente().nuevaConsulta("2026-05-10", "Arritmia leve", "Atenolol 50mg", drAguirrez);
        paciente.getExpediente().nuevaConsulta("2026-05-29", "Cefalea tensional", "Ibuprofeno 600mg", draGimenez);

        IO.println("\n=== EVOLUCION HISTORICA DE: " + paciente.getNombre() + " ===");
        paciente.getExpediente().generarReporteHistorico();

        paciente.darDeBajaDelSistema();

        IO.println("\n=== VERIFICACION DE ENTIDADES DE PERSONAL ===");
        IO.println("El staff medico sigue activo en la cartilla del hospital:");
        IO.println("-> Dr. " + drAguirrez.getNombre() + " | Especialidad: " + drAguirrez.getEspecialidad());
        IO.println("-> Dra. " + draGimenez.getNombre() + " | Especialidad: " + draGimenez.getEspecialidad());
    }
}

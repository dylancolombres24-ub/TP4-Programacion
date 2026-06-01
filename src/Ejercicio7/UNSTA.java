package Ejercicio7;

public class UNSTA {
    void main() {
        System.out.println("=== INICIANDO SISTEMA DE PLANIFICACIÓN ACADÉMICA ===\n");

        Materia programacion1 = new Materia("PROG1", "Programación I", 6);
        Materia algebra = new Materia("ALGE1", "Álgebra", 4);
        Materia oop = new Materia("POO", "Programación Orientada a Objetos", 6);
        Materia baseDatos = new Materia("BD1", "Bases de Datos I", 30); // Materia con mucha carga

        Facultad ingenieria = new Facultad("Facultad de Ingeniería");

        ingenieria.abrirCarrera("Ingeniería Informática", "Plan 2026");

        Carrera informatica = ingenieria.getCarreras().get(0);
        informatica.getPlanDeEstudio().agregarMateria(programacion1);
        informatica.getPlanDeEstudio().agregarMateria(algebra);
        informatica.getPlanDeEstudio().agregarMateria(oop);


        System.out.println("¿La carrera " + informatica.getNombre() + " es válida? "
                + (informatica.validarEstructuraCarrera() ? "SÍ" : "NO"));
        System.out.println("Carga horaria total de la carrera: "
                + informatica.getPlanDeEstudio().calcularCargaHorariaTotal() + " horas.\n");


        Docente docente1 = new Docente("D001", "Carlos Gómez");

        System.out.println("--- Asignando materias a " + docente1.getNombre() + " ---");

        asignarYMostrar(docente1, programacion1);

        asignarYMostrar(docente1, oop);

        System.out.println("\n[Intento crítico]: Asignando materia pesada de 30 horas...");
        asignarYMostrar(docente1, baseDatos);

        System.out.println("\nCarga horaria final del docente " + docente1.getNombre()
                + ": " + docente1.calcularCargaHorariaActual() + " horas.");
    }

    private static void asignarYMostrar(Docente docente, Materia materia) {
        boolean exito = docente.asignarMateria(materia);
        if (exito) {
            System.out.println("✔ Éxito: Se asignó '" + materia.getNombre()
                    + "' (" + materia.getCargaHorariaSemanal() + "hs) al docente.");
        } else {
            System.out.println("Error: No se pudo asignar '" + materia.getNombre()
                    + "'. ¡Supera el límite de 40 horas semanales!");
        }
    }
}


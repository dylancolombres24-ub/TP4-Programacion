package Ejercicio4;

import java.util.ArrayList;

public class SistemaCoworking {
    void main() {
        Mobiliario silla1 = new Mobiliario("S-01", "Silla Ergonomica Pro");
        Mobiliario silla2 = new Mobiliario("S-02", "Silla Ergonomica Pro");
        Mobiliario escritorio1 = new Mobiliario("E-01", "Escritorio Regulable L");

        Edificio edificioYerbaBuena = new Edificio("Hub Yerba Buena", "Tucuman");

        edificioYerbaBuena.agregarOficina("101-A", 4);
        edificioYerbaBuena.agregarOficina("102-B", 2);

        Oficina ofiA = edificioYerbaBuena.getOficina("101-A");
        if (ofiA != null) {
            ofiA.asignarMueble(silla1);
            ofiA.asignarMueble(escritorio1);
        }

        Oficina ofiB = edificioYerbaBuena.getOficina("102-B");
        if (ofiB != null) {
            ofiB.asignarMueble(silla2);
        }

        edificioYerbaBuena.listarOficinasDisponbles();

        ArrayList<Mobiliario> depositoGeneral = ofiA.vaciarMobiliarioPorRemodelacion();

        edificioYerbaBuena.listarOficinasDisponbles();

        IO.println("\n=== ESTADO DEL DEPOSITO CENTRAL ===");
        IO.println("Mobiliario recuperado listo para reutilizar");
        for (Mobiliario m : depositoGeneral) {
            IO.println("-> " + m.getDescripcion());
        }

        edificioYerbaBuena.demolerEdificio();
    }
}

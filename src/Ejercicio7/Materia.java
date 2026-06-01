package Ejercicio7;

class Materia {
    private String codigo;
    private String nombre;
    private int cargaHorariaSemanal;

    public Materia(String codigo, String nombre, int cargaHorariaSemanal) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCargaHorariaSemanal() { return cargaHorariaSemanal; }
}


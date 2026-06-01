package Ejercicio5;

class Jugador {
    private String nickname;
    private String rol;
    private int bajasTotales;

    public Jugador(String nickname, String rol, int bajasTotales) {
        this.nickname = nickname;
        this.rol = rol;
        this.bajasTotales = bajasTotales;
    }

    public String getNickname() {
        return nickname;
    }

    public void mostrarEstadisticas() {
        IO.println("     -> [" + rol + "] " + nickname + " | kills totales: " + bajasTotales);
    }
}

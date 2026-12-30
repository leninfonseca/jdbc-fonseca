package videojuegos;

public record Videojuego(int id, String titulo, String plataforma,
                         int anio, double precio) {
    @Override
    public String toString() {
        return String.format("%2d %-20s %-7s %d %6.2f €",
                id, titulo, plataforma, anio, precio);
    }
}

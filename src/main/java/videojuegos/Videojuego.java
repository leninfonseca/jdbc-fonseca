package videojuegos;

import java.sql.ResultSet;
import java.sql.SQLException;

public record Videojuego(int id, String titulo, String plataforma,
                         int anio, double precio) {
    public static Videojuego desdeFila(ResultSet rs) throws SQLException {
        return new Videojuego(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("plataforma"),
                rs.getInt("anio"),
                rs.getDouble("precio")
        );
    }

    @Override
    public String toString() {
        return String.format("%2d %-20s %-7s %d %6.2f €",
                id, titulo, plataforma, anio, precio);
    }
}

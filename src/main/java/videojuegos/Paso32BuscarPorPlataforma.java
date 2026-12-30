package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Paso32BuscarPorPlataforma {
    static List<Videojuego> buscar(Connection con, String plataforma) throws SQLException {
        String sql = "SELECT id, titulo, plataforma, anio, precio FROM videojuego "
                + "WHERE plataforma = ? ORDER BY titulo";
        List<Videojuego> juegos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, plataforma);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    juegos.add(Videojuego.desdeFila(rs));
                }
            }
        }
        return juegos;
    }

    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            for (String plataforma : List.of("PC", "Switch", "Xbox", "pc")) {
                List<Videojuego> juegos = buscar(con, plataforma);

                if (juegos.isEmpty()) {
                    System.out.println("No hay videojuegos para " + plataforma);
                } else {
                    System.out.println("Videojuegos para " + plataforma + ":");
                    for (Videojuego juego : juegos) {
                        System.out.println(juego);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

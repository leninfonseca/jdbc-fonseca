package videojuegos;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Paso31Listar {
    public static void main(String[] args) {
        String sql = "SELECT id, titulo, plataforma, anio, precio FROM videojuego ORDER BY titulo";
        List<Videojuego> juegos = new ArrayList<>();

        try (Connection con = Conexion.abrir();
             Statement consulta = con.createStatement();
             ResultSet rs = consulta.executeQuery(sql)) {
            while (rs.next()) {
                juegos.add(Videojuego.desdeFila(rs));
            }

            for (Videojuego juego : juegos) {
                System.out.println(juego);
            }
            System.out.println("Total de videojuegos: " + juegos.size());
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

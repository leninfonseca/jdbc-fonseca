package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class Paso52Transaccion {
    static void insertarPack(Connection con, List<Videojuego> pack) throws SQLException {
        String sql = "INSERT INTO videojuego (titulo, plataforma, anio, precio) VALUES (?, ?, ?, ?)";
        con.setAutoCommit(false);

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Videojuego juego : pack) {
                ps.setString(1, juego.titulo());
                ps.setString(2, juego.plataforma());
                ps.setInt(3, juego.anio());
                ps.setDouble(4, juego.precio());
                ps.executeUpdate();
            }
            con.commit();
            System.out.println("Pack guardado: " + pack.size() + " videojuegos.");
        } catch (SQLException e) {
            con.rollback();
            System.out.println("Pack cancelado. SQLState: " + e.getSQLState());
        }
        con.setAutoCommit(true);
    }

    static int contar(Connection con) throws SQLException {
        try (Statement consulta = con.createStatement();
             ResultSet rs = consulta.executeQuery("SELECT COUNT(*) FROM videojuego")) {
            rs.next();
            return rs.getInt(1);
        }
    }

    private static List<Videojuego> crearPack(double precioCuphead) {
        return List.of(
                new Videojuego(0, "Hades", "PC", 2020, 24.99),
                new Videojuego(0, "Dead Cells", "PC", 2018, 24.99),
                new Videojuego(0, "Cuphead", "PC", 2017, precioCuphead)
        );
    }

    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            System.out.println("Juegos antes de insertar: " + contar(con));
            insertarPack(con, crearPack(-19.99));
            System.out.println("Juegos tras el pack incorrecto: " + contar(con));
            insertarPack(con, crearPack(19.99));
            System.out.println("Juegos tras el pack correcto: " + contar(con));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

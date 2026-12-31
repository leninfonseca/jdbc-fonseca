package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Paso43Borrar {
    static int borrar(Connection con, int id) throws SQLException {
        String sql = "DELETE FROM videojuego WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            for (int intento = 1; intento <= 2; intento++) {
                System.out.printf("Intento %d de borrar el id 5: %d fila(s)%n",
                        intento, borrar(con, 5));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

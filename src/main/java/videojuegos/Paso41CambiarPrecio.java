package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Paso41CambiarPrecio {
    static int cambiarPrecio(Connection con, int id, double precio) throws SQLException {
        String sql = "UPDATE videojuego SET precio = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, precio);
            ps.setInt(2, id);
            return ps.executeUpdate();
        }
    }

    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            for (int id : new int[]{3, 99}) {
                int filas = cambiarPrecio(con, id, 9.99);
                if (filas > 0) {
                    System.out.printf("Precio del id %d cambiado a %.2f €%n", id, 9.99);
                } else {
                    System.out.println("No existe ningún videojuego con id " + id);
                }
                System.out.println("Filas modificadas: " + filas);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

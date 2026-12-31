package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Paso51Inyeccion {
    // Consulta insegura utilizada únicamente para demostrar el problema en la base de datos de prácticas.
    static void buscarInseguro(Connection con, String titulo) throws SQLException {
        String sql = "SELECT * FROM videojuego WHERE titulo = '" + titulo + "'";
        System.out.println("SQL inseguro: " + sql);
        try (Statement consulta = con.createStatement();
             ResultSet rs = consulta.executeQuery(sql)) {
            mostrarFilas(rs);
        }
    }

    static void buscarSeguro(Connection con, String titulo) throws SQLException {
        String sql = "SELECT * FROM videojuego WHERE titulo = ?";
        System.out.println("SQL seguro: " + sql);
        System.out.println("Parámetro: " + titulo);
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, titulo);
            try (ResultSet rs = ps.executeQuery()) {
                mostrarFilas(rs);
            }
        }
    }

    private static void mostrarFilas(ResultSet rs) throws SQLException {
        int total = 0;
        while (rs.next()) {
            System.out.println(Videojuego.desdeFila(rs));
            total++;
        }
        System.out.println("Filas encontradas: " + total);
    }

    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            buscarInseguro(con, "Minecraft");
            System.out.println();
            buscarInseguro(con, "' OR '1'='1");
            System.out.println();
            buscarSeguro(con, "' OR '1'='1");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

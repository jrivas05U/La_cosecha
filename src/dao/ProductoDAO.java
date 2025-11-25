package dao;
import database.DatabaseConnection;
import model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAO {
    public List<Producto> obtenerTodosLosProductos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM productos WHERE activo = true ORDER BY tipo, nombre";

        try (Connection conn = DatabaseConnection.getInstancia().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Producto producto = new Producto(
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio_base")
                ) {
                    @Override
                    public String getDescripcion() {
                        return getDescripcionBase();
                    }

                    @Override
                    public double getPrecio() {
                        return getPrecioBase();
                    }
                };
                producto.setId(rs.getInt("id"));
                productos.add(producto);
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo productos: " + e.getMessage());
        }
        return productos;
    }

    public Producto obtenerProductoPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id = ? AND activo = true";

        try (Connection conn = DatabaseConnection.getInstancia().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Producto producto = new Producto(
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getDouble("precio_base")
                    ) {
                        @Override
                        public String getDescripcion() {
                            return getDescripcionBase();
                        }

                        @Override
                        public double getPrecio() {
                            return getPrecioBase();
                        }
                    };
                    producto.setId(rs.getInt("id"));
                    return producto;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error obteniendo producto: " + e.getMessage());
        }
        return null;
    }
}

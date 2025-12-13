package singleton;
import database.DatabaseConnection;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;


public class GestorInventario {
    private static GestorInventario instancia;
    private Map<String, Integer> inventarioCache;

    private GestorInventario() {
        inventarioCache = new HashMap<>();
        cargarInventarioDesdeBD();
    }

    public static synchronized GestorInventario getInstancia() {
        if (instancia == null) {
            instancia = new GestorInventario();
        }
        return instancia;
    }

    private void cargarInventarioDesdeBD() {
        String sql = "SELECT ingrediente, cantidad FROM inventario WHERE activo = 1";

        try (Connection conn = DatabaseConnection.getInstancia().conexionBBDD();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                inventarioCache.put(
                        rs.getString("ingrediente"),
                        rs.getInt("cantidad")
                );
            }
            System.out.println("📦 Inventario cargado desde MySQL: " + inventarioCache.size() + " items");
        } catch (SQLException e) {
            System.err.println("❌ Error cargando inventario: " + e.getMessage());
        }
    }

    // ... (otros métodos se mantienen igual)
    public boolean verificarDisponibilidad(String ingrediente, int cantidad) {
        if (inventarioCache.containsKey(ingrediente)) {
            return inventarioCache.get(ingrediente) >= cantidad;
        }
        return false;
    }

    public synchronized void actualizarInventario(String ingrediente, int cantidad) {
        String sql = "UPDATE inventario SET cantidad = cantidad - ? WHERE ingrediente = ?";

        try (Connection conn = DatabaseConnection.getInstancia().conexionBBDD();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidad);
            pstmt.setString(2, ingrediente);

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                if (inventarioCache.containsKey(ingrediente)) {
                    int nuevaCantidad = inventarioCache.get(ingrediente) - cantidad;
                    inventarioCache.put(ingrediente, nuevaCantidad);
                }
                System.out.println("🔄 Inventario actualizado: " + ingrediente + " -" + cantidad);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error actualizando inventario: " + e.getMessage());
        }
    }

    public void mostrarInventario() {
        System.out.println("=== INVENTARIO ACTUAL ===");
        if (inventarioCache.isEmpty()) {
            System.out.println("No hay items en el inventario");
        } else {
            inventarioCache.forEach((ingrediente, cantidad) ->
                    System.out.println("• " + ingrediente + ": " + cantidad));
        }
    }
}

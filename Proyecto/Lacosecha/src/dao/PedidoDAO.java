package dao;

import database.DatabaseConnection;
import model.Pedido;
import model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {
    public boolean guardarPedido(Pedido pedido) {
        String sql = "INSERT INTO pedidos (codigo_pedido, cliente_nombre, tipo_pedido, estado, " +
                "subtotal, descuento, total, estrategia_precio, mesa, direccion_entrega) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getInstancia().conexionBBDD();
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, pedido.getId());
                pstmt.setString(2, pedido.getCliente());
                pstmt.setString(3, pedido.getClass().getSimpleName().toUpperCase());
                pstmt.setString(4, pedido.getEstado());
                pstmt.setDouble(5, pedido.calcularSubtotal());
                pstmt.setDouble(6, 0); // descuento
                pstmt.setDouble(7, pedido.calcularPrecioFinal());
                pstmt.setString(8, pedido.getEstrategiaPrecio().toString());
                pstmt.setString(9, pedido.getMesa());
                pstmt.setString(10, pedido.getDireccionEntrega());

                int affectedRows = pstmt.executeUpdate();

                if (affectedRows > 0) {
                    try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            int pedidoId = generatedKeys.getInt(1);
                            guardarItemsPedido(conn, pedidoId, pedido);
                        }
                    }
                    conn.commit();
                    return true;
                }
            }
            conn.rollback();
            return false;

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("❌ Error en rollback: " + ex.getMessage());
            }
            System.err.println("❌ Error guardando pedido: " + e.getMessage());
            return false;
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("❌ Error restaurando auto-commit: " + e.getMessage());
            }
        }
    }

    private void guardarItemsPedido(Connection conn, int pedidoId, Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedido_items (pedido_id, producto_nombre, cantidad, " +
                "precio_unitario, descripcion_final) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Producto producto : pedido.getProductos()) {
                pstmt.setInt(1, pedidoId);
                pstmt.setString(2, producto.getNombre());
                pstmt.setInt(3, 1);
                pstmt.setDouble(4, producto.getPrecio());
                pstmt.setString(5, producto.getDescripcion());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }

    public List<Pedido> obtenerPedidosPorEstado(String estado) {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedidos WHERE estado = ? ORDER BY fecha_creacion DESC";

        try (Connection conn = DatabaseConnection.getInstancia().conexionBBDD();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, estado);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String tipoPedido = rs.getString("tipo_pedido");
                    Pedido pedido;

                    if ("PEDIDOLOCAL".equalsIgnoreCase(tipoPedido)) {
                        pedido = new model.PedidoLocal(
                                rs.getString("codigo_pedido"),
                                rs.getString("cliente_nombre"),
                                rs.getString("estado")
                        );
                        pedido.setMesa(rs.getString("mesa"));
                    } else {
                        pedido = new model.PedidoOnline(
                                rs.getString("codigo_pedido"),
                                rs.getString("cliente_nombre"),
                                rs.getString("estado")
                        );
                        pedido.setDireccionEntrega(rs.getString("direccion_entrega"));
                    }

                    pedidos.add(pedido);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo pedidos: " + e.getMessage());
        }
        return pedidos;
    }

    public List<String> obtenerHistorialEstados(String codigoPedido) {
        List<String> historial = new ArrayList<>();
        String sql = "SELECT estado, fecha_cambio FROM historial_estados " +
                "WHERE pedido_codigo = ? ORDER BY fecha_cambio";

        try (Connection conn = DatabaseConnection.getInstancia().conexionBBDD();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, codigoPedido);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    historial.add(rs.getString("estado") + " - " + rs.getTimestamp("fecha_cambio"));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo historial: " + e.getMessage());
        }
        return historial;
    }
}

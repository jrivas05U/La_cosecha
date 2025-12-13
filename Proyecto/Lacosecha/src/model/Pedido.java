package model;

import observer.Sujeto;
import strategy.EstrategiaPrecio;

import java.util.ArrayList;
import java.util.List;

import database.DatabaseConnection;

import java.sql.PreparedStatement;

public abstract class Pedido extends Sujeto {
    protected String id;
    protected String cliente;
    protected String estado;
    protected List<Producto> productos;
    protected EstrategiaPrecio estrategiaPrecio;
    protected String mesa;
    protected String direccionEntrega;

    public Pedido(String id, String cliente, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.estado = estado;
        this.productos = new ArrayList<>();
        this.estrategiaPrecio = new strategy.EstrategiaRegular();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularSubtotal() {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public double calcularPrecioFinal() {
        return estrategiaPrecio.calcularPrecioFinal(this);
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        guardarEstadoEnBD(nuevoEstado);
        notificarObservadores("Pedido " + id + " cambió a estado: " + nuevoEstado);
    }

    private void guardarEstadoEnBD(String estado) {
        String sql = "INSERT INTO historial_estados (pedido_codigo, estado) VALUES (?, ?)";

        try (var conn = DatabaseConnection.getInstancia().conexionBBDD();
             var pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, this.id);
            pstmt.setString(2, estado);
            pstmt.executeUpdate();

        } catch (Exception e) {
            System.err.println("❌ Error guardando estado en BD: " + e.getMessage());
        }
    }

    public void setEstrategiaPrecio(EstrategiaPrecio estrategia) {
        this.estrategiaPrecio = estrategia;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getEstado() {
        return estado;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public EstrategiaPrecio getEstrategiaPrecio() {
        return estrategiaPrecio;
    }

    public String getMesa() {
        return mesa;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    // Setters
    public void setMesa(String mesa) {
        this.mesa = mesa;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    @Override
    public String toString() {
        return "Pedido " + id + " - " + cliente + " - " + estado + " - Total: S/ " + calcularPrecioFinal();
    }
}

package model;

public class PedidoOnline extends Pedido{
    public PedidoOnline(String id, String cliente, String estado) {
        super(id, cliente, estado);
    }

    public PedidoOnline(String id, String cliente, String estado, String direccion) {
        super(id, cliente, estado);
        this.direccionEntrega = direccion;
    }
}

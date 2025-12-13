package model;

public class PedidoLocal extends Pedido{
    public PedidoLocal(String id, String cliente, String estado) {
        super(id, cliente, estado);
    }

    public PedidoLocal(String id, String cliente, String estado, String mesa) {
        super(id, cliente, estado);
        this.mesa = mesa;
    }
}

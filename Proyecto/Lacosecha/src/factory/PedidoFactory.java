package factory;

import model.Pedido;
import model.PedidoLocal;
import model.PedidoOnline;

public class PedidoFactory {
    public static Pedido crearPedido(String tipo, String id, String cliente) {
        switch (tipo.toLowerCase()) {
            case "local":
                return new PedidoLocal(id, cliente, "PENDIENTE");
            case "online":
                return new PedidoOnline(id, cliente, "PENDIENTE");
            default:
                throw new IllegalArgumentException("Tipo de pedido no válido: " + tipo);
        }
    }

    public static Pedido crearPedidoLocal(String id, String cliente, String mesa) {
        return new PedidoLocal(id, cliente, "PENDIENTE", mesa);
    }

    public static Pedido crearPedidoOnline(String id, String cliente, String direccion) {
        return new PedidoOnline(id, cliente, "PENDIENTE", direccion);
    }
}

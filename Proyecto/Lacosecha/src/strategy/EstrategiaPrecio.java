package strategy;
import model.Pedido;
public interface EstrategiaPrecio {
    double calcularPrecioFinal(Pedido pedido);
}

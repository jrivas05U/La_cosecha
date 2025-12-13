package strategy;
import model.Pedido;

public class EstrategiaRegular implements EstrategiaPrecio{
    @Override
    public double calcularPrecioFinal(Pedido pedido) {
        return pedido.calcularSubtotal();
    }

    @Override
    public String toString() {
        return "Estrategia Regular";
    }
}

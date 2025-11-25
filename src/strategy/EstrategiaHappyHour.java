package strategy;
import model.Pedido;
public class EstrategiaHappyHour implements EstrategiaPrecio{
    private static final double DESCUENTO = 0.20; // 20% de descuento

    @Override
    public double calcularPrecioFinal(Pedido pedido) {
        double subtotal = pedido.calcularSubtotal();
        return subtotal * (1 - DESCUENTO);
    }

    @Override
    public String toString() {
        return "Estrategia Happy Hour (20%)";
    }
}

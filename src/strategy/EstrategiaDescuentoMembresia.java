package strategy;
import model.Pedido;
public class EstrategiaDescuentoMembresia implements EstrategiaPrecio{
    private static final double DESCUENTO = 0.15; // 15% de descuento

    @Override
    public double calcularPrecioFinal(Pedido pedido) {
        double subtotal = pedido.calcularSubtotal();
        return subtotal * (1 - DESCUENTO);
    }

    @Override
    public String toString() {
        return "Estrategia Descuento Membresía (15%)";
    }
}

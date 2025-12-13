package strategy;

import model.Pedido;

public class EstrategiaDescuentoVolumen implements EstrategiaPrecio {
    private static final double UMBRAL_DESCUENTO = 50.0; // Umbral para descuento
    private static final double DESCUENTO = 0.10; // 10% de descuento

    @Override
    public double calcularPrecioFinal(Pedido pedido) {
        double subtotal = pedido.calcularSubtotal();
        if (subtotal > UMBRAL_DESCUENTO) {
            return subtotal * (1 - DESCUENTO);
        }
        return subtotal;
    }

    @Override
    public String toString() {
        return "Estrategia Descuento Volumen (10% sobre S/ 50)";
    }
}

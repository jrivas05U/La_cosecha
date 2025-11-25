package decorator;
import model.Producto;

public class ToppingDecorator extends ProductoDecorator{
    private String topping;
    private double precioExtra;

    public ToppingDecorator(Producto producto, String topping, double precioExtra) {
        super(producto);
        this.topping = topping;
        this.precioExtra = precioExtra;
    }

    @Override
    public String getDescripcion() {
        return productoDecorado.getDescripcion() + " + " + topping;
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + precioExtra;
    }
}

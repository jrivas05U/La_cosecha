package decorator;
import model.Producto;
public class ExtraShotDecorator extends ProductoDecorator {
    private double precioExtra;

    public ExtraShotDecorator(Producto producto, double precioExtra) {
        super(producto);
        this.precioExtra = precioExtra;
    }

    @Override
    public String getDescripcion() {
        return productoDecorado.getDescripcion() + " + extra shot";
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + precioExtra;
    }
}

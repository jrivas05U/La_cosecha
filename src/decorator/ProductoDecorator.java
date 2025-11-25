package decorator;
import model.Producto;

public abstract class ProductoDecorator extends Producto{
    protected Producto productoDecorado;

    public ProductoDecorator(Producto producto) {
        super(producto.getNombre(), producto.getDescripcionBase(), producto.getPrecioBase());
        this.productoDecorado = producto;
        this.id = producto.getId();
    }

    @Override
    public abstract String getDescripcion();

    @Override
    public abstract double getPrecio();
}

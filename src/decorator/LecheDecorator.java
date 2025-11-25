package decorator;
import model.Bebida;
import model.Producto;

public class LecheDecorator extends ProductoDecorator {
    private String tipoLeche;
    private double precioExtra;

    public LecheDecorator(Bebida bebida, String tipoLeche, double precioExtra) {
        super(bebida);
        this.tipoLeche = tipoLeche;
        this.precioExtra = precioExtra;
    }

    @Override
    public String getDescripcion() {
        return productoDecorado.getDescripcion() + " con leche " + tipoLeche;
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + precioExtra;
    }
}

package model;

public class Te extends Bebida{
    public Te(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Té " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

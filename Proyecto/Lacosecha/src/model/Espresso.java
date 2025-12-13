package model;

public class Espresso extends Bebida{
    public Espresso(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Espresso " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

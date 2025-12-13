package model;

public class Cappuccino extends Bebida{
    public Cappuccino(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Cappuccino " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

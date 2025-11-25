package model;

public class Sandwich extends Alimento{
    public Sandwich(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Sandwich " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

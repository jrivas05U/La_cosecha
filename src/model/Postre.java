package model;

public class Postre extends Alimento {
    public Postre(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Postre " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

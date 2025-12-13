package model;

public class Ensalada extends Alimento{
    public Ensalada(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public String getDescripcion() {
        return "Ensalada " + nombre;
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }
}

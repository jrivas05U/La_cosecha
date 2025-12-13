package model;

public abstract class Bebida extends Producto{
    public Bebida(String nombre, double precioBase) {
        super(nombre, "Bebida: " + nombre, precioBase);
    }
}

package model;

public abstract class Alimento extends Producto {
    public Alimento(String nombre, double precioBase) {
        super(nombre, "Alimento: " + nombre, precioBase);
    }
}

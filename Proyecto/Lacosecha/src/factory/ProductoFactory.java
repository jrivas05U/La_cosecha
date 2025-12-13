package factory;
import model.*;

public class ProductoFactory {
    public static Bebida crearBebida(String tipo, String nombre, double precioBase) {
        switch (tipo.toLowerCase()) {
            case "espresso":
                return new Espresso(nombre, precioBase);
            case "cappuccino":
                return new Cappuccino(nombre, precioBase);
            case "te":
                return new Te(nombre, precioBase);
            default:
                throw new IllegalArgumentException("Tipo de bebida no válido: " + tipo);
        }
    }

    public static Alimento crearAlimento(String tipo, String nombre, double precioBase) {
        switch (tipo.toLowerCase()) {
            case "sandwich":
                return new Sandwich(nombre, precioBase);
            case "ensalada":
                return new Ensalada(nombre, precioBase);
            case "postre":
                return new Postre(nombre, precioBase);
            default:
                throw new IllegalArgumentException("Tipo de alimento no válido: " + tipo);
        }
    }
}

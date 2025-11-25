package observer;

public class SistemaNotificacion implements Observador{
    private String nombre;

    public SistemaNotificacion(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("[" + nombre + "] Notificación: " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }
}

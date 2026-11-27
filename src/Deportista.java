public abstract class Deportista {
    protected String nombre;

    public Deportista(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public abstract double calcularPuntuacion();

}

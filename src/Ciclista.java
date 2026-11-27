public class Ciclista extends Deportista implements Exportable{
    double kilometros;

    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        this.kilometros = kilometros;
        if (kilometros<0){
            throw new IllegalArgumentException("Los kilometros no pueden ser negativos");
        }
    }

    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        return kilometros/10;
    }

    @Override
    public String exportar() {
        return nombre + ";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return "Ciclista " + nombre + " (" + kilometros
                + " km, puntuación: " + calcularPuntuacion() + ")";
    }
}

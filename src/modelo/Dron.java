package modelo;

public class Dron extends Repartidor {
    public Dron(String codigo, String nombre) {
        super(codigo, nombre);
    }

    @Override
    public double calcularCosto(double km, boolean llueve) {
        double costo = 4000 + (km * 600);
        return aplicarRecargoLluvia(costo, llueve);
    }

    @Override
    public double calcularTiempo(double km) {
        return (km / 50.0) * 60.0;
    }

    @Override
    public boolean puedeLlevar(double km, boolean esGrande, boolean llueve) {
        return !esGrande && !llueve && km <= 8.0;
    }

    @Override
    public String getTipo() {
        return "Dron";
    }
}
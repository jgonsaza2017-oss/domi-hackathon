package modelo;

public class Bici extends Repartidor {
    public Bici(String codigo, String nombre) {
        super(codigo, nombre);
    }

    @Override
    public double calcularCosto(double km, boolean llueve) {
        double costo = 2000 + (km * 800);
        return aplicarRecargoLluvia(costo, llueve);
    }

    @Override
    public double calcularTiempo(double km) {
        return (km / 15.0) * 60.0;
    }

    @Override
    public boolean puedeLlevar(double km, boolean esGrande, boolean llueve) {
        return !esGrande && !llueve && km <= 5.0;
    }

    @Override
    public String getTipo() {
        return "Bici";
    }
}
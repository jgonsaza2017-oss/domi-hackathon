package modelo;

public class Moto extends Repartidor {
    public Moto(String codigo, String nombre) {
        super(codigo, nombre);
    }

    @Override
    public double calcularCosto(double km, boolean llueve) {
        double costo = 3000 + (km * 1000);
        return aplicarRecargoLluvia(costo, llueve);
    }

    @Override
    public double calcularTiempo(double km) {
        return (km / 30.0) * 60.0;
    }

    @Override
    public boolean puedeLlevar(double km, boolean esGrande, boolean llueve) {
        return !esGrande && km <= 15.0;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }
}
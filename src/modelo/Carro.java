package modelo;

public class Carro extends Repartidor {
    public Carro(String codigo, String nombre) {
        super(codigo, nombre);
    }

    @Override
    public double calcularCosto(double km, boolean llueve) {
        double costo = 5000 + (km * 1200);
        return aplicarRecargoLluvia(costo, llueve);
    }

    @Override
    public double calcularTiempo(double km) {
        return (km / 25.0) * 60.0;
    }

    @Override
    public boolean puedeLlevar(double km, boolean esGrande, boolean llueve) {
        return true;
    }

    @Override
    public String getTipo() {
        return "Carro";
    }
}
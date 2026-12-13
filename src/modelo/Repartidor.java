package modelo;

public abstract class Repartidor implements Calificable {
    private String codigo;
    private String nombre;
    private boolean disponible;
    private int sumaCalificaciones;
    private int cantidadCalificaciones;

    public Repartidor(String codigo, String nombre) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del repartidor no puede estar vacío.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del repartidor no puede estar vacío.");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.disponible = true;
        this.sumaCalificaciones = 0;
        this.cantidadCalificaciones = 0;
    }

    public abstract double calcularCosto(double km, boolean llueve);
    public abstract double calcularTiempo(double km);
    public abstract boolean puedeLlevar(double km, boolean esGrande, boolean llueve);
    public abstract String getTipo();

    protected double aplicarRecargoLluvia(double costoBase, boolean llueve) {
        if (llueve) {
            return costoBase * 1.20;
        }
        return costoBase;
    }

    @Override
    public void calificar(int estrellas) {
        if (estrellas < 1 || estrellas > 5) {
            throw new IllegalArgumentException("La calificación debe estar entre 1 y 5.");
        }
        sumaCalificaciones += estrellas;
        cantidadCalificaciones++;
    }

    @Override
    public double getPromedioCalificacion() {
        if (cantidadCalificaciones == 0) {
            return 0.0;
        }
        return (double) sumaCalificaciones / cantidadCalificaciones;
    }

    public int getCantidadCalificaciones() {
        return cantidadCalificaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "No disponible";
        String prom = cantidadCalificaciones == 0 ? "Sin calificar" : String.format("%.1f★", getPromedioCalificacion());
        return codigo + " | " + nombre + " (" + getTipo() + ") | " + estado + " | Promedio: " + prom;
    }
}
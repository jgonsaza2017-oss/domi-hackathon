package modelo;

import java.util.HashSet;

public class Pedido {
    private static int contador = 1;

    private int numero;
    private Cliente cliente;
    private String descripcion;
    private boolean esGrande;
    private double km;
    private Repartidor repartidor;
    private double costo;
    private double tiempo;
    private String estado;
    private HashSet<String> estadosValidos;

    public Pedido(Cliente cliente, String descripcion, boolean esGrande, double km,
                  Repartidor repartidor, double costo, double tiempo) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripcion del pedido no puede estar vacia.");
        }

        this.estadosValidos = new HashSet<>();
        this.estadosValidos.add("EN_CAMINO");
        this.estadosValidos.add("ENTREGADO");
        this.estadosValidos.add("CANCELADO");

        this.numero = contador;
        contador++;
        this.cliente = cliente;
        this.descripcion = descripcion.trim();
        this.esGrande = esGrande;
        this.km = km;
        this.repartidor = repartidor;
        this.costo = costo;
        this.tiempo = tiempo;
        this.estado = "EN_CAMINO";
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isEsGrande() {
        return esGrande;
    }

    public double getKm() {
        return km;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public double getCosto() {
        return costo;
    }

    public double getTiempo() {
        return tiempo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String nuevoEstado) {
        if (nuevoEstado == null || !estadosValidos.contains(nuevoEstado)) {
            throw new IllegalArgumentException("Estado no valido: " + nuevoEstado);
        }
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "#" + numero + " | Cliente: " + cliente.getNombre()
                + " | Repartidor: " + repartidor.getNombre() + " (" + repartidor.getTipo() + ")"
                + " | $" + Math.round(costo) + " | " + Math.round(tiempo * 10.0) / 10.0 + " min | " + estado;
    }
}
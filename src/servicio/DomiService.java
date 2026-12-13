package servicio;

import modelo.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class DomiService {
    private HashMap<String, Cliente> clientes;
    private HashSet<String> barriosCobertura;
    private HashMap<String, Double> distanciasBarrios;
    private ArrayList<Repartidor> repartidores;
    private ArrayList<Pedido> pedidos;
    private boolean modoLluvia;

    public DomiService() {
        clientes = new HashMap<>();
        barriosCobertura = new HashSet<>();
        distanciasBarrios = new HashMap<>();
        repartidores = new ArrayList<>();
        pedidos = new ArrayList<>();
        modoLluvia = false;
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        agregarBarrio("Chapinero", 1.5);
        agregarBarrio("Teusaquillo", 3.0);
        agregarBarrio("La Candelaria", 4.5);
        agregarBarrio("Usaquén", 6.0);
        agregarBarrio("Cedritos", 8.0);
        agregarBarrio("Fontibón", 11.0);
        agregarBarrio("Suba", 12.0);
        agregarBarrio("Kennedy", 14.0);
        agregarBarrio("Bosa", 18.0);

        repartidores.add(new Bici("R-01", "Camila Torres"));
        repartidores.add(new Moto("R-02", "Andrés Mejía"));
        repartidores.add(new Carro("R-03", "Jorge Pardo"));

        registrarCliente("1020304050", "Laura Gómez", "3001234567", "Teusaquillo", "Calle 45 # 15-20");
        registrarCliente("1030405060", "Mateo Rincón", "3109876543", "Usaquén", "Carrera 7 # 116-10");
    }

    private void agregarBarrio(String nombre, double km) {
        barriosCobertura.add(nombre);
        distanciasBarrios.put(nombre, km);
    }

    public boolean isModoLluvia() {
        return modoLluvia;
    }

    public void cambiarModoLluvia() {
        modoLluvia = !modoLluvia;
    }

    public HashSet<String> getBarriosCobertura() {
        return barriosCobertura;
    }

    public void registrarCliente(String cedula, String nombre, String telefono, String barrio, String direccion) {
        if (clientes.containsKey(cedula.trim())) {
            throw new IllegalArgumentException("Ya existe un cliente con esa cedula.");
        }
        if (!barriosCobertura.contains(barrio.trim())) {
            throw new IllegalArgumentException("Sin cobertura en el barrio: " + barrio);
        }
        Cliente nuevo = new Cliente(cedula, nombre, telefono, barrio, direccion);
        clientes.put(nuevo.getCedula(), nuevo);
    }

    public ArrayList<Cliente> listarClientes() {
        return new ArrayList<>(clientes.values());
    }

    public Cliente buscarCliente(String cedula) {
        Cliente c = clientes.get(cedula.trim());
        if (c == null) {
            throw new IllegalArgumentException("No se encontro cliente con cedula: " + cedula);
        }
        return c;
    }

    public void editarCliente(String cedula, String nuevoTelefono, String nuevoBarrio, String nuevaDireccion) {
        Cliente c = buscarCliente(cedula);
        if (!barriosCobertura.contains(nuevoBarrio.trim())) {
            throw new IllegalArgumentException("Sin cobertura en el barrio: " + nuevoBarrio);
        }
        c.setTelefono(nuevoTelefono);
        c.setBarrio(nuevoBarrio);
        c.setDireccion(nuevaDireccion);
    }

    public void eliminarCliente(String cedula) {
        Cliente c = buscarCliente(cedula);
        for (Pedido p : pedidos) {
            if (p.getCliente().getCedula().equals(c.getCedula()) && p.getEstado().equals("EN_CAMINO")) {
                throw new IllegalArgumentException("No se puede eliminar: el cliente tiene un pedido EN_CAMINO.");
            }
        }
        clientes.remove(c.getCedula());
    }

    public void registrarRepartidor(Repartidor nuevo) {
        for (Repartidor r : repartidores) {
            if (r.getCodigo().equalsIgnoreCase(nuevo.getCodigo())) {
                throw new IllegalArgumentException("Ya existe un repartidor con el codigo: " + nuevo.getCodigo());
            }
        }
        repartidores.add(nuevo);
    }

    public ArrayList<Repartidor> listarRepartidores() {
        return repartidores;
    }

    public Repartidor buscarRepartidor(String codigo) {
        for (Repartidor r : repartidores) {
            if (r.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return r;
            }
        }
        throw new IllegalArgumentException("No se encontro repartidor con codigo: " + codigo);
    }

    public boolean cambiarDisponibilidad(String codigo) {
        Repartidor r = buscarRepartidor(codigo);
        r.setDisponible(!r.isDisponible());
        return r.isDisponible();
    }

    public ArrayList<String> obtenerCotizaciones(String cedulaCliente, boolean esGrande) {
        Cliente c = buscarCliente(cedulaCliente);
        double km = distanciasBarrios.get(c.getBarrio());
        ArrayList<String> lista = new ArrayList<>();

        for (Repartidor r : repartidores) {
            if (r.isDisponible() && r.puedeLlevar(km, esGrande, modoLluvia)) {
                double costo = r.calcularCosto(km, modoLluvia);
                double tiempo = r.calcularTiempo(km);
                String texto = r.getCodigo() + " | " + r.getNombre() + " (" + r.getTipo() + ") | $"
                        + Math.round(costo) + " | " + Math.round(tiempo * 10.0) / 10.0 + " min";
                lista.add(texto);
            }
        }
        return lista;
    }

    public Pedido crearPedido(String cedulaCliente, String descripcion, boolean esGrande) {
        Cliente c = buscarCliente(cedulaCliente);
        double km = distanciasBarrios.get(c.getBarrio());

        Repartidor mejor = null;
        double mejorCosto = 0;
        double mejorTiempo = 0;

        for (Repartidor r : repartidores) {
            if (r.isDisponible() && r.puedeLlevar(km, esGrande, modoLluvia)) {
                double costo = r.calcularCosto(km, modoLluvia);
                double tiempo = r.calcularTiempo(km);

                if (mejor == null || costo < mejorCosto || (costo == mejorCosto && tiempo < mejorTiempo)) {
                    mejor = r;
                    mejorCosto = costo;
                    mejorTiempo = tiempo;
                }
            }
        }

        if (mejor == null) {
            throw new IllegalArgumentException("No hay repartidores disponibles que puedan llevar este pedido.");
        }

        Pedido pedido = new Pedido(c, descripcion, esGrande, km, mejor, mejorCosto, mejorTiempo);
        mejor.setDisponible(false);
        pedidos.add(pedido);
        return pedido;
    }

    public Pedido buscarPedido(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        throw new IllegalArgumentException("No existe el pedido #" + numero);
    }

    public void entregarPedido(int numero, int calificacion) {
        Pedido p = buscarPedido(numero);
        if (!p.getEstado().equals("EN_CAMINO")) {
            throw new IllegalArgumentException("Solo se pueden entregar pedidos EN_CAMINO.");
        }
        p.getRepartidor().calificar(calificacion);
        p.setEstado("ENTREGADO");
        p.getRepartidor().setDisponible(true);
    }

    public void cancelarPedido(int numero) {
        Pedido p = buscarPedido(numero);
        if (!p.getEstado().equals("EN_CAMINO")) {
            throw new IllegalArgumentException("Solo se pueden cancelar pedidos EN_CAMINO.");
        }
        p.setEstado("CANCELADO");
        p.getRepartidor().setDisponible(true);
    }

    public ArrayList<Pedido> listarPedidos() {
        return pedidos;
    }

    public String generarCierreDelDia() {
        HashMap<String, Integer> conteoEstados = new HashMap<>();
        conteoEstados.put("EN_CAMINO", 0);
        conteoEstados.put("ENTREGADO", 0);
        conteoEstados.put("CANCELADO", 0);

        HashMap<String, Double> ingresosPorTipo = new HashMap<>();
        double ingresosTotales = 0;

        for (Pedido p : pedidos) {
            String estado = p.getEstado();
            conteoEstados.put(estado, conteoEstados.get(estado) + 1);

            if (estado.equals("ENTREGADO")) {
                ingresosTotales += p.getCosto();
                String tipo = p.getRepartidor().getTipo();

                if (ingresosPorTipo.containsKey(tipo)) {
                    ingresosPorTipo.put(tipo, ingresosPorTipo.get(tipo) + p.getCosto());
                } else {
                    ingresosPorTipo.put(tipo, p.getCosto());
                }
            }
        }

        Repartidor estrella = null;
        for (Repartidor r : repartidores) {
            if (r.getCantidadCalificaciones() > 0) {
                if (estrella == null || r.getPromedioCalificacion() > estrella.getPromedioCalificacion()) {
                    estrella = r;
                }
            }
        }

        String reporte = "\n=== CIERRE DEL DIA ===\n";
        reporte += "Total de pedidos: " + pedidos.size() + "\n";
        reporte += "EN_CAMINO: " + conteoEstados.get("EN_CAMINO") + "\n";
        reporte += "ENTREGADO: " + conteoEstados.get("ENTREGADO") + "\n";
        reporte += "CANCELADO: " + conteoEstados.get("CANCELADO") + "\n";
        reporte += "Ingresos totales (entregados): $" + Math.round(ingresosTotales) + "\n";
        reporte += "Ingresos por tipo de repartidor:\n";

        if (ingresosPorTipo.isEmpty()) {
            reporte += " - Sin ingresos registrados.\n";
        } else {
            for (String tipo : ingresosPorTipo.keySet()) {
                reporte += " - " + tipo + ": $" + Math.round(ingresosPorTipo.get(tipo)) + "\n";
            }
        }

        if (estrella != null) {
            double prom = Math.round(estrella.getPromedioCalificacion() * 10.0) / 10.0;
            reporte += "Repartidor estrella: " + estrella.getNombre() + " (" + estrella.getTipo() + ") - " + prom + "\n";
        } else {
            reporte += "Repartidor estrella: Ninguno tiene calificaciones todavia.\n";
        }

        reporte += "======================\n";
        return reporte;
    }
}
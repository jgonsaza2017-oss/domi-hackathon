package app;

import modelo.*;
import servicio.DomiService;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DomiService service = new DomiService();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n============== DOMI - OPERADOR ==============");
            if (service.isModoLluvia()) {
                System.out.println("MODO LLUVIA ACTIVO (+20% costo, sin bici ni dron)");
            }
            System.out.println("CLIENTES:     1. Registrar  2. Listar  3. Editar  4. Eliminar");
            System.out.println("REPARTIDORES: 5. Registrar  6. Listar  7. Cambiar disponibilidad");
            System.out.println("PEDIDOS:      8. Crear      9. Entregar  10. Cancelar  11. Listar");
            System.out.println("OPERACION:    12. Activar/desactivar lluvia  13. Cierre del dia");
            System.out.println("0. Salir");
            System.out.println("=============================================");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                switch (opcion) {
                    case 1:
                        System.out.println("Barrios disponibles: " + service.getBarriosCobertura());
                        System.out.print("Cedula: ");
                        String ced = sc.nextLine();
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("Telefono: ");
                        String tel = sc.nextLine();
                        System.out.print("Barrio: ");
                        String bar = sc.nextLine();
                        System.out.print("Direccion: ");
                        String dir = sc.nextLine();
                        service.registrarCliente(ced, nom, tel, bar, dir);
                        System.out.println("Cliente registrado correctamente.");
                        break;

                    case 2:
                        ArrayList<Cliente> clientes = service.listarClientes();
                        if (clientes.isEmpty()) {
                            System.out.println("No hay clientes registrados.");
                        } else {
                            for (Cliente c : clientes) {
                                System.out.println(c);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Cedula del cliente a editar: ");
                        String cedEditar = sc.nextLine();
                        System.out.print("Nuevo telefono: ");
                        String nuevoTel = sc.nextLine();
                        System.out.print("Nuevo barrio: ");
                        String nuevoBar = sc.nextLine();
                        System.out.print("Nueva direccion: ");
                        String nuevaDir = sc.nextLine();
                        service.editarCliente(cedEditar, nuevoTel, nuevoBar, nuevaDir);
                        System.out.println("Cliente actualizado.");
                        break;

                    case 4:
                        System.out.print("Cedula del cliente a eliminar: ");
                        String cedElim = sc.nextLine();
                        service.eliminarCliente(cedElim);
                        System.out.println("Cliente eliminado.");
                        break;

                    case 5:
                        System.out.print("Codigo (ej. R-04): ");
                        String cod = sc.nextLine();
                        System.out.print("Nombre: ");
                        String nomRep = sc.nextLine();
                        System.out.print("Tipo (1. Bici, 2. Moto, 3. Carro, 4. Dron): ");
                        int tipo = Integer.parseInt(sc.nextLine().trim());
                        Repartidor nuevoRep;
                        if (tipo == 1) {
                            nuevoRep = new Bici(cod, nomRep);
                        } else if (tipo == 2) {
                            nuevoRep = new Moto(cod, nomRep);
                        } else if (tipo == 3) {
                            nuevoRep = new Carro(cod, nomRep);
                        } else if (tipo == 4) {
                            nuevoRep = new Dron(cod, nomRep);
                        } else {
                            throw new IllegalArgumentException("Tipo de repartidor no valido.");
                        }
                        service.registrarRepartidor(nuevoRep);
                        System.out.println("Repartidor registrado.");
                        break;

                    case 6:
                        for (Repartidor r : service.listarRepartidores()) {
                            System.out.println(r);
                        }
                        break;

                    case 7:
                        System.out.print("Codigo del repartidor: ");
                        String codDisp = sc.nextLine();
                        boolean estadoNuevo = service.cambiarDisponibilidad(codDisp);
                        if (estadoNuevo) {
                            System.out.println("Ahora esta disponible.");
                        } else {
                            System.out.println("Ahora esta no disponible.");
                        }
                        break;

                    case 8:
                        System.out.print("Cedula del cliente: ");
                        String cedPed = sc.nextLine();
                        System.out.print("Descripcion del pedido: ");
                        String desc = sc.nextLine();
                        System.out.print("Es pedido grande? (s/n): ");
                        boolean grande = sc.nextLine().trim().equalsIgnoreCase("s");

                        ArrayList<String> cotizaciones = service.obtenerCotizaciones(cedPed, grande);
                        if (!cotizaciones.isEmpty()) {
                            System.out.println("\nCotizaciones:");
                            for (String linea : cotizaciones) {
                                System.out.println(" - " + linea);
                            }
                        }

                        Pedido creado = service.crearPedido(cedPed, desc, grande);
                        System.out.println("Pedido #" + creado.getNumero() + " asignado a "
                                + creado.getRepartidor().getNombre() + " (" + creado.getRepartidor().getTipo()
                                + ") | $" + Math.round(creado.getCosto())
                                + " | " + Math.round(creado.getTiempo() * 10.0) / 10.0 + " min | " + creado.getEstado());
                        break;

                    case 9:
                        System.out.print("Numero de pedido a entregar: ");
                        int numEnt = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Calificacion (1 a 5): ");
                        int cal = Integer.parseInt(sc.nextLine().trim());
                        service.entregarPedido(numEnt, cal);
                        System.out.println("Pedido entregado y repartidor calificado.");
                        break;

                    case 10:
                        System.out.print("Numero de pedido a cancelar: ");
                        int numCanc = Integer.parseInt(sc.nextLine().trim());
                        service.cancelarPedido(numCanc);
                        System.out.println("Pedido cancelado.");
                        break;

                    case 11:
                        ArrayList<Pedido> listaPed = service.listarPedidos();
                        if (listaPed.isEmpty()) {
                            System.out.println("No hay pedidos registrados.");
                        } else {
                            for (Pedido p : listaPed) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 12:
                        service.cambiarModoLluvia();
                        if (service.isModoLluvia()) {
                            System.out.println("Modo lluvia ACTIVADO.");
                        } else {
                            System.out.println("Modo lluvia DESACTIVADO.");
                        }
                        break;

                    case 13:
                        System.out.println(service.generarCierreDelDia());
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debes ingresar un numero valido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
        sc.close();
    }
}
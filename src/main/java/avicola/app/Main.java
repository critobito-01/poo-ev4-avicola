package avicola.app;

import avicola.excepciones.*;
import avicola.modelo.*;
import avicola.persistencia.CargadorCsv;
import java.io.IOException;
import java.util.List;

/**
 * Punto de entrada que describe el flujo de uso del sistema.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Pruebas del Backend Implementado (Clase 2) ===");

        Inventario inventario = new Inventario();
        inventario.establecerStock(Calibre.PRIMERA, 120);
        inventario.establecerStock(Calibre.EXTRA, 80);
        inventario.establecerStock(Calibre.SUPER, 40);

        Cliente cliente1 = new Cliente("1", "Distribuidora Norte", 5000000, 1000000, 10, 40);
        Cliente cliente2 = new Cliente("2", "Comercial Sur", 2000000, 1900000, 5, 20);

        GestorDespacho gestor = new GestorDespacho(inventario);

        // CA-01: Venta detalle
        try {
            Venta v1 = new VentaDetalle(Calibre.PRIMERA, 3);
            gestor.procesarVenta(v1);
            System.out.println("CA-01 Exitoso | Total: $" + v1.calcularTotal() + " | Stock Primera: " + inventario.getStock(Calibre.PRIMERA));
        } catch (Exception e) {
            System.err.println("CA-01 Fallo: " + e.getMessage());
        }

        // CA-02: Venta mayorista con descuento
        try {
            Venta v2 = new VentaMayorista(cliente1, Calibre.EXTRA, 30);
            gestor.procesarVenta(v2);
            System.out.println("CA-02 Exitoso | Total: $" + v2.calcularTotal() + " | Saldo Cliente: $" + cliente1.getSaldoPendiente() + " | Cajas: " + cliente1.getCajasPrestadas());
        } catch (Exception e) {
            System.err.println("CA-02 Fallo: " + e.getMessage());
        }

        // CA-03: Rechazo por credito excedido
        try {
            Venta v3 = new VentaMayorista(cliente2, Calibre.SUPER, 10);
            gestor.procesarVenta(v3);
        } catch (CreditoExcedidoException e) {
            System.out.println("CA-03 Rechazo correcto: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("CA-03 Fallo inesperado: " + e.getMessage());
        }

        // Probar Carga de CSV y validacion de errores
        try {
            List<Cliente> clientes = CargadorCsv.cargarClientes("datos/clientes_mayoristas.csv");
        } catch (DatosInvalidosException e) {
            System.out.println("\nValidacion CSV exitosa:\n" + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de lectura E/S: " + e.getMessage());
        }
    }
}
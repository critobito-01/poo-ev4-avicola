package avicola.app;

import avicola.excepciones.*;
import avicola.modelo.*;
import avicola.persistencia.CargadorCsv;

/**
 * Punto de entrada que describe el flujo de uso del sistema.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Esqueleto del Sistema de Despacho de Huevos y Envases ===");

        // TODO: Cargar inventario y clientes desde persistencia CSV usando CargadorCsv
        
        // TODO: Inicializar GestorDespacho

        // TODO: Ejecutar flujo de venta al detalle y procesar exceptions

        // TODO: Ejecutar flujo de venta mayorista evaluando crédito y cuota de cajas

        // TODO: Registrar devoluciones de cajas vacías
    }
}

package avicola.modelo;

import avicola.excepciones.CreditoExcedidoException;
import avicola.excepciones.StockCalibreInsuficienteException;

/**
 * Fachada o controlador principal que coordina los despachos y devoluciones de bodega.
 */
public class GestorDespacho {
    private final Inventario inventario;

    public GestorDespacho(Inventario inventario) {
        this.inventario = inventario;
    }

    public Inventario getInventario() { return inventario; }

    /**
     * Ejecuta el flujo completo de venta: valida primero en su totalidad y luego confirma de forma atómica.
     * @param venta transacción polimórfica (VentaDetalle o VentaMayorista)
     * @throws StockCalibreInsuficienteException si no hay stock
     * @throws CreditoExcedidoException si se supera crédito o cuota de cajas
     */
    public void procesarVenta(Venta venta) throws StockCalibreInsuficienteException, CreditoExcedidoException {
        venta.validar(inventario);
        venta.confirmar(inventario);
    }

    /**
     * Recibe y procesa el retorno de cajas devueltas por un cliente.
     * @param cliente cliente que realiza la entrega de envases
     * @param cantidadCajas total de unidades devueltas
     */
    public void registrarDevolucion(Cliente cliente, int cantidadCajas) {
        cliente.devolverCajas(cantidadCajas);
    }
}

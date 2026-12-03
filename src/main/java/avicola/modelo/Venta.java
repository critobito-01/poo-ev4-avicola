package avicola.modelo;

import avicola.excepciones.CreditoExcedidoException;
import avicola.excepciones.StockCalibreInsuficienteException;

/**
 * Clase abstracta que define el contrato común para todas las transacciones de venta.
 */
public abstract class Venta {
    protected final Calibre calibre;
    protected final int cantidadCajas;

    /**
     * Constructor base de la venta.
     * @param calibre categoría de huevo de la transacción
     * @param cantidadCajas número de cajas involucradas
     */
    public Venta(Calibre calibre, int cantidadCajas) {
        this.calibre = calibre;
        this.cantidadCajas = cantidadCajas;
    }

    public Calibre getCalibre() { return calibre; }
    public int getCantidadCajas() { return cantidadCajas; }

    /**
     * Calcula el monto total a pagar por la venta.
     * @return valor en CLP de la transacción
     */
    public abstract double calcularTotal();

    /**
     * Valida que la orden sea factible (stock, créditos, límites) antes de alterar el sistema.
     * @param inventario estado actual del inventario en bodega
     * @throws StockCalibreInsuficienteException si el stock es escaso
     * @throws CreditoExcedidoException si se violan reglas de crédito o cuota de cajas
     */
    public void validar(Inventario inventario) throws StockCalibreInsuficienteException, CreditoExcedidoException {
        inventario.validarStock(calibre, cantidadCajas);
    }

    /**
     * Descuenta el stock y aplica deudas o envases entregados tras pasar la validación.
     * @param inventario estado del inventario a modificar
     */
    public void confirmar(Inventario inventario) {
        inventario.descontarStock(calibre, cantidadCajas);
    }
}

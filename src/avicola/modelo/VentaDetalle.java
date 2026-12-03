package avicola.modelo;

/**
 * Transacción directa al detalle (pago al contado, sin descuento ni control de envases).
 */
public class VentaDetalle extends Venta {

    public VentaDetalle(Calibre calibre, int cantidadCajas) {
        super(calibre, cantidadCajas);
    }

    @Override
    public double calcularTotal() {
        // TODO: Implementar en Clase 2
        return 0.0;
    }
}

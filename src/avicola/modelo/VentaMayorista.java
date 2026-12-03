package avicola.modelo;

import avicola.excepciones.CreditoExcedidoException;
import avicola.excepciones.StockCalibreInsuficienteException;

/**
 * Transacción a cliente mayorista: aplica descuentos por volumen y controla crédito y envases retornables.
 */
public class VentaMayorista extends Venta {
    private final Cliente cliente;

    public VentaMayorista(Cliente cliente, Calibre calibre, int cantidadCajas) {
        super(calibre, cantidadCajas);
        this.cliente = cliente;
    }

    public Cliente getCliente() { return cliente; }

    /**
     * Retorna la tasa de descuento aplicable según el rango de volumen de la compra.
     * @return porcentaje de descuento en formato decimal (ej: 0.05)
     */
    public double obtenerPorcentajeDescuento() {
        // TODO: Implementar en Clase 2
        return 0.0;
    }

    @Override
    public double calcularTotal() {
        // TODO: Implementar en Clase 2
        return 0.0;
    }

    @Override
    public void validar(Inventario inventario) throws StockCalibreInsuficienteException, CreditoExcedidoException {
        // TODO: Implementar en Clase 2
    }

    @Override
    public void confirmar(Inventario inventario) {
        // TODO: Implementar en Clase 2
    }
}

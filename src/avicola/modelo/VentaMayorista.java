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
        if (cantidadCajas >= 50) return 0.10;
        if (cantidadCajas >= 20) return 0.05;
        return 0.0;
    }

    @Override
    public double calcularTotal() {
        double subtotal = cantidadCajas * calibre.getPrecioPorCaja();
        return subtotal * (1.0 - obtenerPorcentajeDescuento());
    }

    @Override
    public void validar(Inventario inventario) throws StockCalibreInsuficienteException, CreditoExcedidoException {
        super.validar(inventario);

        double total = calcularTotal();
        if (cliente.getSaldoPendiente() + total > cliente.getLimiteCredito()) {
            throw new CreditoExcedidoException("Credito excedido para el cliente: " + cliente.getNombre());
        }

        if (cliente.getCajasPrestadas() + cantidadCajas > cliente.getCuotaMaxCajas()) {
            throw new CreditoExcedidoException("Cuota maxima de cajas prestadas superada para el cliente: " + cliente.getNombre());
        }
    }

    @Override
    public void confirmar(Inventario inventario) {
        super.confirmar(inventario);
        cliente.agregarDeuda(calcularTotal());
        cliente.agregarCajas(cantidadCajas);
    }
}

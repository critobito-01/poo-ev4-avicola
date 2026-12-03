package avicola.excepciones;

/**
 * Excepción lanzada cuando una venta mayorista excede el límite de crédito del cliente
 * o supera su cuota máxima de cajas prestadas sin devolver.
 */
public class CreditoExcedidoException extends Exception {
    
    /**
     * Construye la excepción con el detalle de la regla de crédito/cajas infringida.
     * @param mensaje explicación del límite sobrepasado
     */
    public CreditoExcedidoException(String mensaje) {
        super(mensaje);
    }
}

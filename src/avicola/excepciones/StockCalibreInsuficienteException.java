package avicola.excepciones;

/**
 * Excepción lanzada cuando la cantidad solicitada de un calibre supera el stock disponible en bodega.
 */
public class StockCalibreInsuficienteException extends Exception {
    
    /**
     * Construye la excepción con un mensaje descriptivo del fallo.
     * @param mensaje detalle del calibre y cantidades involucradas
     */
    public StockCalibreInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

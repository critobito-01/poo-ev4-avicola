package avicola.modelo;

import avicola.excepciones.StockCalibreInsuficienteException;

/**
 * Administra el stock físico de cajas de huevos clasificadas por calibre.
 */
public class Inventario {

    /**
     * Asigna o actualiza la cantidad de stock para un calibre.
     * @param calibre categoría del producto
     * @param cantidad número de cajas a registrar
     */
    public void establecerStock(Calibre calibre, int cantidad) {
        // TODO: Implementar en Clase 2
    }

    /**
     * Consulta el número de cajas disponibles para un calibre determinado.
     * @param calibre categoría a consultar
     * @return cajas disponibles en stock
     */
    public int getStock(Calibre calibre) {
        // TODO: Implementar en Clase 2
        return 0;
    }

    /**
     * Verifica que exista stock suficiente para cubrir un pedido sin modificar los datos.
     * @param calibre categoría solicitada
     * @param cantidadSolicitada volumen pedido
     * @throws StockCalibreInsuficienteException si la cantidad pedida supera la disponible
     */
    public void validarStock(Calibre calibre, int cantidadSolicitada) throws StockCalibreInsuficienteException {
        // TODO: Implementar en Clase 2
    }

    /**
     * Reduce el stock físico tras la salida confirmada de un despacho.
     * @param calibre categoría a descontar
     * @param cantidad número de cajas a substraer
     */
    public void descontarStock(Calibre calibre, int cantidad) {
        // TODO: Implementar en Clase 2
    }
}

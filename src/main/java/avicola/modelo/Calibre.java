package avicola.modelo;

/**
 * Enum que define las categorías de huevos disponibles y su precio base por caja.
 */
public enum Calibre {
    PRIMERA(50000.0),
    EXTRA(55000.0),
    SUPER(60000.0);

    private final double precioPorCaja;

    Calibre(double precioPorCaja) {
        this.precioPorCaja = precioPorCaja;
    }

    /**
     * Obtiene el precio base unitario por caja según el calibre.
     * @return precio en CLP
     */
    public double getPrecioPorCaja() {
        return precioPorCaja;
    }
}

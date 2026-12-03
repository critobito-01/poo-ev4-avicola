package avicola.modelo;

/**
 * Enum que define las categorías de huevos disponibles y su precio base por caja.
 */
public enum Calibre {
    PRIMERA(35000.0),
    EXTRA(40000.0),
    SUPER(45000.0);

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

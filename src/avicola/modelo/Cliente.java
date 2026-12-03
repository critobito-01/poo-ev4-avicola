package avicola.modelo;

/**
 * Representa a un cliente mayorista, su estado financiero y saldo de envases retornables.
 */
public class Cliente {
    private final String id;
    private final String nombre;
    private final double limiteCredito;
    private double saldoPendiente;
    private int cajasPrestadas;
    private final int cuotaMaxCajas;

    /**
     * Inicializa un cliente mayorista.
     * @param id identificador único
     * @param nombre razón social
     * @param limiteCredito monto máximo de crédito otorgado
     * @param saldoPendiente deuda actual acumulada
     * @param cajasPrestadas número de envases en su poder
     * @param cuotaMaxCajas límite de cajas prestadas permitidas
     */
    public Cliente(String id, String nombre, double limiteCredito, double saldoPendiente, int cajasPrestadas, int cuotaMaxCajas) {
        this.id = id;
        this.nombre = nombre;
        this.limiteCredito = limiteCredito;
        this.saldoPendiente = saldoPendiente;
        this.cajasPrestadas = cajasPrestadas;
        this.cuotaMaxCajas = cuotaMaxCajas;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getLimiteCredito() { return limiteCredito; }
    public double getSaldoPendiente() { return saldoPendiente; }
    public int getCajasPrestadas() { return cajasPrestadas; }
    public int getCuotaMaxCajas() { return cuotaMaxCajas; }

    /**
     * Incrementa el saldo deudor del cliente tras una venta aprobada.
     * @param monto valor total de la venta a incorporar a la deuda
     */
    public void agregarDeuda(double monto) {
        this.saldoPendiente += monto;
    }

    /**
     * Incrementa la cuenta de cajas plásticas entregadas al cliente.
     * @param cantidad número de envases despachados
     */
    public void agregarCajas(int cantidad) {
        this.cajasPrestadas += cantidad;
    }

    /**
     * Registra el retorno de cajas plásticas devueltas por el cliente.
     * @param cantidad número de envases ingresados a bodega
     * @throws IllegalArgumentException si la cantidad es menor o igual a 0 o excede las prestadas
     */
    public void devolverCajas(int cantidad) {
        if (cantidad <= 0 || cantidad > this.cajasPrestadas) {
            throw new IllegalArgumentException("Cantidad invalida de cajas a devolver: " + cantidad);
        }
        this.cajasPrestadas -= cantidad;
    }
}

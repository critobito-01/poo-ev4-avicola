package avicola.excepciones;

/**
 * Excepción lanzada al detectar errores de formato, columnas faltantes o valores negativos
 * durante la lectura de archivos CSV.
 */
public class DatosInvalidosException extends Exception {
    
    /**
     * Construye la excepción acumulando las inconsistencias encontradas.
     * @param mensaje reporte detallado de las líneas con errores
     */
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}

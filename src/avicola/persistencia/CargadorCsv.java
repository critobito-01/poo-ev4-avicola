package avicola.persistencia;

import avicola.excepciones.DatosInvalidosException;
import avicola.modelo.Cliente;
import avicola.modelo.Inventario;

import java.io.IOException;
import java.util.List;

/**
 * Componente encargo de leer, parsear y validar la integridad de los datos provistos en archivos CSV.
 */
public class CargadorCsv {

    /**
     * Lee y puebla el stock inicial desde un archivo CSV.
     * @param rutaArchivo camino relativo del CSV de stock
     * @return instancia de Inventario inicializada
     * @throws IOException ante problemas de entrada/salida
     * @throws DatosInvalidosException si el archivo contiene registros mal formateados o inconsistentes
     */
    public static Inventario cargarInventario(String rutaArchivo) throws IOException, DatosInvalidosException {
        // TODO: Implementar en Clase 2
        return null;
    }

    /**
     * Lee y valida la nómina de clientes mayoristas desde un archivo CSV.
     * @param rutaArchivo camino relativo del CSV de clientes
     * @return lista de clientes parseados
     * @throws IOException ante problemas de entrada/salida
     * @throws DatosInvalidosException si el archivo contiene datos no numéricos o valores bajo cero
     */
    public static List<Cliente> cargarClientes(String rutaArchivo) throws IOException, DatosInvalidosException {
        // TODO: Implementar en Clase 2
        return null;
    }
}

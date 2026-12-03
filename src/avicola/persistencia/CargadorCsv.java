package avicola.persistencia;

import avicola.excepciones.DatosInvalidosException;
import avicola.modelo.Calibre;
import avicola.modelo.Cliente;
import avicola.modelo.Inventario;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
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
        Inventario inventario = new Inventario();
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (numLinea == 1 && linea.toLowerCase().contains("calibre")) continue;
                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(",");
                if (partes.length < 2) {
                    errores.add("linea " + numLinea + ": formato incompleto");
                    continue;
                }

                try {
                    Calibre calibre = Calibre.valueOf(partes[0].trim().toUpperCase());
                    int cajas = Integer.parseInt(partes[1].trim());
                    if (cajas < 0) {
                        errores.add("linea " + numLinea + ": stock negativo");
                    } else {
                        inventario.establecerStock(calibre, cajas);
                    }
                } catch (IllegalArgumentException e) {
                    errores.add("linea " + numLinea + ": calibre o número invalido");
                }
            }
        }

        if (!errores.isEmpty()) {
            throw new DatosInvalidosException(String.join("; ", errores));
        }

        return inventario;
    }

    /**
     * Lee y valida la nómina de clientes mayoristas desde un archivo CSV.
     * @param rutaArchivo camino relativo del CSV de clientes
     * @return lista de clientes parseados
     * @throws IOException ante problemas de entrada/salida
     * @throws DatosInvalidosException si el archivo contiene datos no numéricos o valores bajo cero
     */
    public static List<Cliente> cargarClientes(String rutaArchivo) throws IOException, DatosInvalidosException {
        List<Cliente> clientes = new ArrayList<>();
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (numLinea == 1 && linea.toLowerCase().contains("limite_credito")) continue;
                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(",");
                if (partes.length < 6) {
                    errores.add("linea " + numLinea + ": columnas insuficientes");
                    continue;
                }

                String id = partes[0].trim();
                String nombre = partes[1].trim();

                try {
                    double limiteCredito = Double.parseDouble(partes[2].trim());
                    double saldoPendiente = Double.parseDouble(partes[3].trim());
                    int cajasPrestadas = Integer.parseInt(partes[4].trim());
                    int cuotaMaxCajas = Integer.parseInt(partes[5].trim());

                    if (limiteCredito < 0 || saldoPendiente < 0 || cajasPrestadas < 0 || cuotaMaxCajas < 0) {
                        errores.add("linea " + numLinea + ": cuota_max_cajas o valores negativos");
                    } else {
                        clientes.add(new Cliente(id, nombre, limiteCredito, saldoPendiente, cajasPrestadas, cuotaMaxCajas));
                    }
                } catch (NumberFormatException e) {
                    errores.add("linea " + numLinea + ": limite_credito no es numérico");
                }
            }
        }

        if (!errores.isEmpty()) {
            throw new DatosInvalidosException(String.join("\n", errores));
        }

        return clientes;
    }
}

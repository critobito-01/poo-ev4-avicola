# ACEPTACION.md — Casos de prueba

**Estado inicial (con `datos/stock_calibres.csv` y las filas válidas de `datos/clientes_mayoristas.csv`):**
stock Primera=120, Extra=80, Súper=40.
Clientes: #1 (límite $5.000.000, saldo $1.000.000, cajas 10/40), #2 (límite $2.000.000, saldo $1.900.000, cajas 5/20), #6 (límite $10.000.000, saldo $0, cajas 0/100).
Precios por caja: Primera $50.000, Extra $55.000, Súper $60.000.
Cada caso parte del estado inicial.

| # | Caso | Entrada | Resultado esperado |
|---|---|---|---|
| CA-01 | Venta al detalle válida | `VentaDetalle(PRIMERA, 3)` | Total = **$150.000**. Stock Primera = **117**. Sin deuda ni cajas prestadas. |
| CA-02 | Venta mayorista válida con descuento | `VentaMayorista(cliente #1, EXTRA, 30)` | Bruto $1.650.000, descuento 5% → total = **$1.567.500**. Stock Extra = **50**. Saldo cliente #1 = **$2.567.500**. Cajas prestadas = **40** (justo en la cuota, es válido). |
| CA-03 | Crédito excedido | `VentaMayorista(cliente #2, SUPER, 10)` | Total $600.000; $1.900.000 + $600.000 = $2.500.000 > $2.000.000 → lanza **`CreditoExcedidoException`**. Stock Súper sigue en **40**; saldo y cajas del cliente #2 sin cambios. |
| CA-04 | Stock insuficiente | `VentaMayorista(cliente #6, SUPER, 41)` | Hay 40 cajas de Súper → lanza **`StockCalibreInsuficienteException`** (solicitadas=41, disponibles=40). Stock y cliente #6 sin cambios. |
| CA-05 | Devolución de cajas | `registrarDevolucion(cliente #1, 4)` | Cajas prestadas pasa de 10 a **6**. Luego `registrarDevolucion(#1, 7)` lanza **`IllegalArgumentException`** y el saldo de cajas se mantiene en 6. |

## Validación de datos (carga de CSV)

`CargadorCsv.cargarClientes("datos/clientes_mayoristas.csv")` debe lanzar `DatosInvalidosException` con **2 errores**:

- `línea 5`: `limite_credito` no es numérico (`abc`).
- `línea 6`: `cuota_max_cajas` es negativa (`-5`).

`CargadorCsv.cargarInventario("datos/stock_calibres.csv")` debe cargar sin errores.

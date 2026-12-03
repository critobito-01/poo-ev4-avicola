# ESPECIFICACION.md — Sistema de Despacho de Huevos y Control de Envases Retornables

Complementa a `PROPUESTA.md`. Define los datos, las reglas de negocio y la estructura del código (Java 21).
Las reglas marcadas con **(a confirmar)** son supuestos del equipo que no están en la propuesta.

## 1. Estructura del código (`src/avicola/`)

| Clase | Rol |
|---|---|
| `Calibre` (enum) | `PRIMERA`, `EXTRA`, `SUPER`, con su precio por caja |
| `Cliente` | Mayorista: límite de crédito, saldo pendiente, cajas prestadas y cuota de cajas |
| `Inventario` | Stock de cajas por calibre |
| `Venta` (abstracta) | Contrato común: `calcularTotal()`, `validar()`, `confirmar()` |
| `VentaDetalle` | Pago inmediato, sin descuento, sin crédito, sin cajas retornables |
| `VentaMayorista` | Descuento por volumen, crédito y cajas prestadas |
| `GestorDespacho` | Procesa ventas y registra devoluciones |
| `CargadorCsv` | Lee y valida `stock_calibres.csv` y `clientes_mayoristas.csv` |
| `StockCalibreInsuficienteException`, `CreditoExcedidoException`, `DatosInvalidosException` | Excepciones personalizadas (checked) |

El polimorfismo está en `Venta`: `GestorDespacho.procesarVenta(Venta)` funciona igual para `VentaDetalle` y `VentaMayorista`.

## 2. Reglas de negocio

1. **Unidad de venta:** la caja. Los precios de lista por caja son: Primera $50.000, Extra $55.000, Súper $60.000 (CLP) **(a confirmar)**.
2. **Venta al detalle:** total = cajas × precio. Solo valida stock.
3. **Venta mayorista:** total = cajas × precio × (1 − descuento).
   - Descuento por volumen **(a confirmar)**: 0% con menos de 20 cajas, 5% desde 20, 10% desde 50.
4. **Orden de validación** (mayorista): primero stock, luego crédito y al final cuota de cajas.
5. **Crédito:** se rechaza si `saldoPendiente + total > limiteCredito`. Quedar exactamente en el límite es válido.
6. **Cuota de cajas:** se rechaza si `cajasPrestadas + cajas > cuotaMaxCajas`. Quedar exactamente en la cuota es válido. Se lanza `CreditoExcedidoException` con un mensaje que indica cuál límite se superó **(a confirmar)**.
7. **Atomicidad:** si cualquier validación falla, no se modifica el stock ni el cliente.
8. **Confirmación:** descuenta el stock; en la venta mayorista suma el total al saldo pendiente y las cajas a `cajasPrestadas`.
9. **Devolución:** descuenta cajas de `cajasPrestadas`. Devolver 0 o menos cajas, o más de las prestadas, lanza `IllegalArgumentException`.

## 3. Archivos de datos (`datos/`)

- `stock_calibres.csv`: `calibre,cajas_disponibles` (encabezado en la línea 1).
- `clientes_mayoristas.csv`: `id,nombre,limite_credito,saldo_pendiente,cajas_prestadas,cuota_max_cajas`.
- Una fila es **inválida** si faltan columnas, hay valores no numéricos o negativos, el nombre está vacío, el calibre no existe o el id está repetido.
- El cargador acumula **todos** los errores (`línea N: motivo`) y lanza `DatosInvalidosException`.
- `clientes_mayoristas.csv` incluye a propósito dos filas con errores (líneas 5 y 6) para probar estas validaciones.

## 4. Compilación

Desde la raíz del repositorio:

```
javac -d out src/avicola/*.java
```

El esqueleto compila; los cuerpos de los métodos están pendientes (`// TODO`).

# PROPUESTA.md — Sistema de Despacho de Huevos y Control de Envases Retornables

## 1. Problema
Una avícola/distribuidora de huevos sufre pérdidas económicas continuas debido a dos factores críticos en su canal de distribución:
- **Pérdida de cajas y bandejas plásticas retornables:** Cada caja retenida o no devuelta por clientes mayoristas representa una pérdida nula de retorno (costo estimado entre $3.500 y $5.000 CLP por unidad). En operaciones promedio, se pierden entre 80 y 150 envases al mes sin registro claro de responsables.
- **Quiebres de stock y despacho erróneo por calibre:** La falta de validación inmediata entre el inventario disponible por categoría (Primera, Extra, Súper) y las órdenes cargadas genera entregas incompletas o compromisos de venta sin respaldo real en bodega.

## 2. Proceso actual
Actualmente, el encargado de despacho registra las salidas en cuadernos de anotaciones o planillas de Excel desvinculadas:
- Las entregas a mayoristas se anotan manualmente indicando el volumen de cajas entregadas.
- La recepción de cajas vacías de retorno depende del reporte verbal del chofer al regresar de la ruta.
- No existe un control automatizado que bloquee un despacho si el cliente ya superó su límite de crédito acordado o si sobrepasó la cuota máxima de cajas prestadas sin devolver.

## 3. Alternativas analizadas
- **Alternativa 1 (Sin software):** Exigir cobro en efectivo como depósito en garantía por cada caja plástica entregada al momento del despacho. 
  * *Desventaja:* Desincentiva fuertemente la compra de clientes mayoristas recurrentes y complejiza el manejo de caja chica en la ruta de reparto.
- **Alternativa 2 (ERP Genérico de Mercado):** Adquirir licencias de un software contable/logístico corporativo.
  * *Desventaja:* Elevado costo de implementación y complejidad innecesaria para las reglas específicas del rubro avícola (manejo dinámico de calibres y envases retornables).
- **Alternativa 3 (Propuesta seleccionada - MVP Java):** Desarrollo de un sistema enfocado en la gestión de despacho por calibre, control de crédito mayorista y trazabilidad de cajas devueltas.

## 4. Alcance
### Lo que SÍ hace el sistema:
- Clasifica y descuenta stock disponible según el calibre del huevo (Primera, Extra, Súper).
- Aplica polimorfismo comercial diferenciando entre `VentaDetalle` (pago inmediato, sin cajas retornables) y `VentaMayorista` (descuentos por volumen, validación de crédito y asignación de cajas prestadas).
- Bloquea transacciones lanzando excepciones personalizadas (`StockCalibreInsuficienteException` y `CreditoExcedidoException`) antes de alterar el estado del sistema.
- Registra la devolución de envases plásticos actualizando el saldo pendiente por cliente.

### Lo que NO hace el sistema (Fuera de alcance):
- No gestiona variables del proceso productivo (alimentación de aves, recolección en gallineros o tasa de postura).
- No realiza facturación electrónica integrada con el SII ni pagos en línea.
- No gestiona la liquidación de sueldos ni choferes de la flota.

## 5. Implementación
- **Operación:** El sistema será operado directamente por el encargado de bodega/despacho a través de una interfaz web liviana conectada al backend Java.
- **Origen de Datos:** Carga inicial de datos de inventario y clientes mediante archivos planos CSV (`stock_calibres.csv`, `clientes_mayoristas.csv`).
- **Puesta en marcha:** Despliegue en servidor local de la distribuidora mediante un ejecutable ejecutable en Java 21 / Spring Boot, sin requerir infraestructura en la nube compleja.

## 6. Impacto y Métricas
- **Reducción del 80% en pérdida de envases retornables:** Medido a través de la comparación del inventario físico de cajas plásticas al cierre del primer mes de prueba piloto.
- **Cero despachos en sobregiro:** Eliminación del 100% de entregas fiadas a clientes mayoristas que excedan su límite de crédito autorizado.
- **Trazabilidad de stock:** Coincidencia exacta entre el stock físico por calibre en bodega y el saldo registrado en el sistema.

## 7. Riesgos
- **Riesgo operativo:** Que el encargado de recepción omita registrar las cajas vacías descargadas por el chofer al finalizar la jornada. *Mitigación:* Requerir la emisión de un comprobante digital de retorno para cerrar la hoja de ruta del chofer.
- **Riesgo de datos:** Inconsistencia en la carga inicial de saldos de clientes en los archivos CSV. *Mitigación:* Validación previa de formato e integridad mediante excepciones al arrancar el sistema.

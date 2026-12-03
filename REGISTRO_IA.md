Prompts Utilizados

Prompt 1 (Definicion del Problema y Propuesta):
"actua como consultor para la evaluacion 4 de poo. ayudame a hacer propuesta.md para un problema de despacho de huevos y cajas retornables en una avicola. responde las 7 preguntas de la pauta: 1 problema cuantitativo con perdidas de cajas (3500 a 5000 clp) y stock por calibre (primera extra super), 2 proceso actual en cuaderno, 3 tres alternativas (sin software con deposito, erp generico y mvp java), 4 alcance lo que hace y lo que no hace, 5 implementacion en java 21 spring boot con csv, 6 impacto y metricas como 80% menos cajas perdidas y cero sobregiro, 7 riesgos operativos y de datos. damelo en markdown listo para copiar"

Prompt 2 (Modelo Orientado a Objetos):
"disena el modelo de clases en java 21 para el sistema avicola siguiendo la pauta y evitando las 8 senales de mal diseno. usa polimorfismo con una clase abstracta venta y subclases ventadetalle y ventamayorista (descuentos por volumen credito y cajas). pon cliente (limite credito saldo cajas prestadas cuota max), inventario (primera extra super), gestordespacho y las excepciones checked stockcalibreinsuficienteexception y creditoexcedidoexception. muestra atributos privados metodos y relaciones para hacer el modelo.png"

Prompt 3 (Especificacion y Casos de Aceptacion):
"genera los archivos especificacion.md y aceptacion.md para el sistema avicola. en especificacion.md pon los paquetes reglas comerciales (precios por caja descuentos) orden de validacion atomica stock, credito y cajas y lectura csv acumulando errores en datosinvalidosexception. en aceptacion.md haz la tabla con 5 casos de prueba deterministas ca01 a ca05 con valores esperados y pon 2 filas malas en el csv de clientes para probar validaciones"

Prompt 4 (Esqueleto compilable en Java 21):
"dame el esqueleto de codigo java 21 organizandolo en avicola.modelo avicola.excepciones avicola.persistencia y avicola.app. pon todas las clases atributos private constructores retornos excepciones y javadoc completo con param return y throws. no implementes la logica interna pon solo los cuerpos con // todo para que compile limpio con javac"

Error de la IA Detectado y Corregido

Descripcion del error:
Al solicitar el codigo fuente en la primera iteracion, la IA genero la implementacion completa de la logica de negocio en todos los metodos (calculos automaticos de descuentos, validacion de saldos en VentaMayorista y descuento fisico de stock en Inventario) en lugar de entregar unicamente la estructura del esqueleto.

Criterio de deteccion:
El equipo reviso la respuesta entregada contra el requerimiento explicito de la pauta para la Clase 1 ("esqueleto que compila con JavaDoc y cuerpos con // TODO").

Accion de correccion aplicada:
Se rechazo el codigo funcional y se instruyo a la IA a rehacer las clases manteniendo la totalidad de las firmas, visibilidades y anotaciones JavaDoc, pero reemplazando la logica interna por comentarios // TODO (y valores neutros de retorno minimos para garantizar compilacion). Con esto se obtuvo el esqueleto compilable limpio requerido para la primera entrega del proyecto.

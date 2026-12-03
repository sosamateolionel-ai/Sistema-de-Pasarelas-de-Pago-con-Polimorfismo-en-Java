# Sistema de Pasarelas de Pago con Polimorfismo en Java

## Descripción

Este proyecto consiste en desarrollar un sistema de procesamiento de pagos que permite realizar compras utilizando diferentes medios de pago: tarjeta de crédito, criptomonedas (USDT) y billetera digital.

Mediante la interfaz `ProcesadorPago`, todas las pasarelas implementan un contrato común, pero cada una aplica sus propias reglas de validación, autorización y actualización de saldo.

La clase `CarritoCompras` permite agregar productos, calcular el importe total y finalizar las compras utilizando cualquier pasarela compatible. Además, el sistema contempla reintentos de pago con otros medios cuando una operación es rechazada.

## Funcionamiento del programa

1. Se crean tres medios de pago: tarjeta de crédito, criptomoneda y billetera digital.
2. Se inicializa un carrito de compras.
3. Se agregan productos y se calcula el total de cada compra.
4. Se intenta procesar el pago con una pasarela determinada.
5. Si el pago es rechazado, se intenta nuevamente con otro medio de pago cuando está previsto en el programa.
6. Cuando un pago es aprobado, se genera un número de pedido y se vacía el carrito.
7. Cuando un pago es rechazado, los productos permanecen en el carrito para permitir otro intento.
8. Finalmente, se muestra un resumen con la cantidad de intentos, pagos aprobados y rechazados.

## Clases principales

### `ProcesadorPago.java`

Interfaz que define el contrato común para todas las pasarelas de pago.

Establece dos métodos:
- `efectuarCobro(double monto)`: intenta procesar un cobro y devuelve `true` si es aprobado.
- `getNombre()`: devuelve el nombre del medio de pago.

### `PagoTarjetaCredito.java`

Implementa la interfaz `ProcesadorPago` y representa los pagos mediante tarjeta de crédito.

Sus características son:
- Valida que el número de tarjeta tenga 16 caracteres.
- Rechaza importes menores o iguales a cero.
- Genera un token utilizando los últimos cuatro dígitos de la tarjeta.
- Comprueba que exista crédito disponible.
- Descuenta el importe cuando el pago es aprobado.
- Genera un código de autorización para las operaciones exitosas.

También utiliza atributos estáticos para contabilizar los tokens emitidos y las autorizaciones realizadas.

### `PagoCripto.java`

Implementa la interfaz `ProcesadorPago` y representa los pagos mediante criptomonedas USDT.

Sus características son:
- Utiliza una dirección de billetera.
- Convierte el importe en pesos a USDT según la cotización establecida.
- Calcula una comisión de red del 0,5%.
- Comprueba que exista saldo suficiente para cubrir el importe y la comisión.
- Descuenta el total de USDT cuando la operación es aprobada.
- Simula una transacción con 12 confirmaciones.

### `PagoBilleteraDigital.java`

Implementa la interfaz `ProcesadorPago` y representa los pagos mediante una billetera digital.

Sus características son:
- Identifica la cuenta mediante un alias.
- Comprueba que el importe no supere el límite por operación.
- Verifica que exista saldo suficiente.
- Descuenta el importe cuando el pago es aprobado.

### `CarritoCompras.java`

Administra los productos y las operaciones de compra.

Sus responsabilidades son:
- Agregar productos y precios mediante un `LinkedHashMap`.
- Calcular el importe total.
- Mostrar el detalle de los productos.
- Verificar que el carrito no esté vacío.
- Comprobar que el total informado coincida con el calculado.
- Procesar pagos mediante cualquier objeto `ProcesadorPago`.
- Generar números de pedido correlativos a partir del 1001.
- Vaciar el carrito cuando una compra es aprobada.
- Conservar los productos cuando un pago es rechazado.

### `Main.java`

Contiene el método principal del programa.

Ejecuta cuatro escenarios de compra:

- **Compra 1: equipamiento.** Se intenta pagar con tarjeta de crédito, pero el crédito disponible es insuficiente. Luego se reintenta con criptomonedas y la operación es aprobada.
- **Compra 2: accesorios.** La billetera digital rechaza el pago por saldo insuficiente. Se reintenta con tarjeta de crédito y la compra es aprobada.
- **Compra 3: mobiliario.** La billetera digital vuelve a rechazar el pago por saldo insuficiente. La tarjeta de crédito aprueba el segundo intento.
- **Compra 4: compra menor.** La billetera digital aprueba el pago directamente.

También contabiliza los intentos y las operaciones aprobadas.

## Resultados esperados

El programa procesa cuatro compras con los siguientes resultados:

| Compra | Importe | Primer intento | Resultado final |
|---|---:|---|---|
| Equipamiento | $200.000,00 | Tarjeta | Aprobada con cripto |
| Accesorios | $30.000,00 | Billetera | Aprobada con tarjeta |
| Mobiliario | $60.000,00 | Billetera | Aprobada con tarjeta |
| Compra menor | $5.000,00 | Billetera | Aprobada |

**Detalle de las operaciones:**

- Compra 1: la tarjeta rechaza el pago por crédito insuficiente. Cripto debita 201 USDT, incluyendo la comisión de red, y deja un saldo de 99 USDT.
- Compra 2: la billetera rechaza el pago por saldo insuficiente. La tarjeta aprueba el cobro y queda con $70.000,00 disponibles.
- Compra 3: la billetera rechaza el pago por saldo insuficiente. La tarjeta aprueba el cobro y queda con $10.000,00 disponibles.
- Compra 4: la billetera aprueba el pago y queda con $15.000,00 disponibles.

**Resumen final esperado:**

| Concepto | Resultado |
|---|---:|
| Compras realizadas | 4 |
| Intentos de pago | 7 |
| Pagos aprobados | 4 |
| Pagos rechazados | 3 |
| Pedidos generados | 1001 al 1004 |

## Conceptos de programación aplicados

- **Interfaces:** definición de un contrato común mediante `ProcesadorPago`.
- **Implementación de interfaces:** las tres pasarelas implementan los métodos requeridos.
- **Polimorfismo:** el carrito procesa diferentes medios de pago mediante una referencia de tipo `ProcesadorPago`.
- **Sobrescritura (`@Override`):** cada pasarela implementa su propia lógica de cobro.
- **Encapsulamiento:** utilización de atributos privados.
- **Colecciones:** almacenamiento de productos mediante `LinkedHashMap`.
- **Mapas:** asociación de nombres de productos con sus precios.
- **Atributos estáticos:** contadores compartidos para tokens, autorizaciones y números de pedido.
- **Validaciones:** comprobación de importes, límites, saldos y datos de tarjetas.
- **Manejo de estados:** conservación o vaciado del carrito según el resultado del pago.
- **Reutilización de código:** utilización de una interfaz para integrar diferentes medios de pago.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `LinkedHashMap` y `Map`.
- Programación Orientada a Objetos.

## Ejecución del proyecto

<img width="682" height="561" alt="image" src="https://github.com/user-attachments/assets/dff2df38-0bc7-43be-be0f-1b4ad3e41b29" />
<img width="571" height="808" alt="image" src="https://github.com/user-attachments/assets/6112e50d-5d66-4100-995d-9cd664e9d196" />
<img width="316" height="156" alt="image" src="https://github.com/user-attachments/assets/a0828eb6-293c-46d5-b329-36e0c42ea77f" />

## Estructura del proyecto

```text
PasarelasPago/
│
├── ProcesadorPago.java
├── PagoTarjetaCredito.java
├── PagoCripto.java
├── PagoBilleteraDigital.java
├── CarritoCompras.java
├── Main.java
│
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de interfaces y polimorfismo en Java mediante el desarrollo de un sistema de pagos que permita integrar diferentes pasarelas, procesar compras, validar operaciones, administrar saldos y realizar reintentos utilizando distintos medios de pago.

## Autor

Desarrollado por **Mateo Lionel Sosa**.

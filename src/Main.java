public class Main {
    private static int intentos = 0;
    private static int aprobados = 0;

    private static boolean pagar(CarritoCompras carrito, ProcesadorPago pasarela) {
        intentos++;
        boolean ok = carrito.finalizarCompra(pasarela, carrito.calcularTotal());
        if (ok) aprobados++;
        return ok;
    }

    public static void main(String[] args) {
        PagoTarjetaCredito tarjeta = new PagoTarjetaCredito("4000123412345678", 100000);
        PagoCripto cripto = new PagoCripto("0xABC123DEF4567890ABC123DEF4567890ABC123DE", 300, 1000);
        PagoBilleteraDigital billetera = new PagoBilleteraDigital("laura.gomez.pay", 20000, 50000);

        CarritoCompras carrito = new CarritoCompras();
        ProcesadorPago pasarela; // la pasarela cambia durante la ejecución

        System.out.println("=== COMPRA 1: equipamiento ===");
        carrito.agregarProducto("Teclado mecánico", 40000);
        carrito.agregarProducto("Mouse inalámbrico", 20000);
        carrito.agregarProducto("Monitor 24\"", 140000);
        carrito.mostrarDetalle();
        pasarela = tarjeta;
        if (!pagar(carrito, pasarela)) {
            pasarela = cripto; // se reintenta con otra pasarela
            pagar(carrito, pasarela);
        }

        System.out.println("=== COMPRA 2: accesorios ===");
        carrito.agregarProducto("Cable HDMI", 8000);
        carrito.agregarProducto("Funda notebook", 22000);
        carrito.mostrarDetalle();
        pasarela = billetera;
        if (!pagar(carrito, pasarela)) {
            pagar(carrito, tarjeta);
        }

        System.out.println("=== COMPRA 3: mobiliario ===");
        carrito.agregarProducto("Silla ergonómica", 60000);
        carrito.mostrarDetalle();
        pasarela = billetera;
        if (!pagar(carrito, pasarela)) {
            pagar(carrito, tarjeta);
        }

        System.out.println("=== COMPRA 4: compra menor ===");
        carrito.agregarProducto("Pad para mouse", 5000);
        carrito.mostrarDetalle();
        pagar(carrito, billetera);

        System.out.println("=== RESUMEN ===");
        System.out.println("Intentos de pago: " + intentos);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Rechazados: " + (intentos - aprobados));
    }
}
import java.util.LinkedHashMap;
import java.util.Map;

public class CarritoCompras {
    private static int proximoPedido = 1001;

    private Map<String, Double> productos = new LinkedHashMap<>();

    public void agregarProducto(String nombre, double precio) {
        productos.put(nombre, precio);
    }

    public double calcularTotal() {
        double total = 0;
        for (double precio : productos.values()) {
            total += precio;
        }
        return total;
    }

    public void mostrarDetalle() {
        System.out.println("--- CARRITO ---");
        for (Map.Entry<String, Double> p : productos.entrySet()) {
            System.out.println(" - " + p.getKey() + ": $" + String.format("%.2f", p.getValue()));
        }
        System.out.println(" Total: $" + String.format("%.2f", calcularTotal()));
        System.out.println();
    }

    // Acepta cualquier ProcesadorPago: no sabe qué protocolo hay detrás
    public boolean finalizarCompra(ProcesadorPago pasarela, double total) {
        if (productos.isEmpty()) {
            System.out.println("[CARRITO] El carrito está vacío.");
            return false;
        }
        if (Math.abs(total - calcularTotal()) > 0.01) {
            System.out.println("[CARRITO] El total informado no coincide con el carrito.");
            return false;
        }

        System.out.println("[CARRITO] Finalizando compra por $" + String.format("%.2f", total) +
                " con " + pasarela.getNombre() + "...");
        boolean aprobado = pasarela.efectuarCobro(total); // cada pasarela aplica su lógica

        if (aprobado) {
            System.out.println("[CARRITO] COMPRA APROBADA. Pedido #" + proximoPedido++);
            productos.clear();
        } else {
            System.out.println("[CARRITO] COMPRA RECHAZADA. El carrito se conserva para reintentar.");
        }
        System.out.println();
        return aprobado;
    }
}
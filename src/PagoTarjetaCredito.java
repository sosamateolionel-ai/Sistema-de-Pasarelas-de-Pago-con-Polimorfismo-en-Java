public class PagoTarjetaCredito implements ProcesadorPago {
    private static int tokensEmitidos = 0;
    private static int autorizaciones = 0;

    private String numeroTarjeta;
    private double disponible; // crédito disponible

    public PagoTarjetaCredito(String numeroTarjeta, double disponible) {
        this.numeroTarjeta = numeroTarjeta;
        this.disponible = disponible;
    }

    @Override
    public String getNombre() { return "TARJETA DE CRÉDITO"; }

    @Override
    public boolean efectuarCobro(double monto) {
        if (numeroTarjeta == null || numeroTarjeta.length() != 16) {
            System.out.println("[TARJETA] Rechazada: número de tarjeta inválido.");
            return false;
        }
        if (monto <= 0) {
            System.out.println("[TARJETA] Rechazada: monto inválido.");
            return false;
        }

        // Tokenización: el sistema nunca maneja el número completo
        String ultimos4 = numeroTarjeta.substring(12);
        String token = String.format("tok_%s_%03d", ultimos4, ++tokensEmitidos);
        System.out.println("[TARJETA] Tokenizando tarjeta **** " + ultimos4 + " -> " + token);

        System.out.println("[TARJETA] Autorizando $" + String.format("%.2f", monto) +
                " (disponible $" + String.format("%.2f", disponible) + ")...");
        if (monto > disponible) {
            System.out.println("[TARJETA] Rechazada: límite de crédito insuficiente.");
            return false;
        }

        disponible -= monto;
        autorizaciones++;
        System.out.println("[TARJETA] Aprobada: código " + String.format("AUT-%04d", autorizaciones) +
                ". Disponible: $" + String.format("%.2f", disponible) + ".");
        return true;
    }
}
public class PagoCripto implements ProcesadorPago {
    private static final double COMISION_RED = 0.005; // 0,5%
    private static final int CONFIRMACIONES = 12;

    private String direccionWallet;
    private double saldoUsdt;
    private double cotizacion; // pesos por cada USDT

    public PagoCripto(String direccionWallet, double saldoUsdt, double cotizacion) {
        this.direccionWallet = direccionWallet;
        this.saldoUsdt = saldoUsdt;
        this.cotizacion = cotizacion;
    }

    @Override
    public String getNombre() { return "CRIPTOMONEDA (USDT)"; }

    @Override
    public boolean efectuarCobro(double monto) {
        if (monto <= 0) {
            System.out.println("[CRIPTO] Rechazada: monto inválido.");
            return false;
        }
        String wallet = direccionWallet.substring(0, 6) + "..." +
                direccionWallet.substring(direccionWallet.length() - 4);
        System.out.println("[CRIPTO] Billetera " + wallet + " | Saldo: " +
                String.format("%.2f", saldoUsdt) + " USDT");

        double montoUsdt = monto / cotizacion;
        double comision = montoUsdt * COMISION_RED;
        double total = montoUsdt + comision;
        System.out.println("[CRIPTO] Convirtiendo $" + String.format("%.2f", monto) +
                " a USDT (cotización $" + String.format("%.2f", cotizacion) + "): " +
                String.format("%.2f", montoUsdt) + " USDT");
        System.out.println("[CRIPTO] Comisión de red (0,5%): " + String.format("%.2f", comision) +
                " USDT | Total a debitar: " + String.format("%.2f", total) + " USDT");

        if (total > saldoUsdt) {
            System.out.println("[CRIPTO] Rechazada: saldo insuficiente en la wallet.");
            return false;
        }

        saldoUsdt -= total;
        System.out.println("[CRIPTO] Transacción confirmada (" + CONFIRMACIONES +
                " confirmaciones). Saldo restante: " + String.format("%.2f", saldoUsdt) + " USDT.");
        return true;
    }
}
class PagoBilleteraDigital implements ProcesadorPago {
    private String alias;
    private double saldo;
    private double limiteOperacion;

    public PagoBilleteraDigital(String alias, double saldo, double limiteOperacion) {
        this.alias = alias;
        this.saldo = saldo;
        this.limiteOperacion = limiteOperacion;
    }

    @Override
    public String getNombre() { return "BILLETERA DIGITAL"; }

    @Override
    public boolean efectuarCobro(double monto) {
        System.out.println("[BILLETERA] Alias " + alias + " | Saldo: $" + String.format("%.2f", saldo));
        if (monto <= 0) {
            System.out.println("[BILLETERA] Rechazada: monto inválido.");
            return false;
        }
        if (monto > limiteOperacion) {
            System.out.println("[BILLETERA] Rechazada: supera el límite por operación ($" +
                    String.format("%.2f", limiteOperacion) + ").");
            return false;
        }
        if (monto > saldo) {
            System.out.println("[BILLETERA] Rechazada: saldo insuficiente.");
            return false;
        }

        saldo -= monto;
        System.out.println("[BILLETERA] Aprobada: saldo restante $" + String.format("%.2f", saldo) + ".");
        return true;
    }
}
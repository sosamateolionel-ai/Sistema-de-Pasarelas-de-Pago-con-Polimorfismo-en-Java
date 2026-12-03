public interface ProcesadorPago {
    // Devuelve true si el cobro fue aprobado
    boolean efectuarCobro(double monto);

    String getNombre();
}
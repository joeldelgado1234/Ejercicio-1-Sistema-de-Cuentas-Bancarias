public class CuentaAhorros implements OperacionesBancarias {

    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaAhorros(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    @Override
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito: $" + monto + " - Saldo: $" + saldo);
    }

    @Override
    public boolean retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro: $" + monto + " - Saldo: $" + saldo);

            // Regla: si saldo < 100, cobra comisión de 5
            if (saldo < 100) {
                saldo -= 5;
                System.out.println("Comisión aplicada: $5.0 - Saldo: $" + saldo);
            }
            return true;
        }
        System.out.println("Retiro no permitido, saldo insuficiente.");
        return false;
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }
}

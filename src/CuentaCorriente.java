public class CuentaCorriente implements OperacionesBancarias, Transferible{
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private double sobregiromax = -500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    @Override
    public void depositar(double monto) {
        saldo+=monto;
    }

    @Override
    public boolean retirar(double monto) {
        if(saldo-monto>sobregiromax){
            saldo-=monto;
            System.out.println("Retiro: $"+ monto +" - Saldo: $"+ saldo+
                    (saldo < 0 ?"(Sobregiro usado)": ""));
            return true;
        }
        System.out.println("No se puede retirra, excede el sobregiro");
        return false;
    }

    @Override
    public boolean transferir(double monto, String cuentaDestino) {
        if(saldo-monto>=sobregiromax){
            saldo-=monto;
            System.out.println("Transferencia: $" + monto + " a cuenta " + cuentaDestino +
                    " - Saldo: $" + saldo);
            return true ;
        }
        System.out.println("Transferencia no permitida, excede sobregiro.");
        return false;
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }
}

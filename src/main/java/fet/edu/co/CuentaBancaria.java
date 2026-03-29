package fet.edu.co;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public synchronized void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito de: " + monto + " | Saldo actual: " + saldo);
    }

    public synchronized void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Intento retirar: " + monto + " | Saldo actual: " + saldo);
        }
        saldo -= monto;
        System.out.println("Retiro de: " + monto + " | Saldo actual: " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}
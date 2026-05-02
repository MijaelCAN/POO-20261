package Semana6;

public class CuentaBCP {
    private String numeroCuenta;
    private double saldo;
    private boolean activa;

    public CuentaBCP() {
    }
    public CuentaBCP(String numeroCuenta, double saldo, boolean activa) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.activa = activa;
    }

    public void depositar(double cantidad){
        if(activa == false) throw new IllegalStateException("Cuenta inactiva");
        if(cantidad < 0) throw new IllegalArgumentException("Cantidad debe ser positiva");
        saldo += cantidad;
    }
    public void retirar(double cantidad){
        if(cantidad < 0) throw new IllegalArgumentException("Cantidad debe ser positiva");
        if(cantidad > saldo) throw new IllegalArgumentException("Saldo insuficiente");
        if(activa == false) throw new IllegalStateException("Cuenta inactiva");
        if(cantidad == saldo) activa = false;
        saldo -= cantidad;
    }

    public double getSaldo() {
        return saldo;
    }
}

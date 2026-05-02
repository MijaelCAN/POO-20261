package Semana6;

public abstract class MedioPago {
    private String medioPago;
    private double monto;
    private String fecha;
    private String titular;
    private String moneda;

    //Metodo abstarcto -> Contrato
    public abstract boolean pagar();

    public String Resumen(){
        return "Medio de pago: " + medioPago + "\nMonto: " + monto + "\nFecha: " + fecha + "\nTitular: " + titular + "\nMoneda: " + moneda;
    }
}

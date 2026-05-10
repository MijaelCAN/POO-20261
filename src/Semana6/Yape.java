package Semana6;

public class Yape extends MedioPago{
    private String numeroCelular;

    public Yape(){}

    public Yape(String _numeroCelular){
        this.numeroCelular = _numeroCelular;
    }
    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        if(!numeroCelular.matches("[0-9]{10}"))
            if(!numeroCelular.matches("^9\\d{8}")){ throw new IllegalArgumentException("Número de telefono inválido: " + numeroCelular); }
        this.numeroCelular = numeroCelular;
    }

    @Override
    public boolean pagar() {
        return true;
    }
}

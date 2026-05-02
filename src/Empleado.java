public class Empleado {

    private static int contadorEmpleados = 0;
    private int empleadoId = 0;
    private String nombre = "Generico";
    private double salario = 0.0;
    private String cargo = "Sin cargo";

    public Empleado() {
        contadorEmpleados++;
    }
    public Empleado(int empleadoId, String nombre, double salario, String cargo) {
        this.empleadoId = empleadoId;
        this.nombre = nombre;
        this.salario = salario;
        this.cargo = cargo;
        contadorEmpleados++;
    }

    public  static int contarEmpleados(){
        return contadorEmpleados;
    }
    public double calcularBono( int meses){
        return salario * meses * 0.1;
    }

    public int getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(int empleadoId) {
        this.empleadoId = empleadoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(!nombre.isEmpty()) {
            this.nombre = nombre;
        }
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario >= 0){
            this.salario = salario;
        }
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void mostrarInformacion(){
        System.out.println("EmpleadoId: " + empleadoId);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
        System.out.println("Cargo: " + cargo);
    }
}

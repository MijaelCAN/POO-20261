

public class Estudiante {
    private String nombre;
    private int edad;
    private String carrera;
    private String semestre;
    private double[] nota;
    private double promedio;

    public Estudiante() {
    }
    public Estudiante(String nombre, int edad, String carrera, String semestre, double[] nota) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = semestre;
        this.nota = nota;
    }
    public void calcularPromedio() {
        double suma = 0;
        for (double nota : nota) {
            suma += nota;
        }
        promedio = suma / nota.length;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public double[] getNota() {
        return nota;
    }

    public void setNota(double[] nota) {
        this.nota = nota;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public void mostrarInofrmacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
        System.out.println("Notas: " + java.util.Arrays.toString(nota));
        System.out.println("Promedio: " + promedio);
    }
}

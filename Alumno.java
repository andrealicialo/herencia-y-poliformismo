public class Alumno extends Usuario {
    private String matricula;

    // Constructor vacío
    public Alumno() {
        super();
    }

    // Constructor con parámetros
    public Alumno(String nombre, int edad, String matricula) {
        super(nombre, edad);
        this.matricula = matricula;
    }

    // Getters y Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    // Polimorfismo: Sobrescribimos el método mostrarDatos()
    @Override
    public void mostrarDatos() {
        System.out.println("Alumno -> Nombre: " + getNombre() + ", Edad: " + getEdad() + ", Matrícula: " + matricula);
    }
}

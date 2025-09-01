public class Profesor extends Usuario {
    private String asignatura;

    // Constructor vacío
    public Profesor() {
        super();
    }

    // Constructor con parámetros
    public Profesor(String nombre, int edad, String asignatura) {
        super(nombre, edad);
        this.asignatura = asignatura;
    }

    // Getters y Setters
    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    // Polimorfismo: Sobrescribimos el método mostrarDatos()
    @Override
    public void mostrarDatos() {
        System.out.println("Profesor -> Nombre: " + getNombre() + ", Edad: " + getEdad() + ", Asignatura: " + asignatura);
    }
}

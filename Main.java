public class Main {
    public static void main(String[] args) {
        // Crear instancias de Alumno y Profesor
        Alumno alumno1 = new Alumno("Carlos", 20, "A1234");
        Profesor profesor1 = new Profesor("Ana", 40, "Matemáticas");

        // Usar polimorfismo
        Usuario usuario1 = alumno1; // Alumno visto como Usuario
        Usuario usuario2 = profesor1; // Profesor visto como Usuario

        // Llamadas normales
        alumno1.mostrarDatos();
        profesor1.mostrarDatos();

        // Llamadas polimórficas
        usuario1.mostrarDatos();
        usuario2.mostrarDatos();
    }
}

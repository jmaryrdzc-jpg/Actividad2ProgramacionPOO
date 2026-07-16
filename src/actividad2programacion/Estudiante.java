package actividad2programacion;

/**
 * Clase base que representa la información general de un estudiante.
 * Sus atributos y métodos serán reutilizados por las clases derivadas.
 */
public class Estudiante {

    // Atributos generales de todos los estudiantes
    protected String nombre;
    protected String matricula;
    protected int edad;

    /**
     * Constructor de la clase base.
     *
     * @param nombre Nombre completo del estudiante.
     * @param matricula Matrícula del estudiante.
     * @param edad Edad del estudiante.
     */
    public Estudiante(String nombre, String matricula, int edad) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.edad = edad;
    }

    /**
     * Muestra la información general del estudiante.
     * Este método podrá sobrescribirse en las clases derivadas.
     */
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Edad: " + edad);
    }

    /**
     * Método heredado que indica si el estudiante es mayor de edad.
     */
    public void verificarMayoriaEdad() {
        if (edad >= 18) {
            System.out.println("El estudiante es mayor de edad.");
        } else {
            System.out.println("El estudiante es menor de edad.");
        }
    }
}
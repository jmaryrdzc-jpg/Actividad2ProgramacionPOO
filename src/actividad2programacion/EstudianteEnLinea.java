package actividad2programacion;

/**
 * Clase derivada que representa a un estudiante en línea.
 * Hereda los atributos y métodos de la clase Estudiante.
 */
public class EstudianteEnLinea extends Estudiante {

    // Atributos propios
    private String plataforma;
    private String correoInstitucional;

    // Constructor
    public EstudianteEnLinea(String nombre, String matricula, int edad,
                             String plataforma, String correoInstitucional) {

        super(nombre, matricula, edad);

        this.plataforma = plataforma;
        this.correoInstitucional = correoInstitucional;
    }

    /**
     * Sobrescribe el método de la clase base.
     */
    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Plataforma: " + plataforma);
        System.out.println("Correo institucional: " + correoInstitucional);
    }

    /**
     * Método exclusivo.
     */
    public void mostrarPlataforma() {

        System.out.println("El estudiante utiliza la plataforma "
                + plataforma + " para tomar sus clases.");
    }

}
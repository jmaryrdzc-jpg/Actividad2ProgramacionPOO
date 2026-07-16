package actividad2programacion;

/**
 * Clase derivada que representa a un estudiante presencial.
 * Hereda los atributos y métodos de la clase Estudiante.
 */
public class EstudiantePresencial extends Estudiante {

    // Atributos propios
    private String salon;
    private String turno;

    // Constructor
    public EstudiantePresencial(String nombre, String matricula, int edad,
                                String salon, String turno) {

        super(nombre, matricula, edad);

        this.salon = salon;
        this.turno = turno;
    }

    /**
     * Sobrescribe el método de la clase base.
     */
    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Salón: " + salon);
        System.out.println("Turno: " + turno);
    }

    /**
     * Método exclusivo.
     */
    public void mostrarUbicacion() {

        System.out.println("El estudiante asiste al salón "
                + salon + " en el turno " + turno + ".");
    }

}
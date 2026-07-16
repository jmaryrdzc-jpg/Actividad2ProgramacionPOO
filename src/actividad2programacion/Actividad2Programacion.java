package actividad2programacion;

/**
 * Clase principal del programa.
 * Demuestra el uso de la herencia mediante estudiantes presenciales
 * y estudiantes en linea.
 */
public class Actividad2Programacion {

    public static void main(String[] args) {

        // ===============================
        // Estudiante presencial
        // ===============================
       EstudiantePresencial estudiante1 =
        new EstudiantePresencial(
                "Juana Maria Rodriguez Camarillo",
                "103896",
                43,
                "A-201",
                "Matutino");

        // ===============================
        // Estudiante en linea
        // ===============================
        EstudianteEnLinea estudiante2 =
        new EstudianteEnLinea(
                "Juana Maria Rodriguez Camarillo",
                "103896",
                43,
                "Moodle",
                "jmary.rdzc@gmail.com");

        System.out.println("==========================================");
        System.out.println("   SISTEMA DE GESTION DE ESTUDIANTES");
        System.out.println("==========================================");

        System.out.println("\n----- ESTUDIANTE PRESENCIAL -----");

        estudiante1.mostrarDatos();
        estudiante1.verificarMayoriaEdad();
        estudiante1.mostrarUbicacion();

        System.out.println("\n------------------------------------------");

        System.out.println("\n----- ESTUDIANTE EN LINEA -----");

        estudiante2.mostrarDatos();
        estudiante2.verificarMayoriaEdad();
        estudiante2.mostrarPlataforma();

        System.out.println("\n==========================================");
        System.out.println("Programa finalizado correctamente.");
        System.out.println("==========================================");

    }

}
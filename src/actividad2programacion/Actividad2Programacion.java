package actividad2programacion;

//=====================================================
// Clase Estudiante
// Representa la información de un estudiante
//=====================================================
class Estudiante {

    String nombre;
    String matricula;
    int edad;

    // Constructor
    public Estudiante(String nombre, String matricula, int edad) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.edad = edad;
    }

    // Método para mostrar los datos del estudiante
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Edad: " + edad);
    }
}

//=====================================================
// Clase Materia
// Guarda información de una materia y calcula promedio
//=====================================================
class Materia {

    String nombreMateria;
    double parcial1;
    double parcial2;
    double parcial3;

    // Constructor
    public Materia(String nombreMateria, double parcial1, double parcial2, double parcial3) {
        this.nombreMateria = nombreMateria;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.parcial3 = parcial3;
    }

    // Método para calcular promedio
    public double calcularPromedio() {
        return (parcial1 + parcial2 + parcial3) / 3;
    }

    // Método para saber si aprobó
    public String obtenerEstado() {
        if (calcularPromedio() >= 70) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    // Método para mostrar resultados
    public void mostrarResultados() {
        System.out.println("Materia: " + nombreMateria);
        System.out.println("Parcial 1: " + parcial1);
        System.out.println("Parcial 2: " + parcial2);
        System.out.println("Parcial 3: " + parcial3);
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("Estado: " + obtenerEstado());
    }
}

//=====================================================
// Clase principal
//=====================================================
public class Actividad2Programacion {

    public static void main(String[] args) {

        // Instanciación de objetos

        Estudiante estudiante1 =
                new Estudiante("Juana María Rodríguez Camarillo", "IDS001", 20);

        Materia poo =
                new Materia("Programación Orientada a Objetos", 90, 85, 95);

        Estudiante estudiante2 =
                new Estudiante("Wallace Balder Fraga Rodríguez", "IDS002", 21);

        Materia calculo =
                new Materia("Cálculo Integral", 80, 88, 92);

        System.out.println("==============================================");
        System.out.println(" SISTEMA DE GESTIÓN DE ESTUDIANTES");
        System.out.println("==============================================");

        System.out.println("\n----- ESTUDIANTE 1 -----");
        estudiante1.mostrarDatos();
        poo.mostrarResultados();

        System.out.println("\n--------------------------------------");

        System.out.println("\n----- ESTUDIANTE 2 -----");
        estudiante2.mostrarDatos();
        calculo.mostrarResultados();

        System.out.println("\n==============================================");
        System.out.println("Programa finalizado correctamente.");
        System.out.println("==============================================");

    }

}
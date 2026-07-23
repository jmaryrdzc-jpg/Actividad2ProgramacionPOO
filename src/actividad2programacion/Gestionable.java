package actividad2programacion;

/**
 * Interfaz que define las operaciones básicas
 * para cualquier producto del inventario.
 */
public interface Gestionable {

    void mostrarInformacion();

    double calcularValorInventario();

    void verificarDisponibilidad();

}
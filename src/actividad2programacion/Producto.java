package actividad2programacion;

/**
 * Clase abstracta que representa un producto general.
 * Contiene los atributos y métodos comunes para todos
 * los tipos de productos del inventario.
 */
public abstract class Producto implements Gestionable {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    @Override
    public void verificarDisponibilidad() {
        if (cantidad > 0) {
            System.out.println("Estado: Producto disponible");
        } else {
            System.out.println("Estado: Producto agotado");
        }
    }

    /**
     * Método abstracto que cada subclase implementará
     * de acuerdo con su tipo de producto.
     */
    public abstract void mostrarTipoProducto();
}

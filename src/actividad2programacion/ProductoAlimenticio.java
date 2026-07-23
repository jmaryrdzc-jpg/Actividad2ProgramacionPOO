package actividad2programacion;

/**
 * Clase derivada que representa un producto alimenticio.
 * Hereda los atributos y métodos de la clase Producto.
 */
public class ProductoAlimenticio extends Producto {

    private String fechaCaducidad;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(
            String codigo,
            String nombre,
            double precio,
            int cantidad,
            String fechaCaducidad,
            boolean requiereRefrigeracion) {

        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Requiere refrigeracion: " +
                (requiereRefrigeracion ? "Si" : "No"));
    }

    @Override
    public void mostrarTipoProducto() {
        System.out.println("Tipo: Producto alimenticio");
    }
}

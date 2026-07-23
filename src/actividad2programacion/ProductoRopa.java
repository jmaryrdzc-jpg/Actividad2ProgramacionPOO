package actividad2programacion;

/**
 * Clase derivada que representa un producto de ropa.
 * Hereda los atributos y métodos de la clase Producto.
 */
public class ProductoRopa extends Producto {

    private String talla;
    private String material;

    public ProductoRopa(
            String codigo,
            String nombre,
            double precio,
            int cantidad,
            String talla,
            String material) {

        super(codigo, nombre, precio, cantidad);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
    }

    @Override
    public void mostrarTipoProducto() {
        System.out.println("Tipo: Producto de ropa");
    }
}

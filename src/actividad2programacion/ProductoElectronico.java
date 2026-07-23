package actividad2programacion;

/**
 * Clase derivada que representa un producto electrónico.
 * Hereda los atributos y métodos de la clase Producto.
 */
public class ProductoElectronico extends Producto {

    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(
            String codigo,
            String nombre,
            double precio,
            int cantidad,
            String marca,
            int garantiaMeses) {

        super(codigo, nombre, precio, cantidad);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Marca: " + marca);
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }

    @Override
    public void mostrarTipoProducto() {
        System.out.println("Tipo: Producto electronico");
    }
}
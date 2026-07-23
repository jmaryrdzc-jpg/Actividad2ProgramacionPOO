package actividad2programacion;

import java.util.ArrayList;

/**
 * Clase principal del Sistema de Gestión de Inventarios.
 * En esta clase se demuestra el uso del polimorfismo
 * utilizando diferentes tipos de productos.
 *
 * Alumna: Juana María Rodríguez Camarillo
 */
public class SistemaInventarios {

    public static void main(String[] args) {

        // Lista donde se almacenan distintos tipos de productos
        ArrayList<Producto> inventario = new ArrayList<>();

        inventario.add(new ProductoElectronico(
                "E001",
                "Laptop Lenovo",
                14500,
                5,
                "Lenovo",
                24));

        inventario.add(new ProductoAlimenticio(
                "A001",
                "Leche Entera",
                32.50,
                20,
                "15/08/2026",
                true));

        inventario.add(new ProductoRopa(
                "R001",
                "Playera",
                249.90,
                12,
                "M",
                "Algodon"));

        System.out.println("==============================================");
        System.out.println(" SISTEMA DE GESTION DE INVENTARIOS");
        System.out.println(" Alumna: Juana Maria Rodriguez Camarillo");
        System.out.println("==============================================");

        double totalInventario = 0;

        // Demostración del polimorfismo
        for (Producto producto : inventario) {

            producto.mostrarTipoProducto();
            producto.mostrarInformacion();
            producto.verificarDisponibilidad();

            double valor = producto.calcularValorInventario();
            totalInventario += valor;

            System.out.printf("Valor del inventario: $%.2f%n", valor);
            System.out.println("----------------------------------------------");
        }

        System.out.printf("VALOR TOTAL DEL INVENTARIO: $%.2f%n", totalInventario);
    }
}

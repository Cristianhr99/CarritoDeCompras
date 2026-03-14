/**
 * Programa principal para probar el carrito de compras.
 */
public class Main {

    /**
     * Método principal que ejecuta el programa.
     * Crea un carrito de compras, agrega items y muestra el detalle.
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        try {

            CarritoDeCompras carrito = new CarritoDeCompras();

            Item camiseta = new Item("Camiseta", 20.99);
            Item pantalones = new Item("Pantalones", 34.99);

            carrito.agregarItem(camiseta, 2);
            carrito.agregarItem(pantalones, 1);

            carrito.imprimirDetalle();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

    }
}
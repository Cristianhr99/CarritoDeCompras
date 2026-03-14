import java.util.HashMap;
import java.util.Map;

/**
 * Representa un carrito de compras.
 */
public class CarritoDeCompras {

    public static final String MONEDA = "€";
    public static final String CABECERA = "Detalles del carrito de compras:";

    // Item -> cantidad
    private Map<Item, Integer> items;

    /**
     * Constructor del carrito de compras.
     * Inicializa el mapa de items.
     */
    public CarritoDeCompras() {
        items = new HashMap<>();
    }

    /**
     * Agrega un item al carrito.
     */
    public void agregarItem(Item item, int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        items.put(item, items.getOrDefault(item, 0) + cantidad);
    }

    /**
     * Elimina un item del carrito.
     */
    public void removerItem(Item item) {

        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("El item no existe en el carrito");
        }

        items.remove(item);
    }

    /**
     * Calcula el total del carrito.
     */
    public double calcularTotal() {

        double total = 0;

        for (Map.Entry<Item, Integer> entry : items.entrySet()) {

            Item item = entry.getKey();
            int cantidad = entry.getValue();

            total += item.getPrecio() * cantidad;
        }

        return total;
    }

    /**
     * Lista los items del carrito.
     */
    public void listarItems() {

        for (Map.Entry<Item, Integer> entry : items.entrySet()) {

            Item item = entry.getKey();
            int cantidad = entry.getValue();

            System.out.println(item + " | Cantidad: " + cantidad);
        }
    }

    /**
     * Imprime el detalle completo del carrito.
     */
    public void imprimirDetalle() {

        System.out.println(CABECERA);

        listarItems();

        System.out.println("Total: " + MONEDA + calcularTotal());
    }
}
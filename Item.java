/**
 * Representa un producto que puede añadirse al carrito de compras.
 */
public class Item {

    public static final double PRECIO_MIN = 0.0;
    public static final double PRECIO_MAX = 10000.0;

    private String nombre;
    private double precio;

    /**
     * Constructor de Item.
     * @param nombre nombre del producto
     * @param precio precio del producto
     */
    public Item(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio);
    }

    /**
     * Obtiene el nombre del item.
     * @return el nombre del item
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del item.
     * @param nombre el nuevo nombre del item
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio del item.
     * @return el precio del item
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio validando que esté dentro del rango permitido.
     */
    public void setPrecio(double precio) {

        if (precio < PRECIO_MIN) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (precio > PRECIO_MAX) {
            throw new IllegalArgumentException("El precio es demasiado alto");
        }

        this.precio = precio;
    }

    /**
     * Devuelve una representación del item.
     */
    @Override
    public String toString() {
        return nombre + " - €" + precio;
    }
}
package composite.componente;

/**
 * Componente. Interfaz común para hojas y compuestos: el cliente ejecuta
 * las mismas operaciones sin importar si es un producto o una caja.
 */
public interface ComponentePedido {
    String getNombre();

    double obtenerPrecio();

    double obtenerPesoKg();

    void mostrar(int nivel);
}

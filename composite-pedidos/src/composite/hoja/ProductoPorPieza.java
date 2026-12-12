package composite.hoja;

import composite.componente.ComponentePedido;

/** Hoja: producto que se vende por pieza (lechugas, mangos, etc.). */
public class ProductoPorPieza implements ComponentePedido {
    private final String nombre;
    private final int piezas;
    private final double precioPorPieza;
    private final double pesoPorPiezaKg;

    public ProductoPorPieza(String nombre, int piezas, double precioPorPieza, double pesoPorPiezaKg) {
        this.nombre = nombre;
        this.piezas = piezas;
        this.precioPorPieza = precioPorPieza;
        this.pesoPorPiezaKg = pesoPorPiezaKg;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double obtenerPrecio() {
        return piezas * precioPorPieza;
    }

    @Override
    public double obtenerPesoKg() {
        return piezas * pesoPorPiezaKg;
    }

    @Override
    public void mostrar(int nivel) {
        System.out.println("  ".repeat(nivel) + "- " + nombre + ": " + piezas + " pzas x $"
                + String.format("%.2f", precioPorPieza) + " = $" + String.format("%.2f", obtenerPrecio()));
    }
}

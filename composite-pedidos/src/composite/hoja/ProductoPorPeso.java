package composite.hoja;

import composite.componente.ComponentePedido;

/** Hoja: producto que se vende por kilogramo (frutas y verduras a granel). */
public class ProductoPorPeso implements ComponentePedido {
    private final String nombre;
    private final double kilogramos;
    private final double precioPorKilo;

    public ProductoPorPeso(String nombre, double kilogramos, double precioPorKilo) {
        this.nombre = nombre;
        this.kilogramos = kilogramos;
        this.precioPorKilo = precioPorKilo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double obtenerPrecio() {
        return kilogramos * precioPorKilo;
    }

    @Override
    public double obtenerPesoKg() {
        return kilogramos;
    }

    @Override
    public void mostrar(int nivel) {
        System.out.println("  ".repeat(nivel) + "- " + nombre + ": " + kilogramos + " kg x $"
                + String.format("%.2f", precioPorKilo) + "/kg = $" + String.format("%.2f", obtenerPrecio()));
    }
}

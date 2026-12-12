package composite.compuesto;

import composite.componente.ComponentePedido;

import java.util.ArrayList;
import java.util.List;

/**
 * Compuesto. Contiene componentes (productos u otras cajas) y ejecuta cada
 * operación recorriéndolos de forma recursiva. Además aporta su propio costo
 * de empaque y su tara (peso de la caja vacía).
 */
public class Caja implements ComponentePedido {
    private final String nombre;
    private final double costoEmpaque;
    private final double taraKg;
    private final List<ComponentePedido> hijos = new ArrayList<>();

    public Caja(String nombre, double costoEmpaque, double taraKg) {
        this.nombre = nombre;
        this.costoEmpaque = costoEmpaque;
        this.taraKg = taraKg;
    }

    public void agregar(ComponentePedido componente) {
        if (componente == this) {
            throw new IllegalArgumentException("Una caja no puede contenerse a sí misma");
        }
        hijos.add(componente);
    }

    public void quitar(ComponentePedido componente) {
        hijos.remove(componente);
    }

    public int getCantidadHijos() {
        return hijos.size();
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double obtenerPrecio() {
        double total = costoEmpaque;
        for (ComponentePedido hijo : hijos) {
            total += hijo.obtenerPrecio();
        }
        return total;
    }

    @Override
    public double obtenerPesoKg() {
        double total = taraKg;
        for (ComponentePedido hijo : hijos) {
            total += hijo.obtenerPesoKg();
        }
        return total;
    }

    @Override
    public void mostrar(int nivel) {
        System.out.println("  ".repeat(nivel) + "[" + nombre + "] empaque $"
                + String.format("%.2f", costoEmpaque) + ", tara " + taraKg + " kg");
        for (ComponentePedido hijo : hijos) {
            hijo.mostrar(nivel + 1);
        }
    }
}

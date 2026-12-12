package composite.app;

import composite.componente.ComponentePedido;
import composite.compuesto.Caja;
import composite.hoja.ProductoPorPeso;
import composite.hoja.ProductoPorPieza;

/** Cliente: ejecuta las mismas operaciones sobre una hoja y sobre estructuras compuestas. */
public class Principal {

    public static void main(String[] args) {
        ComponentePedido manzanas = new ProductoPorPeso("Manzana", 10, 32.50);
        ComponentePedido tomates = new ProductoPorPeso("Tomate", 5.5, 18.00);
        ComponentePedido lechugas = new ProductoPorPieza("Lechuga", 6, 14.50, 0.4);
        ComponentePedido mangos = new ProductoPorPieza("Mango", 12, 9.00, 0.35);
        ComponentePedido limones = new ProductoPorPeso("Limón", 2, 22.00);

        Caja cajaVerduras = new Caja("Caja de verduras", 12.00, 0.8);
        cajaVerduras.agregar(tomates);
        cajaVerduras.agregar(lechugas);

        Caja bolsaLimones = new Caja("Bolsa de limones", 2.50, 0.1);
        bolsaLimones.agregar(limones);

        Caja cajaTropical = new Caja("Caja tropical", 8.00, 0.6);
        cajaTropical.agregar(mangos);
        cajaTropical.agregar(bolsaLimones); // caja dentro de otra caja

        Caja pedido = new Caja("Pedido de la tienda", 5.00, 0.5);
        pedido.agregar(manzanas);
        pedido.agregar(cajaVerduras);
        pedido.agregar(cajaTropical);

        System.out.println("=== Estructura completa del pedido ===");
        pedido.mostrar(0);

        System.out.println("\n=== La MISMA operación sobre una hoja y sobre compuestos ===");
        resumir(manzanas);
        resumir(cajaVerduras);
        resumir(cajaTropical);
        resumir(pedido);

        System.out.println("\n=== Quitar la caja de verduras del pedido ===");
        pedido.quitar(cajaVerduras);
        resumir(pedido);

        System.out.println("\n=== Una caja no puede contenerse a sí misma ===");
        try {
            pedido.agregar(pedido);
        } catch (IllegalArgumentException e) {
            System.out.println("   Error controlado: " + e.getMessage());
        }
    }

    private static void resumir(ComponentePedido componente) {
        System.out.println(componente.getNombre() + " -> precio $"
                + String.format("%.2f", componente.obtenerPrecio())
                + ", peso " + String.format("%.2f", componente.obtenerPesoKg()) + " kg");
    }
}

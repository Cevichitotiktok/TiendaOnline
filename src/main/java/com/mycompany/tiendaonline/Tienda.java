package com.mycompany.tiendaonline;

import java.util.ArrayList;

public class Tienda {

    private ArrayList<Producto> productos = new ArrayList<>();
    private ArrayList<Venta> ventas = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void listarProductos() {
        System.out.println("=== Lista de Productos ===");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public void comprar(String nombreProducto, int cantidad) {

        for (Producto p : productos) {

            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {

                if (p.getStock() < cantidad) {
                    System.out.println("❌ Error: Stock insuficiente.");
                    return;
                }

                // Reducir stock
                p.disminuirStock(cantidad);

                // Registrar venta
                Venta v = new Venta(p, cantidad);
                ventas.add(v);

                System.out.println("✅ Compra realizada: " + v);
                return;
            }
        }

        System.out.println("❌ Producto no encontrado.");
    }

    public void listarVentas() {
        System.out.println("=== Ventas realizadas ===");
        for (Venta v : ventas) {
            System.out.println(v);
        }
    }
}

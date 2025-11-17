package com.mycompany.tiendaonline;

public class Venta {
    private Producto producto;
    private int cantidad;
    private double total;

    public Venta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = producto.getPrecio() * cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Venta: " + producto.getNombre() + " x" + cantidad + " = S/" + total;
    }
}

package com.mycompany.tiendaonline;

public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void disminuirStock(int cantidad) {
        this.stock -= cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - S/" + precio + " | Stock: " + stock;
    }
}

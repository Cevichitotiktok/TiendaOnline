package com.mycompany.tiendaonline;

public class TiendaOnline {

    public static void main(String[] args) {

        Tienda miTienda = new Tienda();

        // Agregando productos
        miTienda.agregarProducto(new Producto("Laptop", 2500.00, 5));
        miTienda.agregarProducto(new Producto("Mouse", 50.00, 20));
        miTienda.agregarProducto(new Producto("Teclado", 120.00, 15));

        // Mostrar productos
        miTienda.listarProductos();

        System.out.println();

        // Compras
        miTienda.comprar("Laptop", 1);
        miTienda.comprar("Mouse", 3);
        miTienda.comprar("Laptop", 10); // stock insuficiente

        System.out.println();

        // Mostrar ventas
        miTienda.listarVentas();
    }
}

package com.tecnomarket.inventario;

import com.tecnomarket.model.producto.Producto;

public interface GestorInventario {
    void ajustarStock(Producto p, int delta);
    int stock(Producto p);
    default boolean hayStock(Producto p, int cantidad){ return stock(p) >= cantidad; }
}
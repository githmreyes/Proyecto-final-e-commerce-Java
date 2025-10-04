package com.tecnomarket.inventario;

import java.util.HashMap;
import java.util.Map;
import com.tecnomarket.model.producto.Producto;

public class GestorInventarioSimple implements GestorInventario {
    private final Map<String, Integer> mapa = new HashMap<>();
    @Override public void ajustarStock(Producto p, int delta) { mapa.put(p.getId(), stock(p) + delta); }
    @Override public int stock(Producto p) { return mapa.getOrDefault(p.getId(), p.getStock()); }
}
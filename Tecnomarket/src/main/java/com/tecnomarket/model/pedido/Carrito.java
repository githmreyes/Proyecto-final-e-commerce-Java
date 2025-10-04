package com.tecnomarket.model.pedido;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.tecnomarket.model.producto.Producto;

public class Carrito {
    private final List<LineaCarrito> items = new ArrayList<>();

    public void agregarProducto(Producto p){ agregarProducto(p, 1); }

    public void agregarProducto(String nombre, java.math.BigDecimal precio){
        Producto p = new Producto("TMP-" + nombre.hashCode(), nombre, "", precio, Integer.MAX_VALUE) {
            @Override public String mostrarDetalle(){ return "Producto temporal: " + getNombre(); }
        };
        agregarProducto(p, 1);
    }

    public void agregarProducto(Producto p, int cantidad){
        if(p == null) throw new IllegalArgumentException("producto requerido");
        Optional<LineaCarrito> existente = items.stream()
            .filter(l -> l.getProducto().equals(p)).findFirst();
        if(existente.isPresent()){
            existente.get().setCantidad(existente.get().getCantidad() + cantidad);
        } else {
            items.add(new LineaCarrito(p, cantidad));
        }
    }
    public boolean removerProducto(String productoId){
        return items.removeIf(l -> l.getProducto().getId().equals(productoId));
    }
    public BigDecimal total(){
        return items.stream().map(LineaCarrito::subtotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public List<LineaCarrito> getItems(){ return java.util.List.copyOf(items); }
}
package com.tecnomarket.model.pedido;

import java.math.BigDecimal;
import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.core.Validaciones;

public class LineaCarrito {
    private final Producto producto;
    private int cantidad;

    public LineaCarrito(Producto producto, int cantidad){
        if(producto == null) throw new IllegalArgumentException("producto requerido");
        this.producto = producto;
        setCantidad(cantidad);
    }

    public Producto getProducto(){ return producto; }
    public int getCantidad(){ return cantidad; }
    public void setCantidad(int cantidad){ this.cantidad = Validaciones.reqNoNegativo(cantidad, "cantidad"); }

    public BigDecimal subtotal(){
        return producto.getPrecio().multiply(java.math.BigDecimal.valueOf(cantidad));
    }
}
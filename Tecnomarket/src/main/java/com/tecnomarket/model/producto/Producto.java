package com.tecnomarket.model.producto;

import java.math.BigDecimal;
import java.util.Objects;
import com.tecnomarket.core.Validaciones;

public abstract class Producto {
    private final String id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int stock;

    protected Producto(String id, String nombre, String descripcion, BigDecimal precio, int stock) {
        this.id = Validaciones.reqNoVacio(id, "id");
        setNombre(nombre);
        setDescripcion(descripcion);
        setPrecio(precio);
        setStock(stock);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setNombre(String nombre) { this.nombre = Validaciones.reqNoVacio(nombre, "nombre"); }
    public void setDescripcion(String descripcion) { this.descripcion = (descripcion == null ? "" : descripcion.trim()); }
    public void setPrecio(java.math.BigDecimal precio) { this.precio = Validaciones.reqMontoPositivo(precio, "precio"); }
    public void setStock(int stock) { this.stock = Validaciones.reqNoNegativo(stock, "stock"); }

    public abstract String mostrarDetalle();

    @Override public boolean equals(Object o){ return (o instanceof Producto p) && Objects.equals(id, p.id); }
    @Override public int hashCode(){ return Objects.hash(id); }
}
package com.tecnomarket.model.producto;

import java.math.BigDecimal;

public class ProductoDigital extends Producto {
    private String formato;
    private double tamanoMB;

    public ProductoDigital(String id, String nombre, String descripcion, BigDecimal precio, int stock,
                           String formato, double tamanoMB) {
        super(id, nombre, descripcion, precio, stock);
        setFormato(formato);
        setTamanoMB(tamanoMB);
    }
    public String getFormato(){ return formato; }
    public double getTamanoMB(){ return tamanoMB; }
    public void setFormato(String formato){ this.formato = (formato==null?"":formato.trim()); }
    public void setTamanoMB(double tamanoMB){
        if(tamanoMB < 0) throw new IllegalArgumentException("tamanoMB >= 0");
        this.tamanoMB = tamanoMB;
    }
    @Override public String mostrarDetalle(){
        return "Digital: %s (%s, %.2f MB)".formatted(getNombre(), formato, tamanoMB);
    }
}
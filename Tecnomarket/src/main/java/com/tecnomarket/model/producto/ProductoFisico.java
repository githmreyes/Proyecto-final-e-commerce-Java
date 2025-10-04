package com.tecnomarket.model.producto;

import java.math.BigDecimal;

public class ProductoFisico extends Producto {
    private double pesoKg;
    private String dimensiones;

    public ProductoFisico(String id, String nombre, String descripcion, BigDecimal precio, int stock,
                          double pesoKg, String dimensiones) {
        super(id, nombre, descripcion, precio, stock);
        setPesoKg(pesoKg);
        setDimensiones(dimensiones);
    }
    public double getPesoKg(){ return pesoKg; }
    public String getDimensiones(){ return dimensiones; }
    public void setPesoKg(double pesoKg){
        if(pesoKg < 0) throw new IllegalArgumentException("pesoKg >= 0");
        this.pesoKg = pesoKg;
    }
    public void setDimensiones(String dimensiones){
        this.dimensiones = (dimensiones == null ? "" : dimensiones.trim());
    }
    @Override public String mostrarDetalle(){
        return "Físico: %s (%.2f kg, %s)".formatted(getNombre(), pesoKg, dimensiones);
    }
}
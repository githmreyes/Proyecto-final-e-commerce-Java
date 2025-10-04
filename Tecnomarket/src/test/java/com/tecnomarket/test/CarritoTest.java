package com.tecnomarket.test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.tecnomarket.model.pedido.Carrito;
import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.patrones.FabricaEntidades;

@DisplayName("Pruebas de cálculo de total en Carrito")
class CarritoTest {

    private Producto prodFisico() {
        var f = new FabricaEntidades();
        Map<String, Object> d = new HashMap<>();
        d.put("id", "P-001");
        d.put("nombre", "Mouse Gamer");
        d.put("descripcion", "RGB");
        d.put("precio", new BigDecimal("25.40"));
        d.put("stock", 50);
        d.put("pesoKg", 0.2d);
        d.put("dimensiones", "10x5x3");
        return f.crearProducto("fisico", d);
    }

    private Producto prodDigital() {
        var f = new FabricaEntidades();
        Map<String, Object> d = new HashMap<>();
        d.put("id", "P-002");
        d.put("nombre", "Curso Java");
        d.put("descripcion", "POO");
        d.put("precio", new BigDecimal("93.40"));
        d.put("stock", 999999);
        d.put("formato", "MP4");
        d.put("tamanoMB", 1200.0d);
        return f.crearProducto("digital", d);
    }

    @Test
    @DisplayName("Suma de subtotales debe ser correcta")
    void totalCarrito_ok() {
        Carrito c = new Carrito();
        c.agregarProducto(prodFisico(), 1);   // 25.40
        c.agregarProducto(prodDigital(), 1);  // 93.40
        assertEquals(new BigDecimal("118.80"), c.total());
    }
}

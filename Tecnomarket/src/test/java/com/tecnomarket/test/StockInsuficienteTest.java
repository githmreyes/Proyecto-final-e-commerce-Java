package com.tecnomarket.test;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.Test;

import com.tecnomarket.app.ServicioCheckout;
import com.tecnomarket.core.InventarioInsuficienteException;
import com.tecnomarket.inventario.GestorInventarioSimple;
import com.tecnomarket.model.pedido.*;
import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.model.usuario.Cliente;
import com.tecnomarket.patrones.FabricaEntidades;

public class StockInsuficienteTest {

    @Test
    void debeFallarSiNoHayStock() {
        var fabrica = new FabricaEntidades();
        Producto p = fabrica.crearProducto("fisico", Map.of(
            "id","PX","nombre","Producto X","descripcion","",
            "precio", new BigDecimal("10.00"), "stock", 0,
            "pesoKg",0.1d,"dimensiones","10x10x10"
        ));
        var cliente = (Cliente) fabrica.crearUsuario("cliente", Map.of(
            "id","C1","nombre","Cliente","email","c@c.com","password","123"
        ));

        Carrito c = new Carrito(); c.agregarProducto(p, 2);
        Pedido pedido = new Pedido("O-1", cliente);
        c.getItems().forEach(pedido::registrarLinea);

        var inv = new GestorInventarioSimple();
        var checkout = new ServicioCheckout(inv);

        assertThrows(InventarioInsuficienteException.class, () -> 
            checkout.procesar(pedido, pp -> {})
        );
    }
}
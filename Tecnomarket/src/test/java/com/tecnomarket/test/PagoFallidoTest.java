package com.tecnomarket.test;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.Test;

import com.tecnomarket.app.ServicioCheckout;
import com.tecnomarket.core.PagoFallidoException;
import com.tecnomarket.inventario.GestorInventarioSimple;
import com.tecnomarket.model.pedido.*;
import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.model.usuario.Cliente;
import com.tecnomarket.pago.PagoTarjetaCredito;
import com.tecnomarket.patrones.FabricaEntidades;

public class PagoFallidoTest {
    @Test
    void debeLanzarPagoFallido() {
        var fabrica = new FabricaEntidades();
        Producto p = fabrica.crearProducto("fisico", Map.of(
            "id","PX","nombre","Producto X","descripcion","",
            "precio", new BigDecimal("10.00"), "stock", 10,
            "pesoKg",0.1d,"dimensiones","10x10x10"
        ));
        var cliente = (Cliente) fabrica.crearUsuario("cliente", Map.of(
            "id","C1","nombre","Cliente","email","c@c.com","password","123"
        ));

        Carrito c = new Carrito(); c.agregarProducto(p, 1);
        Pedido pedido = new Pedido("O-1", cliente);
        c.getItems().forEach(pedido::registrarLinea);

        var inv = new GestorInventarioSimple();
        inv.ajustarStock(p, 10);

        var checkout = new ServicioCheckout(inv);
        assertThrows(PagoFallidoException.class, () ->
            checkout.procesar(pedido, new PagoTarjetaCredito(true))
        );
        assertEquals(EstadoPedido.PENDIENTE, pedido.getEstado());
    }
}
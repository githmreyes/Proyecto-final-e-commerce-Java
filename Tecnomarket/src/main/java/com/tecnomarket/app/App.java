package com.tecnomarket.app;

import java.math.BigDecimal;
import java.util.Map;

import com.tecnomarket.core.InventarioInsuficienteException;
import com.tecnomarket.core.NegocioException;
import com.tecnomarket.core.PagoFallidoException;
import com.tecnomarket.core.TransicionEstadoInvalidaException;
import com.tecnomarket.inventario.GestorInventario;
import com.tecnomarket.inventario.GestorInventarioSimple;
import com.tecnomarket.model.pedido.*;
import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.model.usuario.Cliente;
import com.tecnomarket.pago.MetodoPago;
import com.tecnomarket.pago.PagoPayPal;
import com.tecnomarket.pago.PagoTarjetaCredito;
import com.tecnomarket.patrones.*;

public class App {

    public static void main(String[] args) {
        System.out.println("===== TECNOMARKET - SUITE DE PRUEBAS =====\n");

        // Singleton de configuración (demostración)
        ConfiguracionSistema.getInstancia().setProp("moneda", "USD");

        // Fábrica para crear entidades
        var fabrica = new FabricaEntidades();

        // Productos de prueba
        Producto mouse = fabrica.crearProducto("fisico", Map.of(
                "id","P-001","nombre","Mouse Gamer","descripcion","RGB 16000 DPI",
                "precio", new BigDecimal("29.90"), "stock", 10,
                "pesoKg",0.20d,"dimensiones","12x6x4 cm"
        ));
        Producto curso = fabrica.crearProducto("digital", Map.of(
                "id","P-002","nombre","Curso Java","descripcion","OOP de 0 a Pro",
                "precio", new BigDecimal("88.90"), "stock", 1000000,
                "formato","MP4","tamanoMB",1200.0d
        ));

        // Cliente
        Cliente ana = (Cliente) fabrica.crearUsuario("cliente", Map.of(
                "id","U-001","nombre","Ana Pérez","email","ana@correo.com","password","secreto"
        ));

        // Inventario
        GestorInventario inventario = new GestorInventarioSimple();
        ((GestorInventarioSimple)inventario).ajustarStock(mouse, 20); // más stock para pruebas

        // Observadores
        var emailObs = new NotificadorEmail();
        var invObs   = new ObservadorInventario(inventario);

        // ====== ESCENARIO 1: Checkout exitoso ======
        System.out.println(">> ESCENARIO 1: Checkout exitoso");
        try {
            Carrito carrito = new Carrito();
            carrito.agregarProducto(mouse, 1);
            carrito.agregarProducto(curso, 1);

            Pedido pedido = new Pedido("O-1001", ana);
            carrito.getItems().forEach(pedido::registrarLinea);

            pedido.suscribir(emailObs);
            pedido.suscribir(invObs);

            MetodoPago pago = new PagoTarjetaCredito(false); // autorizado
            ServicioCheckout checkout = new ServicioCheckout(inventario);
            checkout.procesar(pedido, pago);

            System.out.println("Total pedido: " + pedido.total());
            System.out.println("Estado final: " + pedido.getEstado());
            System.out.println("Stock mouse restante (estimado): " + ((GestorInventarioSimple)inventario).stock(mouse));
        } catch (NegocioException e) {
            System.out.println("ERROR no esperado en escenario 1: " + e.getMessage());
        }
        System.out.println();

        // ====== ESCENARIO 2: Transición inválida ======
        System.out.println(">> ESCENARIO 2: Transición inválida (PENDIENTE -> ENTREGADO)");
        try {
            Pedido pedido2 = new Pedido("O-1002", ana);
            pedido2.suscribir(emailObs);

            // Intentar pasar de PENDIENTE directamente a ENTREGADO (no permitido)
            pedido2.cambiarEstado(EstadoPedido.ENTREGADO);
            System.out.println("ERROR: no debió permitir esta transición.");
        } catch (TransicionEstadoInvalidaException e) {
            System.out.println("OK: se bloqueó transición inválida -> " + e.getMessage());
        }
        System.out.println();

        // ====== ESCENARIO 3: Pago fallido ======
        System.out.println(">> ESCENARIO 3: Pago fallido");
        try {
            Carrito carrito = new Carrito();
            carrito.agregarProducto(mouse, 1);

            Pedido pedido3 = new Pedido("O-1003", ana);
            carrito.getItems().forEach(pedido3::registrarLinea);

            pedido3.suscribir(emailObs);

            MetodoPago pagoFalla = new PagoTarjetaCredito(true); // forzar fallo
            ServicioCheckout checkout = new ServicioCheckout(inventario);
            checkout.procesar(pedido3, pagoFalla);

            System.out.println("ERROR: pago debía fallar y no falló.");
        } catch (PagoFallidoException e) {
            System.out.println("OK: pago rechazado -> " + e.getMessage());
        } catch (NegocioException e) { // por si se modela como checked
            System.out.println("OK (NegocioException): " + e.getMessage());
        }
        System.out.println();

        // ====== ESCENARIO 4: Stock insuficiente ======
        System.out.println(">> ESCENARIO 4: Stock insuficiente");
        try {
            // Dejamos sin stock el mouse para forzar error
            // (Si tu GestorInventarioSimple usa el stock inicial del producto,
            //  asegúrate de no sumar stock aquí)
            Carrito carrito = new Carrito();
            carrito.agregarProducto(mouse, 9999); // exagerado a propósito

            Pedido pedido4 = new Pedido("O-1004", ana);
            carrito.getItems().forEach(pedido4::registrarLinea);
            pedido4.suscribir(emailObs);
            pedido4.suscribir(invObs);

            MetodoPago paypal = new PagoPayPal();
            ServicioCheckout checkout = new ServicioCheckout(inventario);
            checkout.procesar(pedido4, paypal);

            System.out.println("ERROR: no debió procesar con stock insuficiente.");
        } catch (InventarioInsuficienteException e) {
            System.out.println("OK: inventario insuficiente -> " + e.getMessage());
        } catch (NegocioException e) {
            System.out.println("OK (NegocioException): " + e.getMessage());
        }
        System.out.println();

        System.out.println("===== FIN SUITE DE PRUEBAS =====");
    }
}

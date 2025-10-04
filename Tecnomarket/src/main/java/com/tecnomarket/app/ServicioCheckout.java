package com.tecnomarket.app;

import com.tecnomarket.core.InventarioInsuficienteException;
import com.tecnomarket.core.NegocioException;
import com.tecnomarket.core.PagoFallidoException;
import com.tecnomarket.inventario.GestorInventario;
import com.tecnomarket.model.pedido.*;
import com.tecnomarket.pago.MetodoPago;

public class ServicioCheckout {

    private final GestorInventario inventario;

    public ServicioCheckout(GestorInventario inventario){
        this.inventario = inventario;
    }

    public void procesar(Pedido pedido, MetodoPago metodoPago) throws NegocioException {
        validarStock(pedido);
        try {
            metodoPago.pagar(pedido);
        } catch (PagoFallidoException e) {
            throw e;
        } catch (Exception e) {
            throw new PagoFallidoException("Fallo inesperado en pasarela de pago.", e);
        }
        pedido.cambiarEstado(EstadoPedido.PAGADO);
    }

    private void validarStock(Pedido pedido) throws InventarioInsuficienteException {
        for(LineaCarrito l : pedido.getLineas()){
            if(!inventario.hayStock(l.getProducto(), l.getCantidad())){
                throw new InventarioInsuficienteException(
                    "Sin stock para producto "+ l.getProducto().getId() +
                    " requerido=" + l.getCantidad() + " disponible=" + inventario.stock(l.getProducto())
                );
            }
        }
    }
}
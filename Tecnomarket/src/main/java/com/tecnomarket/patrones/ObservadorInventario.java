package com.tecnomarket.patrones;

import com.tecnomarket.inventario.GestorInventario;
import com.tecnomarket.model.pedido.EstadoPedido;
import com.tecnomarket.model.pedido.LineaCarrito;
import com.tecnomarket.model.pedido.Pedido;

public class ObservadorInventario implements ObservadorPedido {
    private final GestorInventario inventario;
    public ObservadorInventario(GestorInventario inventario){ this.inventario = inventario; }
    @Override
    public void actualizar(Pedido pedido, EstadoPedido anterior, EstadoPedido nuevo) {
        if(nuevo == EstadoPedido.PAGADO){
            for(LineaCarrito l : pedido.getLineas()){
                inventario.ajustarStock(l.getProducto(), -l.getCantidad());
            }
        }
    }
}
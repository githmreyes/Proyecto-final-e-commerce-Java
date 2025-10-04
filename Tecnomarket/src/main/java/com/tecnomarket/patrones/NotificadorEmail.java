package com.tecnomarket.patrones;

import com.tecnomarket.model.pedido.EstadoPedido;
import com.tecnomarket.model.pedido.Pedido;

public class NotificadorEmail implements ObservadorPedido {
    @Override
    public void actualizar(Pedido pedido, EstadoPedido anterior, EstadoPedido nuevo) {
        System.out.printf("[EMAIL] Pedido %s cambió de %s a %s%n",
                pedido.getId(), anterior, nuevo);
    }
}
package com.tecnomarket.patrones;

import com.tecnomarket.model.pedido.EstadoPedido;
import com.tecnomarket.model.pedido.Pedido;

public interface ObservadorPedido {
    void actualizar(Pedido pedido, EstadoPedido anterior, EstadoPedido nuevo);
}
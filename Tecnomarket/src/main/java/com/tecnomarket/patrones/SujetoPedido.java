package com.tecnomarket.patrones;

import com.tecnomarket.model.pedido.EstadoPedido;

public interface SujetoPedido {
    void suscribir(ObservadorPedido o);
    void desuscribir(ObservadorPedido o);
    void notificar(EstadoPedido anterior, EstadoPedido nuevo);
}
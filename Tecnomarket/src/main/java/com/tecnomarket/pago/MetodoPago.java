package com.tecnomarket.pago;

import com.tecnomarket.core.NegocioException;
import com.tecnomarket.model.pedido.Pedido;

public interface MetodoPago {
    void pagar(Pedido pedido) throws NegocioException;
}
package com.tecnomarket.pago;

import java.math.BigDecimal;
import com.tecnomarket.core.NegocioException;
import com.tecnomarket.core.PagoFallidoException;
import com.tecnomarket.model.pedido.Pedido;

public class PagoPayPal implements MetodoPago {
    @Override
    public void pagar(Pedido pedido) throws NegocioException {
        BigDecimal total = pedido.total();
        if(total.compareTo(BigDecimal.ZERO) <= 0){
            throw new PagoFallidoException("Total inválido para PayPal.");
        }
    }
}
package com.tecnomarket.pago;

import java.math.BigDecimal;
import com.tecnomarket.core.NegocioException;
import com.tecnomarket.core.PagoFallidoException;
import com.tecnomarket.model.pedido.Pedido;

public class PagoTarjetaCredito implements MetodoPago {
    private final boolean forzarFallo;
    public PagoTarjetaCredito(){ this(false); }
    public PagoTarjetaCredito(boolean forzarFallo){ this.forzarFallo = forzarFallo; }

    @Override
    public void pagar(Pedido pedido) throws NegocioException {
        BigDecimal total = pedido.total();
        if(total.compareTo(BigDecimal.ZERO) <= 0){
            throw new PagoFallidoException("Total inválido para pago con tarjeta.");
        }
        if(forzarFallo){
            throw new PagoFallidoException("Autorización rechazada por el banco.");
        }
    }
}
package com.tecnomarket.model.pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

import com.tecnomarket.model.usuario.Cliente;
import com.tecnomarket.patrones.ObservadorPedido;
import com.tecnomarket.patrones.SujetoPedido;
import com.tecnomarket.core.TransicionEstadoInvalidaException;

public class Pedido implements SujetoPedido {
    private final String id;
    private final Cliente cliente;
    private final List<LineaCarrito> lineas = new ArrayList<>();
    private EstadoPedido estado = EstadoPedido.PENDIENTE;
    private final LocalDateTime fechaCreacion = LocalDateTime.now();

    private final List<ObservadorPedido> obs = new ArrayList<>();

    public Pedido(String id, Cliente cliente){
        if(id == null || id.isBlank()) throw new IllegalArgumentException("id requerido");
        if(cliente == null) throw new IllegalArgumentException("cliente requerido");
        this.id = id; this.cliente = cliente;
    }

    public void registrarLinea(LineaCarrito l){ if(l!=null) lineas.add(l); }
    public BigDecimal total(){
        return lineas.stream().map(LineaCarrito::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private static final Map<EstadoPedido, EnumSet<EstadoPedido>> TRANSICIONES = new EnumMap<>(EstadoPedido.class);
    static {
        TRANSICIONES.put(EstadoPedido.PENDIENTE, EnumSet.of(EstadoPedido.PAGADO, EstadoPedido.CANCELADO));
        TRANSICIONES.put(EstadoPedido.PAGADO, EnumSet.of(EstadoPedido.ENVIADO, EstadoPedido.CANCELADO));
        TRANSICIONES.put(EstadoPedido.ENVIADO, EnumSet.of(EstadoPedido.ENTREGADO));
        TRANSICIONES.put(EstadoPedido.ENTREGADO, EnumSet.noneOf(EstadoPedido.class));
        TRANSICIONES.put(EstadoPedido.CANCELADO, EnumSet.noneOf(EstadoPedido.class));
    }

    public void cambiarEstado(EstadoPedido nuevo) throws TransicionEstadoInvalidaException {
        if (!TRANSICIONES.getOrDefault(estado, EnumSet.noneOf(EstadoPedido.class)).contains(nuevo)) {
            throw new TransicionEstadoInvalidaException(
                "Transición no permitida: " + estado + " -> " + nuevo
            );
        }
        EstadoPedido anterior = this.estado;
        this.estado = nuevo;
        notificar(anterior, nuevo);
    }

    public String getId(){ return id; }
    public Cliente getCliente(){ return cliente; }
    public List<LineaCarrito> getLineas(){ return java.util.List.copyOf(lineas); }
    public EstadoPedido getEstado(){ return estado; }
    public LocalDateTime getFechaCreacion(){ return fechaCreacion; }

    @Override public void suscribir(ObservadorPedido o){ if(o!=null) obs.add(o); }
    @Override public void desuscribir(ObservadorPedido o){ obs.remove(o); }
    @Override public void notificar(EstadoPedido anterior, EstadoPedido nuevo){
        obs.forEach(o -> o.actualizar(this, anterior, nuevo));
    }
}
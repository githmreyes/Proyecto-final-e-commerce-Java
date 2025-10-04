package com.tecnomarket.model.usuario;

import java.util.LinkedHashSet;
import java.util.Set;

public class Cliente extends Usuario {
    private final Set<String> preferencias = new LinkedHashSet<>();
    public Cliente(String id, String nombre, String email, String password){
        super(id, nombre, email, password);
    }
    public Set<String> getPreferencias(){ return Set.copyOf(preferencias); }
    public void agregarPreferencia(String p){ if(p!=null && !p.isBlank()) preferencias.add(p.trim()); }
}
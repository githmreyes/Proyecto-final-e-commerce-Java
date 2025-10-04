package com.tecnomarket.model.usuario;

import java.util.LinkedHashSet;
import java.util.Set;

public class Administrador extends Usuario {
    private final Set<String> permisos = new LinkedHashSet<>();
    public Administrador(String id, String nombre, String email, String password){
        super(id, nombre, email, password);
    }
    public Set<String> getPermisos(){ return Set.copyOf(permisos); }
    public void agregarPermiso(String p){ if(p!=null && !p.isBlank()) permisos.add(p.trim()); }
}
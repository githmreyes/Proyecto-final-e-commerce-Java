package com.tecnomarket.model.usuario;

import com.tecnomarket.core.Validaciones;

public abstract class Usuario {
    private final String id;
    private String nombre;
    private String email;
    private String password;

    protected Usuario(String id, String nombre, String email, String password){
        this.id = Validaciones.reqNoVacio(id, "id");
        setNombre(nombre);
        setEmail(email);
        setPassword(password);
    }

    public String getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getEmail(){ return email; }
    public String getPassword(){ return password; } // <-- añadido

    public void setNombre(String nombre){ 
        this.nombre = Validaciones.reqNoVacio(nombre, "nombre"); 
    }

    public void setEmail(String email){ 
        this.email = Validaciones.emailValido(email); 
    }

    public void setPassword(String password){
        this.password = Validaciones.reqNoVacio(password, "password");
    }
}

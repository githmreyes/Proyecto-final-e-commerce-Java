package com.tecnomarket.patrones;

import java.math.BigDecimal;
import java.util.Map;

import com.tecnomarket.model.producto.Producto;
import com.tecnomarket.model.producto.ProductoDigital;
import com.tecnomarket.model.producto.ProductoFisico;
import com.tecnomarket.model.usuario.Administrador;
import com.tecnomarket.model.usuario.Cliente;
import com.tecnomarket.model.usuario.Usuario;

public class FabricaEntidades {

    public Producto crearProducto(String tipo, Map<String,Object> p){
        String id = (String)p.get("id");
        String nombre = (String)p.get("nombre");
        String desc = (String)p.getOrDefault("descripcion", "");
        BigDecimal precio = (BigDecimal)p.getOrDefault("precio", BigDecimal.ZERO);
        int stock = (int)p.getOrDefault("stock", 0);

        return switch (tipo.toLowerCase()) {
            case "fisico" -> new ProductoFisico(
                    id, nombre, desc, precio, stock,
                    (double)p.getOrDefault("pesoKg", 0d),
                    (String)p.getOrDefault("dimensiones", "")
            );
            case "digital" -> new ProductoDigital(
                    id, nombre, desc, precio, stock,
                    (String)p.getOrDefault("formato", "MP3"),
                    (double)p.getOrDefault("tamanoMB", 0d)
            );
            default -> throw new IllegalArgumentException("Tipo de producto no soportado: " + tipo);
        };
    }

    public Usuario crearUsuario(String tipo, Map<String,Object> u){
        String id = (String)u.get("id");
        String nombre = (String)u.get("nombre");
        String email = (String)u.get("email");
        String pass = (String)u.get("password");
        return switch (tipo.toLowerCase()) {
            case "cliente" -> new Cliente(id, nombre, email, pass);
            case "admin", "administrador" -> new Administrador(id, nombre, email, pass);
            default -> throw new IllegalArgumentException("Tipo de usuario no soportado: " + tipo);
        };
    }
}
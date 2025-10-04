package com.tecnomarket.core;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.regex.Pattern;

public final class Validaciones {
    private static final Pattern EMAIL = Pattern.compile("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    private Validaciones(){}

    public static String reqNoVacio(String v, String campo){
        if(v == null || v.isBlank()) throw new IllegalArgumentException("Campo '"+campo+"' es requerido.");
        return v;
    }
    public static BigDecimal reqMontoPositivo(BigDecimal v, String campo){
        if(v == null || v.signum() < 0) throw new IllegalArgumentException("Campo '"+campo+"' debe ser >= 0.");
        return v;
    }
    public static int reqNoNegativo(int v, String campo){
        if(v < 0) throw new IllegalArgumentException("Campo '"+campo+"' no puede ser negativo.");
        return v;
    }
    public static String emailValido(String email){
        Objects.requireNonNull(email, "email");
        if(!EMAIL.matcher(email).matches()) throw new IllegalArgumentException("Email inválido.");
        return email;
    }
}
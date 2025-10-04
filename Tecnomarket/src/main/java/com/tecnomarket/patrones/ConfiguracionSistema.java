package com.tecnomarket.patrones;

import java.util.Properties;

public class ConfiguracionSistema {
    private static volatile ConfiguracionSistema instancia;
    private final Properties propiedades = new Properties();
    private ConfiguracionSistema(){}
    public static ConfiguracionSistema getInstancia(){
        if(instancia == null){
            synchronized (ConfiguracionSistema.class) {
                if(instancia == null) instancia = new ConfiguracionSistema();
            }
        }
        return instancia;
    }
    public String getProp(String clave){ return propiedades.getProperty(clave); }
    public void setProp(String clave, String valor){ propiedades.setProperty(clave, valor); }
}
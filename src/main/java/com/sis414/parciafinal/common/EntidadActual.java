package com.sis414.parciafinal.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Código de la entidad a la que pertenece el sistema (campo ENTIDAD de los DBF).
 * Es un dato interno de la aplicación: no se pide ni se muestra en los endpoints.
 * Se configura con la propiedad parciafinal.entidad (variable de entorno ENTIDAD).
 */
@Component
public class EntidadActual {

    private final String codigo;

    public EntidadActual(@Value("${parciafinal.entidad:143}") String codigo) {
        this.codigo = codigo;
    }

    public String codigo() {
        return codigo;
    }
}

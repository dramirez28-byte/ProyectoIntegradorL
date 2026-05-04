package com.jedanix.modelo;

import com.jedanix.modelo.enums.Rol;

public class InstitucionReceptora extends Usuario {
    private boolean habilitada;

    public InstitucionReceptora() {}

    public InstitucionReceptora(int id, String nombre, String correo, boolean habilitada) {
        setId(id);
        setNombre(nombre);
        setCorreo(correo);
        setRol(Rol.INSTITUCION_RECEPTORA);
        setActivo(true);
        this.habilitada = habilitada;
    }

    public boolean isHabilitada() { return habilitada; }
    public void setHabilitada(boolean habilitada) { this.habilitada = habilitada; }

    @Override
    public String toString() {
        return getNombre();
    }
}

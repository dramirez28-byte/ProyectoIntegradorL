package com.jedanix.modelo;

import com.jedanix.modelo.enums.Rol;

public class DocenteAsesor extends Usuario {
    private String especialidad;

    public DocenteAsesor() {}

    public DocenteAsesor(int id, String nombre, String correo, String especialidad) {
        setId(id);
        setNombre(nombre);
        setCorreo(correo);
        setRol(Rol.DOCENTE_ASESOR);
        setActivo(true);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return getNombre() + " - " + especialidad;
    }
}

package com.jedanix.modelo;

import com.jedanix.modelo.enums.Rol;

public class Estudiante extends Usuario {
    private String codigoEstudiantil;
    private String programa;

    public Estudiante() {}

    public Estudiante(int id, String nombre, String correo, String codigoEstudiantil, String programa) {
        setId(id);
        setNombre(nombre);
        setCorreo(correo);
        setRol(Rol.ESTUDIANTE);
        setActivo(true);
        this.codigoEstudiantil = codigoEstudiantil;
        this.programa = programa;
    }

    public String getCodigoEstudiantil() { return codigoEstudiantil; }
    public void setCodigoEstudiantil(String codigoEstudiantil) { this.codigoEstudiantil = codigoEstudiantil; }
    public String getPrograma() { return programa; }
    public void setPrograma(String programa) { this.programa = programa; }

    @Override
    public String toString() {
        return getNombre() + " - " + codigoEstudiantil;
    }
}

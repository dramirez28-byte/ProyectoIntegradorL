package com.jedanix.servicio;

import com.jedanix.modelo.Usuario;
import com.jedanix.modelo.enums.Rol;

public class AutenticacionServicio {
    public Usuario iniciarSesion(String correo, String contrasena) {
        DataStore.init();

        if ("director@jedanix.com".equals(correo) && "1234".equals(contrasena))
            return new Usuario(100, "Director", correo, contrasena, Rol.DIRECTOR_PROGRAMA, true);

        if ("coord@jedanix.com".equals(correo) && "1234".equals(contrasena))
            return new Usuario(101, "Coordinador", correo, contrasena, Rol.COORDINADOR_PRACTICA, true);

        if ("docente@jedanix.com".equals(correo) && "1234".equals(contrasena))
            return new Usuario(1, "Docente asesor", correo, contrasena, Rol.DOCENTE_ASESOR, true);

        if ("estudiante@jedanix.com".equals(correo) && "1234".equals(contrasena))
            return new Usuario(1, "Estudiante", correo, contrasena, Rol.ESTUDIANTE, true);

        if ("empresa@jedanix.com".equals(correo) && "1234".equals(contrasena))
            return new Usuario(1, "Institución receptora", correo, contrasena, Rol.INSTITUCION_RECEPTORA, true);

        return null;
    }
}

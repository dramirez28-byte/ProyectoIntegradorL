package com.jedanix.controlador;

import com.jedanix.modelo.Usuario;
import com.jedanix.servicio.AutenticacionServicio;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.vista.*;

public class LoginControlador {
    public void iniciarSesion(String correo, String contrasena, FrmLogin vista) {
        Usuario usuario = new AutenticacionServicio().iniciarSesion(correo, contrasena);
        if (usuario == null) {
            Mensajes.error("Credenciales incorrectas.");
            return;
        }
        Session.setCurrentUser(usuario);
        vista.dispose();

        switch (usuario.getRol()) {
            case DIRECTOR_PROGRAMA -> new FrmMenuDirector().setVisible(true);
            case COORDINADOR_PRACTICA -> new FrmMenuCoordinador().setVisible(true);
            case DOCENTE_ASESOR -> new FrmMenuDocente().setVisible(true);
            case ESTUDIANTE -> new FrmMenuEstudiante().setVisible(true);
            case INSTITUCION_RECEPTORA -> new FrmMenuInstitucion().setVisible(true);
            default -> Mensajes.error("Rol no soportado.");
        }
    }
}

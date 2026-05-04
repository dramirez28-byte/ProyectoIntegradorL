package com.jedanix.servicio;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.modelo.ValidacionInstitucional;
import com.jedanix.modelo.enums.EstadoAsignacion;
import java.util.ArrayList;
import java.util.List;

public class ValidacionServicio {

    public ValidacionServicio() { DataStore.init(); }

    public String validarRegistro(int asignacionId) {
        AsignacionPractica a = new AsignacionServicio().buscarPorId(asignacionId);
        if (a == null) return "Asignación no encontrada.";
        if (a.getEstado() != EstadoAsignacion.APROBADA) return "Solo se puede validar una práctica aprobada.";
        return null;
    }

    public void guardarValidacion(int asignacionId, String asistencia, String desempeno, String observaciones) {
        DataStore.VALIDACIONES.add(new ValidacionInstitucional(
            DataStore.nextValidacionId(), asignacionId, asistencia, desempeno, observaciones
        ));
    }

    public List<ValidacionInstitucional> listarPorAsignacion(int asignacionId) {
        List<ValidacionInstitucional> out = new ArrayList<>();
        for (ValidacionInstitucional v : DataStore.VALIDACIONES) if (v.getAsignacionId() == asignacionId) out.add(v);
        return out;
    }
}

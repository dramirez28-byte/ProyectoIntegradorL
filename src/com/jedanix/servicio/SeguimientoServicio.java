package com.jedanix.servicio;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.modelo.SeguimientoDocente;
import com.jedanix.modelo.enums.EstadoAsignacion;
import java.util.ArrayList;
import java.util.List;

public class SeguimientoServicio {

    public SeguimientoServicio() { DataStore.init(); }

    public String validarSeguimiento(int asignacionId) {
        AsignacionPractica a = new AsignacionServicio().buscarPorId(asignacionId);
        if (a == null) return "Asignación no encontrada.";
        if (a.getEstado() != EstadoAsignacion.APROBADA) return "Solo se puede registrar seguimiento a prácticas aprobadas.";
        return null;
    }

    public void guardarSeguimiento(int asignacionId, String fechaVisita, String observaciones, String fechaEvaluacion, String calificacion, String retro) {
        DataStore.SEGUIMIENTOS.add(new SeguimientoDocente(
            DataStore.nextSeguimientoId(), asignacionId, fechaVisita, observaciones, fechaEvaluacion, calificacion, retro
        ));
    }

    public List<SeguimientoDocente> listarPorAsignacion(int asignacionId) {
        List<SeguimientoDocente> out = new ArrayList<>();
        for (SeguimientoDocente s : DataStore.SEGUIMIENTOS) if (s.getAsignacionId() == asignacionId) out.add(s);
        return out;
    }
}

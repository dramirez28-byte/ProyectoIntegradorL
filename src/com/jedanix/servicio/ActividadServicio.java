package com.jedanix.servicio;

import com.jedanix.modelo.Actividad;
import com.jedanix.modelo.Evidencia;
import java.util.ArrayList;
import java.util.List;

public class ActividadServicio {

    public ActividadServicio() { DataStore.init(); }

    public void registrarActividad(int asignacionId, String fecha, String descripcion, int horas) {
        DataStore.ACTIVIDADES.add(new Actividad(DataStore.nextActividadId(), asignacionId, fecha, descripcion, horas));
    }

    public String validarEvidencia(int asignacionId, String archivo) {
        boolean existeActividad = false;
        for (Actividad a : DataStore.ACTIVIDADES) if (a.getAsignacionId() == asignacionId) existeActividad = true;
        if (!existeActividad) return "Primero debe registrar una actividad.";
        if (archivo == null || archivo.trim().isEmpty()) return "Debe seleccionar un archivo.";
        return null;
    }

    public void registrarEvidencia(int asignacionId, String tipo, String archivo, String observacion) {
        DataStore.EVIDENCIAS.add(new Evidencia(DataStore.nextEvidenciaId(), asignacionId, tipo, archivo, observacion));
    }

    public List<Actividad> listarPorAsignacion(int asignacionId) {
        List<Actividad> out = new ArrayList<>();
        for (Actividad a : DataStore.ACTIVIDADES) if (a.getAsignacionId() == asignacionId) out.add(a);
        return out;
    }
}

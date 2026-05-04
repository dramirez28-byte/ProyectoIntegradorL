package com.jedanix.servicio;

import com.jedanix.modelo.Actividad;
import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.modelo.Evidencia;
import com.jedanix.modelo.SeguimientoDocente;
import com.jedanix.modelo.ValidacionInstitucional;
import com.jedanix.modelo.enums.EstadoAsignacion;
import java.util.ArrayList;
import java.util.List;

public class ReporteServicio {

    public ReporteServicio() {
        DataStore.init();
    }

    public int totalAsignaciones() {
        return DataStore.ASIGNACIONES.size();
    }

    public int totalAprobadas() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.APROBADA) c++;
        return c;
    }

    public int totalPendientes() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.PENDIENTE) c++;
        return c;
    }

    public int totalRechazadas() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.RECHAZADA) c++;
        return c;
    }

    public int totalFinalizadas() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.FINALIZADA) c++;
        return c;
    }

    public int totalActividades() { return DataStore.ACTIVIDADES.size(); }
    public int totalEvidencias() { return DataStore.EVIDENCIAS.size(); }
    public int totalSeguimientos() { return DataStore.SEGUIMIENTOS.size(); }
    public int totalValidaciones() { return DataStore.VALIDACIONES.size(); }

    public List<String[]> reportePorInstitucion() {
        List<String[]> rows = new ArrayList<>();
        for (com.jedanix.modelo.InstitucionReceptora i : DataStore.INSTITUCIONES) {
            int total = 0;
            int aprobadas = 0;
            for (AsignacionPractica a : DataStore.ASIGNACIONES) {
                if (a.getInstitucion().getId() == i.getId()) {
                    total++;
                    if (a.getEstado() == EstadoAsignacion.APROBADA) aprobadas++;
                }
            }
            rows.add(new String[]{i.getNombre(), String.valueOf(total), String.valueOf(aprobadas), i.isHabilitada() ? "Habilitada" : "No habilitada"});
        }
        return rows;
    }

    public List<String[]> reportePorPeriodo() {
        List<String[]> rows = new ArrayList<>();
        for (com.jedanix.modelo.PeriodoAcademico p : DataStore.PERIODOS) {
            int total = 0;
            for (AsignacionPractica a : DataStore.ASIGNACIONES) {
                if (a.getPeriodoAcademico().getId() == p.getId()) total++;
            }
            rows.add(new String[]{p.getNombre(), String.valueOf(total), p.isActivo() ? "Activo" : "Inactivo"});
        }
        return rows;
    }

    public List<String[]> trazabilidadGeneral() {
        List<String[]> rows = new ArrayList<>();
        for (AsignacionPractica a : DataStore.ASIGNACIONES) {
            int actividades = 0, evidencias = 0, seguimientos = 0, validaciones = 0;
            for (Actividad x : DataStore.ACTIVIDADES) if (x.getAsignacionId() == a.getId()) actividades++;
            for (Evidencia x : DataStore.EVIDENCIAS) if (x.getAsignacionId() == a.getId()) evidencias++;
            for (SeguimientoDocente x : DataStore.SEGUIMIENTOS) if (x.getAsignacionId() == a.getId()) seguimientos++;
            for (ValidacionInstitucional x : DataStore.VALIDACIONES) if (x.getAsignacionId() == a.getId()) validaciones++;
            rows.add(new String[]{
                String.valueOf(a.getId()),
                a.getEstudiante().getNombre(),
                a.getInstitucion().getNombre(),
                a.getDocenteAsesor().getNombre(),
                a.getPeriodoAcademico().getNombre(),
                a.getEstado().name(),
                String.valueOf(actividades),
                String.valueOf(evidencias),
                String.valueOf(seguimientos),
                String.valueOf(validaciones)
            });
        }
        return rows;
    }
}

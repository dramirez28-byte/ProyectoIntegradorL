package com.jedanix.servicio;

import com.jedanix.modelo.*;
import com.jedanix.modelo.enums.EstadoAsignacion;
import java.util.ArrayList;
import java.util.List;

public class AsignacionServicio {

    private final ConvenioServicio convenioServicio = new ConvenioServicio();

    public AsignacionServicio() {
        DataStore.init();
    }

    public List<AsignacionPractica> listarAsignaciones() { return DataStore.ASIGNACIONES; }

    public List<AsignacionPractica> listarPorEstado(EstadoAsignacion estado) {
        List<AsignacionPractica> out = new ArrayList<>();
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == estado) out.add(a);
        return out;
    }

    public List<AsignacionPractica> listarPorDocente(int docenteId) {
        List<AsignacionPractica> out = new ArrayList<>();
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getDocenteAsesor().getId() == docenteId && a.getEstado() == EstadoAsignacion.APROBADA) out.add(a);
        return out;
    }

    public List<AsignacionPractica> listarPorInstitucion(int institucionId) {
        List<AsignacionPractica> out = new ArrayList<>();
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getInstitucion().getId() == institucionId && a.getEstado() == EstadoAsignacion.APROBADA) out.add(a);
        return out;
    }

    public AsignacionPractica obtenerAsignacionEstudiante(int estudianteId) {
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstudiante().getId() == estudianteId) return a;
        return null;
    }

    public String validarAsignacion(InstitucionReceptora institucion, PeriodoAcademico periodo, Estudiante estudiante) {
        if (institucion == null || !institucion.isHabilitada()) return "La institución no está habilitada.";
        if (!convenioServicio.tieneConvenioVigente(institucion.getId())) return "La institución no tiene convenio vigente.";
        if (periodo == null || !periodo.isActivo()) return "Debe seleccionar un periodo académico activo.";
        for (AsignacionPractica a : DataStore.ASIGNACIONES) {
            if (a.getEstudiante().getId() == estudiante.getId() && a.getEstado() == EstadoAsignacion.PENDIENTE) {
                return "El estudiante ya tiene una asignación pendiente.";
            }
        }
        return null;
    }

    public AsignacionPractica registrarAsignacion(Estudiante estudiante, DocenteAsesor docente, InstitucionReceptora institucion, PeriodoAcademico periodo) {
        String error = validarAsignacion(institucion, periodo, estudiante);
        if (error != null) throw new IllegalArgumentException(error);
        AsignacionPractica a = new AsignacionPractica(DataStore.nextAsignacionId(), estudiante, docente, institucion, periodo, EstadoAsignacion.PENDIENTE);
        DataStore.ASIGNACIONES.add(a);
        return a;
    }

    public void aprobarAsignacion(int id) {
        AsignacionPractica a = buscarPorId(id);
        if (a != null) a.setEstado(EstadoAsignacion.APROBADA);
    }

    public void rechazarAsignacion(int id) {
        AsignacionPractica a = buscarPorId(id);
        if (a != null) a.setEstado(EstadoAsignacion.RECHAZADA);
    }

    public AsignacionPractica buscarPorId(int id) {
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getId() == id) return a;
        return null;
    }

    public int contarTotal() { return DataStore.ASIGNACIONES.size(); }
    public int contarEnCurso() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.APROBADA) c++;
        return c;
    }
    public int contarFinalizadas() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.FINALIZADA) c++;
        return c;
    }
    public int contarPendientes() {
        int c = 0;
        for (AsignacionPractica a : DataStore.ASIGNACIONES) if (a.getEstado() == EstadoAsignacion.PENDIENTE) c++;
        return c;
    }

    public String finalizarPractica(int id) {
        AsignacionPractica a = buscarPorId(id);
        if (a == null) return "Asignación no encontrada.";
        if (a.getEstado() != EstadoAsignacion.APROBADA) return "Solo se pueden finalizar prácticas aprobadas.";
        if (a.getHorasAcumuladas() < a.getHorasRequeridas()) return "La práctica no cumple las horas requeridas.";
        boolean tieneSeguimiento = false, tieneValidacion = false;
        for (SeguimientoDocente s : DataStore.SEGUIMIENTOS) if (s.getAsignacionId() == id) tieneSeguimiento = true;
        for (ValidacionInstitucional v : DataStore.VALIDACIONES) if (v.getAsignacionId() == id) tieneValidacion = true;
        if (!tieneSeguimiento) return "La práctica debe tener al menos un seguimiento docente.";
        if (!tieneValidacion) return "La práctica debe tener validación institucional.";
        a.setEstado(EstadoAsignacion.FINALIZADA);
        return null;
    }
}

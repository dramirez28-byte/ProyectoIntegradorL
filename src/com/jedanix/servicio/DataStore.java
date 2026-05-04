package com.jedanix.servicio;

import com.jedanix.modelo.*;
import com.jedanix.modelo.enums.EstadoAsignacion;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static final List<Estudiante> ESTUDIANTES = new ArrayList<>();
    public static final List<DocenteAsesor> DOCENTES = new ArrayList<>();
    public static final List<InstitucionReceptora> INSTITUCIONES = new ArrayList<>();
    public static final List<PeriodoAcademico> PERIODOS = new ArrayList<>();
    public static final List<AsignacionPractica> ASIGNACIONES = new ArrayList<>();
    public static final List<Actividad> ACTIVIDADES = new ArrayList<>();
    public static final List<Evidencia> EVIDENCIAS = new ArrayList<>();
    public static final List<SeguimientoDocente> SEGUIMIENTOS = new ArrayList<>();
    public static final List<ValidacionInstitucional> VALIDACIONES = new ArrayList<>();
    public static final List<com.jedanix.modelo.Convenio> CONVENIOS = new ArrayList<>();

    private static int seqAsignacion = 1;
    private static int seqActividad = 1;
    private static int seqEvidencia = 1;
    private static int seqSeguimiento = 1;
    private static int seqValidacion = 1;
    private static int seqConvenio = 1;
    private static boolean inicializado = false;

    public static void init() {
        if (inicializado) return;

        ESTUDIANTES.add(new Estudiante(1, "Juan Pérez", "estudiante@jedanix.com", "20241001", "Ing. Sistemas"));
        ESTUDIANTES.add(new Estudiante(2, "Ana López", "ana@jedanix.com", "20241002", "Ing. Sistemas"));
        ESTUDIANTES.add(new Estudiante(3, "Carlos Mora", "carlos@jedanix.com", "20241003", "Ing. Sistemas"));
        ESTUDIANTES.add(new Estudiante(4, "Miguel Ruiz", "miguel@jedanix.com", "20241004", "Ing. Sistemas"));

        DOCENTES.add(new DocenteAsesor(1, "Prof. Gómez", "docente@jedanix.com", "Práctica"));
        DOCENTES.add(new DocenteAsesor(2, "Prof. Díaz", "diaz@jedanix.com", "Software"));

        INSTITUCIONES.add(new InstitucionReceptora(1, "I.E. Central", "empresa@jedanix.com", true));
        INSTITUCIONES.add(new InstitucionReceptora(2, "I.E. San Martín", "sanmartin@jedanix.com", true));
        INSTITUCIONES.add(new InstitucionReceptora(3, "Empresa Sin Convenio", "noc@jedanix.com", false));

        CONVENIOS.add(new com.jedanix.modelo.Convenio(nextConvenioId(), 1, "CV-2026-001", "2026-01-15", "2026-12-15", true));
        CONVENIOS.add(new com.jedanix.modelo.Convenio(nextConvenioId(), 2, "CV-2026-002", "2026-01-15", "2026-12-15", true));
        CONVENIOS.add(new com.jedanix.modelo.Convenio(nextConvenioId(), 3, "CV-2025-009", "2025-01-01", "2025-12-31", false));

        PERIODOS.add(new PeriodoAcademico(1, "2026-1", true));
        PERIODOS.add(new PeriodoAcademico(2, "2026-2", true));

        ASIGNACIONES.add(new AsignacionPractica(nextAsignacionId(), ESTUDIANTES.get(0), DOCENTES.get(0), INSTITUCIONES.get(0), PERIODOS.get(0), EstadoAsignacion.APROBADA));
        ASIGNACIONES.add(new AsignacionPractica(nextAsignacionId(), ESTUDIANTES.get(1), DOCENTES.get(1), INSTITUCIONES.get(1), PERIODOS.get(0), EstadoAsignacion.PENDIENTE));
        ASIGNACIONES.add(new AsignacionPractica(nextAsignacionId(), ESTUDIANTES.get(2), DOCENTES.get(0), INSTITUCIONES.get(0), PERIODOS.get(0), EstadoAsignacion.APROBADA));
        ASIGNACIONES.add(new AsignacionPractica(nextAsignacionId(), ESTUDIANTES.get(3), DOCENTES.get(0), INSTITUCIONES.get(0), PERIODOS.get(0), EstadoAsignacion.PENDIENTE));

        ACTIVIDADES.add(new Actividad(nextActividadId(), 1, "2026-02-10", "Levantamiento de información institucional", 8));
        ACTIVIDADES.add(new Actividad(nextActividadId(), 1, "2026-02-12", "Apoyo en sistematización de datos", 6));
        EVIDENCIAS.add(new Evidencia(nextEvidenciaId(), 1, "Informe", "informe1.pdf", "Primer informe de avance"));
        SEGUIMIENTOS.add(new SeguimientoDocente(nextSeguimientoId(), 1, "2026-02-20", "Visita inicial satisfactoria", "2026-02-25", "4.5", "Buen desempeño inicial"));
        VALIDACIONES.add(new ValidacionInstitucional(nextValidacionId(), 1, "Cumple", "Apto", "El estudiante cumple con las tareas asignadas"));

        inicializado = true;
    }

    public static int nextAsignacionId() { return seqAsignacion++; }
    public static int nextActividadId() { return seqActividad++; }
    public static int nextEvidenciaId() { return seqEvidencia++; }
    public static int nextSeguimientoId() { return seqSeguimiento++; }
    public static int nextValidacionId() { return seqValidacion++; }
    public static int nextConvenioId() { return seqConvenio++; }
}

package com.jedanix.modelo;

import com.jedanix.modelo.enums.EstadoAsignacion;

public class AsignacionPractica {
    private int id;
    private Estudiante estudiante;
    private DocenteAsesor docenteAsesor;
    private InstitucionReceptora institucion;
    private PeriodoAcademico periodoAcademico;
    private EstadoAsignacion estado;
    private int horasRequeridas = 160;
    private int horasAcumuladas = 84;

    public AsignacionPractica() {}

    public AsignacionPractica(int id, Estudiante estudiante, DocenteAsesor docenteAsesor,
            InstitucionReceptora institucion, PeriodoAcademico periodoAcademico, EstadoAsignacion estado) {
        this.id = id;
        this.estudiante = estudiante;
        this.docenteAsesor = docenteAsesor;
        this.institucion = institucion;
        this.periodoAcademico = periodoAcademico;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }
    public DocenteAsesor getDocenteAsesor() { return docenteAsesor; }
    public void setDocenteAsesor(DocenteAsesor docenteAsesor) { this.docenteAsesor = docenteAsesor; }
    public InstitucionReceptora getInstitucion() { return institucion; }
    public void setInstitucion(InstitucionReceptora institucion) { this.institucion = institucion; }
    public PeriodoAcademico getPeriodoAcademico() { return periodoAcademico; }
    public void setPeriodoAcademico(PeriodoAcademico periodoAcademico) { this.periodoAcademico = periodoAcademico; }
    public EstadoAsignacion getEstado() { return estado; }
    public void setEstado(EstadoAsignacion estado) { this.estado = estado; }
    public int getHorasRequeridas() { return horasRequeridas; }
    public void setHorasRequeridas(int horasRequeridas) { this.horasRequeridas = horasRequeridas; }
    public int getHorasAcumuladas() { return horasAcumuladas; }
    public void setHorasAcumuladas(int horasAcumuladas) { this.horasAcumuladas = horasAcumuladas; }
}
